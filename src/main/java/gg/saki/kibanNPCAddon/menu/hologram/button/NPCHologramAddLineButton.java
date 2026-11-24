package gg.saki.kibanNPCAddon.menu.hologram.button;

import gg.saki.kiban.entity.type.hologram.Hologram;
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
public class NPCHologramAddLineButton extends Button {

    private Hologram hologram;

    @Override
    public ItemStack getItem(Player player) {
        List<String> lore = new ArrayList<>();

        lore.add("<gray>Lines: <white>" + this.hologram.getLines().size());
        lore.add("");
        lore.add("<yellow>Click <gray>to add a new line to the bottom.");

        return ItemBuilder.of(Material.LIME_DYE)
                .name("<green><bold>Add Line")
                .lore(lore)
                .build();
    }

    @Override
    public void onClick(Player player, InventoryClickEvent event) {
        new InputPrompt(it -> this.hologram.addText(it))
                .withText("<green>Enter the new line's text. <gray>(colours, hex, gradients supported)")
                .start(player);
    }
}
