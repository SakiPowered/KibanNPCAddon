package gg.saki.kibanNPCAddon.menu.hologram.line.click.button;

import gg.saki.kiban.entity.type.hologram.line.HologramLine;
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
public class NPCHologramHoverScaleButton extends Button {

    private HologramLine line;

    @Override
    public ItemStack getItem(Player player) {
        List<String> lore = new ArrayList<>();

        lore.add("<gray>Current: <white>" + this.line.getHoverScale() + "x");
        lore.add("");
        lore.add("<gray>How big the line grows while hovered.");
        lore.add("<gray>Default is <white>" + HologramLine.DEFAULT_HOVER_SCALE + "<gray> (a quarter bigger).");
        lore.add("<yellow>Click <gray>to set.");

        return ItemBuilder.of(Material.MAGMA_CREAM)
                .name("<gold><bold>Hover Scale")
                .lore(lore)
                .build();
    }

    @Override
    public void onClick(Player player, InventoryClickEvent event) {
        new NumberPrompt(it -> {
            float value = it.floatValue();

            if (value <= 0) {
                ChatUtil.send(player, "<red>Hover scale must be greater than 0.");
                return;
            }

            this.line.setHoverScale(value);
        }).withText("<green>Enter the hover scale. <gray>(default " + HologramLine.DEFAULT_HOVER_SCALE + ")").start(player);
    }
}
