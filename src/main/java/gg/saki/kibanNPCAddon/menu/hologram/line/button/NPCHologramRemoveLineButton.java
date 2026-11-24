package gg.saki.kibanNPCAddon.menu.hologram.line.button;

import gg.saki.kiban.entity.type.hologram.Hologram;
import gg.saki.kiban.entity.type.hologram.line.HologramLine;
import gg.saki.kiban.menu.button.Button;
import gg.saki.kiban.util.item.ItemBuilder;
import gg.saki.kibanNPCAddon.menu.hologram.NPCHologramMenu;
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
public class NPCHologramRemoveLineButton extends Button {

    private HologramLine line;

    @Override
    public ItemStack getItem(Player player) {
        List<String> lore = new ArrayList<>();

        lore.add("<gray>Deletes this line from the hologram.");
        lore.add("");
        lore.add("<yellow>Click <gray>to remove.");

        return ItemBuilder.of(Material.BARRIER)
                .name("<red><bold>Remove Line")
                .lore(lore)
                .build();
    }

    @Override
    public void onClick(Player player, InventoryClickEvent event) {
        Hologram parent = this.line.getParent();

        if (parent == null) {
            return;
        }

        parent.remove(parent.getLines().indexOf(this.line));

        new NPCHologramMenu(parent).open(player);
    }
}
