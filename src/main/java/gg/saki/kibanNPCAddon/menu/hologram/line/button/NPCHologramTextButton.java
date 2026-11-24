package gg.saki.kibanNPCAddon.menu.hologram.line.button;

import gg.saki.kiban.entity.type.hologram.line.type.HologramTextLine;
import gg.saki.kiban.menu.button.Button;
import gg.saki.kiban.util.item.ItemBuilder;
import gg.saki.kiban.util.player.prompt.InputPrompt;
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
public class NPCHologramTextButton extends Button {

    private HologramTextLine line;

    @Override
    public ItemStack getItem(Player player) {
        List<String> lore = new ArrayList<>();

        lore.add("<gray>Current: <white>" + this.line.getText());
        lore.add("");
        lore.add("<yellow>Click <gray>to set this line's text.");
        lore.add("<gray>Supports colour codes, hex, gradients and rainbows.");

        return ItemBuilder.of(Material.NAME_TAG)
                .name("<aqua><bold>Text")
                .lore(lore)
                .build();
    }

    @Override
    public void onClick(Player player, InventoryClickEvent event) {
        new InputPrompt(it -> this.line.setText(it))
                .withText("<green>Enter the line text. <gray>(colours, hex, gradients & rainbows supported)")
                .start(player);
    }
}
