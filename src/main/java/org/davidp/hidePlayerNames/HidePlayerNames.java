package org.davidp.hidePlayerNames;

import com.destroystokyo.paper.event.server.PaperServerListPingEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

public final class HidePlayerNames extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
        getLogger().info("HidePlayerNames enabled");
    }

    @EventHandler
    public void onPing(PaperServerListPingEvent event) {
        // This hides player-related info in the ping; the client shows "???"
        event.setHidePlayers(true);
    }
}