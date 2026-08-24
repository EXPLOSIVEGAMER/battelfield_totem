package at.woodexplosive.battelfield_totem;

import net.fabricmc.api.ModInitializer;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BattelfieldTotem implements ModInitializer {
    public static final String  MOD_ID = "battelfield_totem";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    private static BattelfieldTotem instance;

    @Override
    public void onInitialize() {
        instance = this;
    }

    public static BattelfieldTotem getInstance() {
        return instance;
    }

    public static Identifier id(String path) {
        return Identifier.of(MOD_ID, path);
    }
}
