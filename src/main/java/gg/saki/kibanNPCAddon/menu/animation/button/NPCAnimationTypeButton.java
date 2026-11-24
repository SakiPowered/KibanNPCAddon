package gg.saki.kibanNPCAddon.menu.animation.button;

import gg.saki.kiban.entity.animation.EntityAnimation;
import gg.saki.kiban.entity.type.npc.NPC;
import gg.saki.kiban.menu.button.Button;
import gg.saki.kiban.util.item.ItemBuilder;
import gg.saki.kibanNPCAddon.menu.animation.NPCAnimationTypeMenu;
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
public class NPCAnimationTypeButton extends Button {

    private NPC npc;
    private Class<? extends EntityAnimation> type;

    @Override
    public ItemStack getItem(Player player) {
        int active = 0;

        for (EntityAnimation animation : this.npc.getAnimations()) {
            if (animation.getClass() != this.type) {
                continue;
            }

            active++;
        }

        List<String> lore = new ArrayList<>();

        lore.add("<gray>Active: " + (active > 0 ? "<green>" + active : "<red>None"));
        lore.add("");
        lore.add("<yellow>Click <gray>to pick a colour.");

        ItemBuilder builder = ItemBuilder.of(Material.BLAZE_POWDER)
                .name("<light_purple><bold>" + this.type.getSimpleName().replace("Animation", ""))
                .lore(lore);

        if (active > 0) {
            builder = builder.glow();
        }

        return builder.build();
    }

    @Override
    public void onClick(Player player, InventoryClickEvent event) {
        new NPCAnimationTypeMenu(this.npc, this.type).open(player);
    }
}
