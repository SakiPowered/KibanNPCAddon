package gg.saki.kibanNPCAddon.menu.hologram.line.button;

import gg.saki.kiban.entity.type.hologram.line.HologramLine;
import gg.saki.kiban.menu.button.Button;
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
public class NPCHologramOffsetButton extends Button {

    private HologramLine line;

    @Override
    public ItemStack getItem(Player player) {
        List<String> lore = new ArrayList<>();

        lore.add("<gray>Current: <white>" + this.line.getTransY() + " <gray>blocks");
        lore.add("");
        lore.add("<gray>Nudges this line up (positive) or down (negative)");
        lore.add("<gray>on top of the automatic spacing.");
        lore.add("<yellow>Click <gray>to set it.");

        return ItemBuilder.of(Material.PISTON)
                .name("<yellow><bold>Vertical Offset")
                .lore(lore)
                .build();
    }

    @Override
    public void onClick(Player player, InventoryClickEvent event) {
        new NumberPrompt(it -> {
            this.line.setTranslation(this.line.getTransX(), it.floatValue(), this.line.getTransZ());
        }).withText("<green>Enter the vertical offset in blocks. <gray>(positive = up)").start(player);
    }
}
