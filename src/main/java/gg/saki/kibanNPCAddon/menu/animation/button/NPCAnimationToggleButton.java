package gg.saki.kibanNPCAddon.menu.animation.button;

import gg.saki.kiban.entity.animation.EntityAnimation;
import gg.saki.kiban.entity.type.npc.NPC;
import gg.saki.kiban.menu.button.Button;
import gg.saki.kiban.util.item.ItemBuilder;
import lombok.AllArgsConstructor;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

/**
 * @author ROH0N
 */
@AllArgsConstructor
public class NPCAnimationToggleButton extends Button {

    private NPC npc;
    private EntityAnimation animation;

    @Override
    public ItemStack getItem(Player player) {
        ItemBuilder builder = ItemBuilder.copyOf(this.animation.getDisplayItem().clone()).name(this.animation.getDisplayName());

        if (this.npc.getAnimations().contains(this.animation)) {
            builder = builder.glow();
        }

        return builder.build();
    }

    @Override
    public void onClick(Player player, InventoryClickEvent event) {
        if (this.npc.getAnimations().contains(this.animation)) {
            this.npc.getAnimations().remove(this.animation);
        } else {
            this.npc.getAnimations().add(this.animation);
        }

        this.npc.flagForSave();
    }

    @Override
    public boolean isRefresh(Player player) {
        return true;
    }
}
