package gg.saki.kibanNPCAddon.menu;

import gg.saki.kiban.Kiban;
import gg.saki.kiban.entity.Entity;
import gg.saki.kiban.entity.EntityModule;
import gg.saki.kiban.entity.type.npc.NPC;
import gg.saki.kiban.menu.button.Button;
import gg.saki.kiban.menu.type.paginated.type.BoxMenu;
import gg.saki.kibanNPCAddon.menu.button.NPCButton;
import gg.saki.kibanNPCAddon.menu.button.NPCCreateButton;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;

/**
 * @author ROH0N
 */
public class NPCEditorMenu extends BoxMenu {

    @Override
    public String getTitle(Player player) {
        return "NPCs";
    }

    @Override
    public Map<Integer, Button> getStaticButtons(Player player) {
        Map<Integer, Button> toReturn = new HashMap<>();

        toReturn.put(4, new NPCCreateButton());

        return toReturn;
    }

    @Override
    public Map<Integer, Button> getPagedButtons(Player player) {
        Map<Integer, Button> toReturn = new HashMap<>();

        for (Entity entity : Kiban.getInstance().getModule(EntityModule.class).getAllEntities()) {
            if (!entity.isPersistent()) {
                continue;
            }

            if (!(entity instanceof NPC)) {
                continue;
            }

            toReturn.put(toReturn.size(), new NPCButton((NPC) entity));
        }

        return toReturn;
    }

    @Override
    public boolean isFill(Player player, Map<Integer, Button> buttons) {
        return true;
    }
}
