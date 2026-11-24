package gg.saki.kibanNPCAddon.menu.button;

import gg.saki.kiban.entity.type.npc.NPC;
import gg.saki.kiban.menu.button.Button;
import gg.saki.kiban.util.item.ItemBuilder;
import gg.saki.kibanNPCAddon.menu.NPCMenu;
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
public class NPCMainHandButton extends Button {

    private NPC npc;

    @Override
    public ItemStack getItem(Player player) {
        List<String> lore = new ArrayList<>();

        lore.add("<gray>Current: <white>" + this.npc.getMainHand().name());
        lore.add("");
        lore.add("<gray>The arm the NPC's held item sits in.");
        lore.add("<yellow>Click <gray>to swap.");

        return ItemBuilder.of(Material.WOODEN_SWORD)
                .name("<light_purple><bold>Main Hand")
                .lore(lore)
                .build();
    }

    @Override
    public void onClick(Player player, InventoryClickEvent event) {
        this.npc.setMainHand(this.npc.getMainHand().opposite());

        new NPCMenu(this.npc).open(player);
    }
}
