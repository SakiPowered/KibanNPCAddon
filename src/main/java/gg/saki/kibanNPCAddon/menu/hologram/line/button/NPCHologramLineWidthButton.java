package gg.saki.kibanNPCAddon.menu.hologram.line.button;

import gg.saki.kiban.entity.type.hologram.line.type.HologramTextLine;
import gg.saki.kiban.menu.button.Button;
import gg.saki.kiban.util.bukkit.ChatUtil;
import gg.saki.kiban.util.item.ItemBuilder;
import gg.saki.kiban.util.player.prompt.NumberPrompt;
import lombok.AllArgsConstructor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;

/**
 * @author ROH0N
 */
@AllArgsConstructor
public class NPCHologramLineWidthButton extends Button {

    private HologramTextLine line;

    @Override
    public ItemStack getItem(Player player) {
        List<String> lore = new ArrayList<>();

        lore.add("<gray>Current: <white>" + this.line.getLineWidth());
        lore.add("");
        lore.add("<yellow>Click <gray>to set the max width (in pixels)");
        lore.add("<gray>before the text wraps. Holograms don't wrap");
        lore.add("<gray>by default — lower this to wrap into a box.");

        return ItemBuilder.of(Material.STRING)
                .name("<yellow><bold>Line Width")
                .lore(lore)
                .build();
    }

    @Override
    public void onClick(Player player, InventoryClickEvent event) {
        new NumberPrompt(it -> {
            int value = it.intValue();

            if (value < 1) {
                ChatUtil.send(player, "<red>Line width must be at least 1.");
                return;
            }

            this.line.setLineWidth(value);
        }).withText("<green>Enter the line width in pixels. <gray>(default 200)").start(player);
    }
}
