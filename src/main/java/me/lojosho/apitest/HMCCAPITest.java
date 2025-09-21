package me.lojosho.apitest;

import me.lojosho.apitest.listener.PlayerListener;
import org.bukkit.plugin.java.JavaPlugin;

public final class HMCCAPITest extends JavaPlugin {

    @Override
    public void onEnable() {
        // Plugin startup logic

        getServer().getPluginManager().registerEvents(new PlayerListener(), this);
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
