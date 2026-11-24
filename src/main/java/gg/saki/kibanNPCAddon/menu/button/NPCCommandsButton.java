package gg.saki.kibanNPCAddon.menu.button;

import gg.saki.kiban.entity.type.npc.NPC;
import gg.saki.kiban.menu.Menu;
import gg.saki.kiban.menu.button.type.ListButton;
import gg.saki.kiban.util.Pair;
import gg.saki.kiban.util.callback.Callback;
import gg.saki.kiban.util.item.ItemBuilder;
import gg.saki.kiban.util.player.prompt.InputPrompt;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;

/**
 * @author ROH0N
 */
public class NPCCommandsButton extends ListButton<String> {

    private NPC npc;

    public NPCCommandsButton(Menu menu, NPC npc) {
        super(menu, 10, 50);

        this.npc = npc;
    }

    @Override
    public List<String> getDescription(Player player) {
        return new ArrayList<>();
    }

    @Override
    public List<String> getEmptyDescription(Player player) {
        return new ArrayList<>();
    }

    @Override
    public ItemStack getItemStack(Player player) {
        return ItemBuilder.of(Material.COMMAND_BLOCK).name("<dark_green><bold>Commands").build();
    }

    @Override
    public List<String> getList() {
        return this.npc.getCommands();
    }

    @Override
    public Pair<String, String> getTextFormat(String string) {
        return new Pair<>(string, "");
    }

    @Override
    public boolean isModifiable() {
        return true;
    }

    @Override
    public Runnable addItem(String string, Player player) {
        return () -> {
            this.npc.getCommands().add(string);

            this.npc.flagForSave();
        };
    }

    @Override
    public Runnable removeItem(String string, Player player) {
        return () -> {
            this.npc.getCommands().remove(string);

            this.npc.flagForSave();
        };
    }

    @Override
    public void startAddPrompt(Player player, Callback<String> callback) {
        player.closeInventory();

        new InputPrompt(it -> {
            callback.callback(it);
        }).withText("<green>Please provide a command for this npc.").start(player);
    }
}
