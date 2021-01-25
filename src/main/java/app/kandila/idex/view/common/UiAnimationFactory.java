package app.kandila.idex.view.common;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import de.mekaso.vaadin.addon.compani.Animator;
import de.mekaso.vaadin.addon.compani.animation.AnimationBuilder;
import de.mekaso.vaadin.addon.compani.animation.AnimationTypes;
import de.mekaso.vaadin.addon.compani.effect.EntranceEffect;
import de.mekaso.vaadin.addon.compani.effect.ExitEffect;
import de.mekaso.vaadin.addon.compani.effect.Speed;

public class UiAnimationFactory {
    public static Animator entranceAnimation(UI currentUI, Component componentToAnimate,
                                             Speed speed, EntranceEffect entranceEffect) {

        final Animator animator = Animator.init(currentUI);

        animator.prepareComponent(componentToAnimate)
                .registerEntranceAnimation(AnimationBuilder
                        .createBuilder()
                        .create(AnimationTypes.EntranceAnimation.class)
                        .withSpeed(speed)
                        .withEffect(entranceEffect));

        return animator;
    }

    public static Animator exitAnimation(Animator animator, Component componentToAnimate, ExitEffect exitEffect) {

        animator.prepareComponent(componentToAnimate)
                .removeWithAnimation(AnimationBuilder
                        .createBuilder()
                        .create(AnimationTypes.ExitAnimation.class)
                        .withEffect(exitEffect));

        return animator;
    }
}
