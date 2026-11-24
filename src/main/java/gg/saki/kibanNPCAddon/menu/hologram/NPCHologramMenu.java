package gg.saki.kibanNPCAddon.menu.hologram;

import gg.saki.kiban.Kiban;
import gg.saki.kiban.entity.Entity;
import gg.saki.kiban.entity.EntityModule;
import gg.saki.kiban.entity.type.hologram.Hologram;
import gg.saki.kiban.entity.type.hologram.line.HologramLine;
import gg.saki.kiban.entity.type.npc.NPC;
import gg.saki.kiban.menu.Menu;
import gg.saki.kiban.menu.button.Button;
import gg.saki.kiban.menu.button.type.BackButton;
import gg.saki.kibanNPCAddon.menu.NPCEditorMenu;
import gg.saki.kibanNPCAddon.menu.NPCMenu;
import gg.saki.kibanNPCAddon.menu.hologram.button.NPCHologramAddItemButton;
import gg.saki.kibanNPCAddon.menu.hologram.button.NPCHologramAddLineButton;
import gg.saki.kibanNPCAddon.menu.hologram.button.NPCHologramBackgroundButton;
import gg.saki.kibanNPCAddon.menu.hologram.button.NPCHologramBillboardButton;
import gg.saki.kibanNPCAddon.menu.hologram.button.NPCHologramInteractRangeButton;
import gg.saki.kibanNPCAddon.menu.hologram.button.NPCHologramLineEntryButton;
import gg.saki.kibanNPCAddon.menu.hologram.button.NPCHologramLineGapButton;
import gg.saki.kibanNPCAddon.menu.hologram.button.NPCHologramViewRangeButton;
import lombok.AllArgsConstructor;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author ROH0N
 */
@AllArgsConstructor
public class NPCHologramMenu extends Menu {

    private static final int[] LINE_SLOTS = {
            10, 11, 12, 13, 14, 15, 16,
            19, 20, 21, 22, 23, 24, 25,
            28, 29, 30, 31, 32, 33, 34,
            37, 38, 39, 40, 41, 42, 43
    };

    private Hologram hologram;

    @Override
    public String getTitle(Player player) {
        return this.hologram.getName();
    }

    @Override
    public Map<Integer, Button> getButtons(Player player) {
        Map<Integer, Button> toReturn = new HashMap<>();

        toReturn.put(3, new NPCHologramAddLineButton(this.hologram));
        toReturn.put(5, new NPCHologramAddItemButton(this.hologram));

        List<HologramLine> lines = this.hologram.getLines();

        for (int i = 0; i < lines.size(); i++) {
            if (i >= LINE_SLOTS.length) {
                break;
            }

            toReturn.put(LINE_SLOTS[i], new NPCHologramLineEntryButton(i, lines.get(i)));
        }

        toReturn.put(45, new NPCHologramBillboardButton(this.hologram));
        toReturn.put(46, new NPCHologramBackgroundButton(this.hologram));
        toReturn.put(47, new NPCHologramViewRangeButton(this.hologram));
        toReturn.put(48, new NPCHologramLineGapButton(this.hologram));
        toReturn.put(50, new NPCHologramInteractRangeButton(this.hologram));

        toReturn.put(53, new BackButton(this.getBackMenu()));

        return toReturn;
    }

    @Override
    public boolean isFill(Player player, Map<Integer, Button> buttons) {
        return true;
    }

    @Override
    public int getSize(Player player, Map<Integer, Button> buttons) {
        return 9 * 6;
    }

    private Menu getBackMenu() {
        Integer parentId = this.hologram.getParent();

        if (parentId == null) {
            return new NPCEditorMenu();
        }

        Entity parent = Kiban.getInstance().getModule(EntityModule.class).getEntityById(parentId);

        if (!(parent instanceof NPC)) {
            return new NPCEditorMenu();
        }

        return new NPCMenu((NPC) parent);
    }
}
