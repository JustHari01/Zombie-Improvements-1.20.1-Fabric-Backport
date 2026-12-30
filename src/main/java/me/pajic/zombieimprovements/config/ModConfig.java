package me.pajic.zombieimprovements.config;
import me.shedaniel.autoconfig.ConfigData;
import me.shedaniel.autoconfig.annotation.Config;

@Config(name="zombieimprovements")
public class ModConfig implements ConfigData {
    public boolean leaderRedAura = true;
    public boolean reinforcementSpawnSounds = true;
    public boolean onlyLeaderSpawnsReinforcements = false;
    public boolean noLeaderFromSpawners = false;
    public boolean noReinforcementsFromSpawners = false;
}
