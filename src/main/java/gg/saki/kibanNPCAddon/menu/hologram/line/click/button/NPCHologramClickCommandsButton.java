package gg.saki.kibanNPCAddon.menu.hologram.line.click.button;

import gg.saki.kiban.entity.type.hologram.line.HologramLine;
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
public class NPCHologramClickCommandsButton extends ListButton<String> {

    private HologramLine line;

    public NPCHologramClickCommandsButton(Menu menu, HologramLine line) {
        super(menu, 10, 50);

        this.line = line;
    }

    @Override
    public List<String> getDescription(Player player) {
        return this.getHint();
    }

    @Override
    public List<String> getEmptyDescription(Player player) {
        return this.getHint();
    }

    @Override
    public ItemStack getItemStack(Player player) {
        return ItemBuilder.of(Material.COMMAND_BLOCK).name("<dark_green><bold>Click Commands").build();
    }

    @Override
    public List<String> getList() {
        return this.line.getClickCommands();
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
        return () -> this.line.addClickCommand(string.startsWith("/") ? string.substring(1) : string);
    }

    @Override
    public Runnable removeItem(String string, Player player) {
        return () -> this.line.removeClickCommand(this.getIndex());
    }

    @Override
    public void startAddPrompt(Player player, Callback<String> callback) {
        player.closeInventory();

        new InputPrompt(it -> {
            callback.callback(it);
        }).withText("<green>Please provide a command for this line. <gray>({player} = who clicked)").start(player);
    }

    private List<String> getHint() {
        List<String> toReturn = new ArrayList<>();

        toReturn.add("<gray>Run as the player who clicks.");
        toReturn.add("<gray>{player} is replaced with their name.");

        return toReturn;
    }
}
