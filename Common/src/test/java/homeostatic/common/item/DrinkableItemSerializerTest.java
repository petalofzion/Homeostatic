package homeostatic.common.item;

import com.google.gson.JsonObject;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DrinkableItemSerializerTest {

    private final DrinkableItem.Serializer serializer = new DrinkableItem.Serializer();

    @Test
    void deserializesCapacityWhenPresent() {
        JsonObject json = baseJson();
        json.addProperty("capacity", 2000);

        DrinkableItem item = serializer.deserialize(json, DrinkableItem.class, null);

        assertEquals(2000, item.capacity(), "Expected explicit capacity to be retained");
    }

    @Test
    void defaultsCapacityWhenMissing() {
        DrinkableItem item = serializer.deserialize(baseJson(), DrinkableItem.class, null);

        assertEquals(DrinkableItem.UNDEFINED_CAPACITY, item.capacity(), "Capacity should fall back when not provided");
    }

    private static JsonObject baseJson() {
        JsonObject json = new JsonObject();
        json.addProperty("type", "minecraft:water_bottle");
        json.addProperty("amount", 3);
        json.addProperty("saturation", 0.7);
        json.addProperty("effect_potency", 0);
        json.addProperty("effect_duration", 0);
        json.addProperty("effect_chance", 0.0);
        return json;
    }
}
