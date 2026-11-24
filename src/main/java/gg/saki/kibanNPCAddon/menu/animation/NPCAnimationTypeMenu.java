package gg.saki.kibanNPCAddon.menu.animation;

import gg.saki.kiban.Kiban;
import gg.saki.kiban.entity.EntityModule;
import gg.saki.kiban.entity.animation.EntityAnimation;
import gg.saki.kiban.entity.type.npc.NPC;
import gg.saki.kiban.menu.button.Button;
import gg.saki.kiban.menu.button.type.BackButton;
import gg.saki.kiban.menu.type.paginated.PaginatedMenu;
import gg.saki.kibanNPCAddon.menu.animation.button.NPCAnimationToggleButton;
import lombok.AllArgsConstructor;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author ROH0N
 */
@AllArgsConstructor
public class NPCAnimationTypeMenu extends PaginatedMenu {

    private NPC npc;
    private Class<? extends EntityAnimation> type;

    @Override
    public String getTitle(Player player) {
        return this.type.getSimpleName().replace("Animation", "") + " Animations";
    }

    @Override
    public Map<Integer, Button> getStaticButtons(Player player) {
        Map<Integer, Button> toReturn = new HashMap<>();

        toReturn.put(4, new BackButton(new NPCAnimationMenu(this.npc)));

        return toReturn;
    }

    @Override
    public Map<Integer, Button> getPagedButtons(Player player) {
        Map<Integer, Button> toReturn = new HashMap<>();

        for (EntityAnimation animation : this.getAnimations()) {
            toReturn.put(toReturn.size(), new NPCAnimationToggleButton(this.npc, animation));
        }

        return toReturn;
    }

    @Override
    public int getButtonsPerPage(Player player) {
        return 9 * 2;
    }

    private List<EntityAnimation> getAnimations() {
        List<EntityAnimation> toReturn = new ArrayList<>();

        for (EntityAnimation animation : Kiban.getInstance().getModule(EntityModule.class).getAllAnimations()) {
            if (animation.getClass() != this.type) {
                continue;
            }

            toReturn.add(animation);
        }

        toReturn.sort(Comparator.comparing(EntityAnimation::getName));

        return toReturn;
    }
}
