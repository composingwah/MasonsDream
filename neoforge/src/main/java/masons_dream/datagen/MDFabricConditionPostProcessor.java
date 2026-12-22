package masons_dream.datagen;

import com.google.gson.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class MDFabricConditionPostProcessor {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    private MDFabricConditionPostProcessor() {
    }

    public static void process(Path generatedResources) throws IOException {
        Path dataDirectory = generatedResources.resolve("data");
        if (!Files.exists(dataDirectory)) return;

        try (var paths = Files.walk(dataDirectory)) {
            for (Path file : paths.filter(path -> path.toString().endsWith(".json")).toList()) {
                try {
                    processFile(file);
                } catch (JsonParseException | IllegalStateException e) {
                    System.out.println("Skipping (malformed JSON): " + file + " - " + e.getMessage());
                }
            }
        }
    }

    private static void processFile(Path file) throws IOException {
        JsonElement parsed = JsonParser.parseString(Files.readString(file));
        if (!parsed.isJsonObject()) return;

        JsonObject json = parsed.getAsJsonObject();
        JsonElement neoConditions = json.get("neoforge:conditions");
        if (neoConditions == null || !neoConditions.isJsonArray()) return;

        JsonArray fabricConditions = translate(neoConditions.getAsJsonArray());
        if (fabricConditions == null || fabricConditions.isEmpty()) {
            System.out.println("Skipping (untranslatable conditions): " + file);
            return;
        }

        json.add("fabric:load_conditions", fabricConditions);
        Files.writeString(file, GSON.toJson(json));
    }

    private static JsonArray translate(JsonArray neoConditions) {
        JsonArray out = new JsonArray();
        for (JsonElement element : neoConditions) {
            if (!element.isJsonObject()) return null;
            JsonObject translated = translateCondition(element.getAsJsonObject());
            if (translated == null) return null;
            out.add(translated);
        }
        return out;
    }

    private static JsonObject translateCondition(JsonObject cond) {
        JsonElement typeE1 = cond.get("type");
        if (typeE1 == null) return null;
        String type = typeE1.getAsString();

        return switch (type) {
            case "neoforge:mod_loaded" -> {
                JsonElement modid = cond.get("modid");
                if (modid == null) yield null;
                JsonObject o = new JsonObject();
                o.addProperty("condition", "fabric:all_mods_loaded");
                o.add("values", jsonArrayOf(modid.getAsString()));
                yield o;
            }

            case "neoforge:registered" -> {
                JsonElement value = cond.get("value");
                if (value == null) yield null;
                JsonObject o = new JsonObject();
                o.addProperty("condition", "fabric:registry_contains");
                // "registry" is optional in the codec and defaults to minecraft:item
                JsonElement registry = cond.get("registry");
                o.addProperty("registry", registry == null ? "minecraft:item" : registry.getAsString());
                o.add("values", jsonArrayOf(value.getAsString()));
                yield o;
            }

            case "masons_dream:module_enabled" -> {
                JsonElement module = cond.get("module");
                if (module == null) yield null;
                JsonObject o = new JsonObject();
                o.addProperty("condition", "masons_dream:module_enabled");
                o.add("module", module);
                yield o;
            }

            case "neoforge:tag_empty" -> {
                // No direct equivalent; fabric:tags_populated is the inverse, so wrap in not
                JsonElement tag = cond.get("tag");
                if (tag == null) yield null;
                JsonObject inner = new JsonObject();
                inner.addProperty("condition", "fabric:tags_populated");
                inner.add("values", jsonArrayOf(tag.getAsString()));
                JsonObject o = new JsonObject();
                o.addProperty("condition", "fabric:not");
                o.add("value", inner);
                yield o;
            }

            case "neoforge:not" -> {
                JsonElement value = cond.get("value");
                if (value == null || !value.isJsonObject()) yield null;
                JsonObject inner = translateCondition(value.getAsJsonObject());
                if (inner == null) yield null;
                JsonObject o = new JsonObject();
                o.addProperty("condition", "fabric:not");
                o.add("value", inner);
                yield o;
            }

            case "neoforge:and", "neoforge:or" -> {
                JsonElement valuesEl = cond.get("values");
                if (valuesEl == null || !valuesEl.isJsonArray()) yield null;
                JsonArray values = new JsonArray();
                for (JsonElement sub : valuesEl.getAsJsonArray()) {
                    if (!sub.isJsonObject()) yield null;
                    JsonObject t = translateCondition(sub.getAsJsonObject());
                    if (t == null) yield null;
                    values.add(t);
                }
                JsonObject o = new JsonObject();
                o.addProperty("condition",
                        type.equals("neoforge:and") ? "fabric:and" : "fabric:or");
                o.add("values", values);
                yield o;
            }

            default -> null;
        };
    }

    private static JsonArray jsonArrayOf(String... values) {
        JsonArray a = new JsonArray();
        for (String v : values) a.add(v);
        return a;
    }

    static void main(String[] args) throws IOException {
        if (args.length != 1) {
            System.err.println("Usage: MDFabricConditionPostProcessor <generated-resources-dir>");
            System.exit(1);
        }
        process(Path.of(args[0]));
    }
}
