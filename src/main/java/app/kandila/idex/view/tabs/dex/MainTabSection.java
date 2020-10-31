package app.kandila.idex.view.tabs.dex;

import app.kandila.idex.view.common.CenterHorLayout;
import app.kandila.idex.view.common.CenterVertLayout;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.Scroller;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.progressbar.ProgressBar;
import com.vaadin.flow.server.VaadinService;
import de.mekaso.vaadin.addon.compani.Animator;
import de.mekaso.vaadin.addon.compani.animation.AnimationBuilder;
import de.mekaso.vaadin.addon.compani.animation.AnimationTypes;
import de.mekaso.vaadin.addon.compani.effect.EntranceEffect;
import de.mekaso.vaadin.addon.compani.effect.ExitEffect;

import java.util.function.BiConsumer;

public abstract class MainTabSection extends VerticalLayout {
    protected final HorizontalLayout tickerLayout = CenterHorLayout.create().withPadding();

    protected final HorizontalLayout buttonLayout = CenterHorLayout.create().withPadding();

    protected final Label loadingText = new Label("");

    protected final ProgressBar progressBar = new ProgressBar();

    protected MainTabSection.ButtonValueChange buttonValueChange;

    protected VerticalLayout currentChart = CenterVertLayout.create();

    protected ComboBox<String> tokensComboBox = new ComboBox<>();

    protected Scroller scroller;

    protected BiConsumer<VaadinService, UI> showTickerButtonFunction;

    public MainTabSection(ButtonValueChange buttonValueChange,
                          BiConsumer<VaadinService, UI> showTickerButtonFunction,
                          String tokenComboBoxLabel) {
        super();

        this.buttonValueChange = buttonValueChange;
        this.showTickerButtonFunction = showTickerButtonFunction;

        tokensComboBox.setLabel(tokenComboBoxLabel);
        tokensComboBox.addValueChangeListener(onChange ->
                buttonValueChange.buttonAction(VaadinService.getCurrent(), UI.getCurrent(), onChange.getValue())
        );

        scroller = new Scroller(tickerLayout, Scroller.ScrollDirection.HORIZONTAL);
        scroller.setWidthFull();
        buttonLayout.add(createButton(), tokensComboBox);
        add(buttonLayout, scroller, loadingText,
                progressBar, currentChart);

        progressBar.setIndeterminate(true);
        progressBar.setVisible(false);
        loadingText.setText("Loading Chart...");
        loadingText.setVisible(false);

        setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
        setAlignItems(FlexComponent.Alignment.CENTER);
        setAlignSelf(Alignment.CENTER);
        setSpacing(true);
        setPadding(false);
        setWidthFull();
        setHeightFull();
    }

    public static Icon setSpinner(UI currentUI, MainTabSection mainTabSection) {
        final Icon spinner = new Icon(VaadinIcon.ROTATE_RIGHT);
        final var animator = Animator.init(currentUI);

        currentUI.access(() -> {
            animator.prepareComponent(spinner)
                    .registerEntranceAnimation(AnimationBuilder
                            .createBuilder()
                            .create(AnimationTypes.EntranceAnimation.class)
                            .withEffect(EntranceEffect.vortexIn));

            animator.prepareComponent(spinner)
                    .removeWithAnimation(AnimationBuilder
                            .createBuilder()
                            .create(AnimationTypes.ExitAnimation.class)
                            .withEffect(ExitEffect.vortexOut));

            mainTabSection.addToTicker(spinner);
            currentUI.push();
        });
        return spinner;
    }

    protected Button createButton() {
        final var button = new Button("View Trading Pairs");
        button.addClickListener(onClick ->
                showTickerButtonFunction.accept(VaadinService.getCurrent(), UI.getCurrent()));

        return button;
    }

    public void showLoading() {
        progressBar.setVisible(true);
        loadingText.setVisible(true);
    }

    public void hideLoading() {
        progressBar.setVisible(false);
        loadingText.setVisible(false);
    }

    public void clearDisplayArea() {
        tickerLayout.removeAll();
        remove(currentChart);
    }

    public void removeFromTicker(Component component) {
        tickerLayout.remove(component);
    }

    public void addToTicker(Component component) {
        tickerLayout.add(component);
    }

    public ComboBox<String> tokenComboBox() {
        return tokensComboBox;
    }

    public void updateCurrentChart(VerticalLayout verticalLayout) {
        currentChart = verticalLayout;
        add(currentChart);
    }

    @FunctionalInterface
    public interface ButtonValueChange {
        void buttonAction(VaadinService vaadinService, UI ui, String value);
    }
}
