package me.pajic.zombieimprovements;

import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.serializer.GsonConfigSerializer;
import me.pajic.zombieimprovements.config.ModConfig;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.resources.ResourceLocation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import net.minecraft.world.entity.MobSpawnType;

public class Main implements ModInitializer {
    public static final String MOD_ID = "zombieimprovements";
    private static final Logger LOGGER = LoggerFactory.getLogger("Zombie Improvements");
    private static final boolean DEBUG = FabricLoader.getInstance().isDevelopmentEnvironment();
    public static final ResourceLocation CONFIG_RL = withModNamespace("config");
    public static ModConfig config() { return AutoConfig.getConfigHolder(ModConfig.class).getConfig(); }
    public static ResourceLocation ZOMBIE_POWER_LAYER = withModNamespace("textures/entity/zombie/zombie_leader.png");

    @Override
    public void onInitialize() { AutoConfig.register(ModConfig.class, GsonConfigSerializer::new); }

    public static boolean isFromSpawner(MobSpawnType spawnType) {
        return spawnType == MobSpawnType.SPAWNER;
    }

    public static ResourceLocation withModNamespace(String path) {
        return new ResourceLocation(MOD_ID, path);
    }

    public static void debugLog(String message, Object ... args) {
        if (DEBUG) LOGGER.info(message, args);
    }
}
