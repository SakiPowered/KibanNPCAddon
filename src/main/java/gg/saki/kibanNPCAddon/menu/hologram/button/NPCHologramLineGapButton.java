package gg.saki.kibanNPCAddon.menu.hologram.button;

import gg.saki.kiban.entity.type.hologram.Hologram;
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
public class NPCHologramLineGapButton extends Button {

    private Hologram hologram;

    @Override
    public ItemStack getItem(Player player) {
        List<String> lore = new ArrayList<>();

        lore.add("<gray>Current: <white>" + this.hologram.getLineGap() + " <gray>blocks");
        lore.add("");
        lore.add("<gray>Extra padding between lines. Spacing already");
        lore.add("<gray>scales with each line's size automatically;");
        lore.add("<gray>raise this to spread lines further apart.");
        lore.add("<yellow>Click <gray>to set it. <gray>Default is <white>" + Hologram.DEFAULT_LINE_GAP + "<gray>.");

        return ItemBuilder.of(Material.LEAD)
                .name("<gold><bold>Line Spacing")
                .lore(lore)
                .build();
    }

    @Override
    public void onClick(Player player, InventoryClickEvent event) {
        new NumberPrompt(it -> {
            double value = it.doubleValue();

            if (value <= 0) {
                ChatUtil.send(player, "<red>Line spacing must be greater than 0.");
                return;
            }

            this.hologram.setLineGap(value);
        }).withText("<green>Enter the line spacing in blocks. <gray>(default " + Hologram.DEFAULT_LINE_GAP + ")").start(player);
    }
}
