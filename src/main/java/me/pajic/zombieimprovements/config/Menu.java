package me.pajic.zombieimprovements.config;
import com.terraformersmc.modmenu.api.*;
import me.shedaniel.autoconfig.AutoConfig;

public class Menu implements ModMenuApi {
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return parent -> AutoConfig.getConfigScreen(ModConfig.class, parent).get();
    }
}
