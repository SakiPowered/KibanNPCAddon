package gg.saki.kibanNPCAddon.menu.equipment;

import gg.saki.kiban.entity.type.npc.NPC;
import gg.saki.kiban.menu.button.Button;
import gg.saki.kiban.menu.button.type.BackButton;
import gg.saki.kiban.menu.type.paginated.PaginatedMenu;
import gg.saki.kiban.util.item.ItemBuilder;
import gg.saki.kiban.util.item.ItemPart;
import gg.saki.kibanNPCAddon.menu.equipment.button.NPCEquipmentSelectButton;
import lombok.AllArgsConstructor;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.*;

/**
 * @author ROH0N
 */
@AllArgsConstructor
public class NPCEquipmentSelectMenu extends PaginatedMenu {

    private static final List<String> ARMOUR_TIERS = Arrays.asList("NETHERITE", "DIAMOND", "GOLDEN", "IRON", "CHAINMAIL", "LEATHER");

    private static final Set<Material> HAND_BLACKLIST = EnumSet.of(
            Material.WATER,
            Material.LAVA,
            Material.FIRE,
            Material.JACK_O_LANTERN,
            Material.PUMPKIN_STEM,
            Material.MELON_STEM,
            Material.BREWING_STAND,
            Material.CAULDRON,
            Material.COCOA,
            Material.TRIPWIRE,
            Material.FLOWER_POT,
            Material.CARROT,
            Material.POTATO
    );

    private static final Map<ItemPart, List<ItemStack>> CHOICES = new EnumMap<>(ItemPart.class);

    private NPC npc;
    private ItemPart part;

    @Override
    public String getTitle(Player player) {
        return this.part.name();
    }

    @Override
    public Map<Integer, Button> getStaticButtons(Player player) {
        Map<Integer, Button> toReturn = new HashMap<>();

        toReturn.put(4, new BackButton(new NPCEquipmentMenu(this.npc)));

        return toReturn;
    }

    @Override
    public Map<Integer, Button> getPagedButtons(Player player) {
        Map<Integer, Button> toReturn = new HashMap<>();

        for (ItemStack itemStack : this.getChoices()) {
            toReturn.put(toReturn.size(), new NPCEquipmentSelectButton(this.npc, this.part, itemStack));
        }

        return toReturn;
    }

    @Override
    public int getButtonsPerPage(Player player) {
        return 9 * 5;
    }

    private List<ItemStack> getChoices() {
        synchronized (CHOICES) {
            return CHOICES.computeIfAbsent(this.part, it -> it == ItemPart.HAND ? this.getHandChoices() : this.getArmourChoices(it));
        }
    }

    private List<ItemStack> getArmourChoices(ItemPart part) {
        List<ItemStack> toReturn = new ArrayList<>();

        for (String tier : ARMOUR_TIERS) {
            Material material = Material.getMaterial(tier + "_" + part.name());

            if (material == null) {
                continue;
            }

            toReturn.add(new ItemStack(material));

            if (!tier.equals("LEATHER")) {
                continue;
            }

            for (DyeColor color : DyeColor.values()) {
                toReturn.add(ItemBuilder.of(material).color(color.getColor()).build());
            }
        }

        return toReturn;
    }

    private List<ItemStack> getHandChoices() {
        List<ItemStack> toReturn = new ArrayList<>();

        for (Material material : Material.values()) {
            if (material.isLegacy() || !material.isItem() || material.isAir()) {
                continue;
            }

            if (HAND_BLACKLIST.contains(material)) {
                continue;
            }

            if (Arrays.stream(ItemPart.values()).anyMatch(it -> material.name().endsWith(it.name()))) {
                continue;
            }

            toReturn.add(new ItemStack(material));
        }

        for (DyeColor color : DyeColor.values()) {
            toReturn.add(ItemBuilder.of(Material.FIREWORK_STAR).setFireworkColor(color.getColor()).build());
        }

        return toReturn;
    }
}
