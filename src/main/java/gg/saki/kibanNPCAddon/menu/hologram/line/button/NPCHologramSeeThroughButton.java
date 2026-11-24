package gg.saki.kibanNPCAddon.menu.hologram.line.button;

import gg.saki.kiban.entity.type.hologram.line.type.HologramTextLine;
import gg.saki.kiban.menu.button.Button;
import gg.saki.kiban.util.item.ItemBuilder;
import gg.saki.kibanNPCAddon.menu.hologram.line.NPCHologramTextLineMenu;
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
public class NPCHologramSeeThroughButton extends Button {

    private HologramTextLine line;

    @Override
    public ItemStack getItem(Player player) {
        List<String> lore = new ArrayList<>();

        lore.add("<gray>Current: " + (this.line.isSeeThrough() ? "<green>On" : "<red>Off"));
        lore.add("");
        lore.add("<gray>When on, the text is visible through blocks.");
        lore.add("<yellow>Click <gray>to toggle.");

        return ItemBuilder.of(Material.GLASS_PANE)
                .name("<aqua><bold>See Through")
                .lore(lore)
                .build();
    }

    @Override
    public void onClick(Player player, InventoryClickEvent event) {
        this.line.setSeeThrough(!this.line.isSeeThrough());

        new NPCHologramTextLineMenu(this.line).open(player);
    }
}
