package gg.saki.kibanNPCAddon.menu.button;

import gg.saki.kiban.entity.type.npc.NPC;
import gg.saki.kiban.menu.button.Button;
import gg.saki.kiban.util.item.ItemBuilder;
import gg.saki.kibanNPCAddon.menu.animation.NPCAnimationMenu;
import lombok.AllArgsConstructor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

/**
 * @author ROH0N
 */
@AllArgsConstructor
public class NPCAnimationButton extends Button {

    private NPC npc;

    @Override
    public ItemStack getItem(Player player) {
        return ItemBuilder.of(Material.ENDER_EYE).name("<light_purple><bold>Animation").build();
    }

    @Override
    public void onClick(Player player, InventoryClickEvent event) {
        new NPCAnimationMenu(this.npc).open(player);
    }
}
