package gg.saki.kibanNPCAddon.menu.button;

import gg.saki.kiban.entity.type.npc.NPC;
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
public class NPCHologramButton extends Button {

    private NPC npc;

    @Override
    public ItemStack getItem(Player player) {
        List<String> lore = new ArrayList<>();

        lore.add("<gray>Edit this NPC's floating text:");
        lore.add("<gray>billboard, background, view range,");
        lore.add("<gray>and per-line scale / shadow / alignment.");
        lore.add("");
        lore.add("<yellow>Click <gray>to open.");

        return ItemBuilder.of(Material.GLOW_ITEM_FRAME)
                .name("<light_purple><bold>Hologram Editor")
                .lore(lore)
                .build();
    }

    @Override
    public void onClick(Player player, InventoryClickEvent event) {
        new NPCHologramMenu(this.npc.getHologram()).open(player);
    }
}
