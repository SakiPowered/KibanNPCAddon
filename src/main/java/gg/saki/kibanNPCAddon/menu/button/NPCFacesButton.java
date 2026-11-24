package gg.saki.kibanNPCAddon.menu.button;

import gg.saki.kiban.entity.type.npc.NPC;
import gg.saki.kiban.menu.button.Button;
import gg.saki.kiban.util.item.ItemBuilder;
import lombok.AllArgsConstructor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

/**
 * @author ROH0N
 */
@AllArgsConstructor
public class NPCFacesButton extends Button {

    private NPC npc;

    @Override
    public ItemStack getItem(Player player) {
        return ItemBuilder.of(Material.COMPASS).name("<aqua><bold>Face Towards Players").build();
    }

    @Override
    public void onClick(Player player, InventoryClickEvent event) {
        this.npc.setFaces(!this.npc.isFaces());

        this.npc.flagForSave();
    }
}
