package gg.saki.kibanNPCAddon;

import gg.saki.kiban.Kiban;
import gg.saki.kiban.command.CommandModule;
import gg.saki.kibanNPCAddon.command.NPCCommand;
import lombok.Getter;
import org.bukkit.plugin.java.JavaPlugin;

/**
 * @author ROH0N
 */
public final class KibanNPCAddon extends JavaPlugin {

    @Getter private static KibanNPCAddon instance;

    @Override
    public void onEnable() {
        instance = this;

        Kiban.getInstance().getModule(CommandModule.class).registerClass(NPCCommand.class);
    }

    @Override
    public void onDisable() {
        instance = null;
    }
}
