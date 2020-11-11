package app.kandila.idex.view.tabs.dex;

import app.kandila.idex.view.common.CenterHorLayout;
import app.kandila.idex.view.common.CenterVertLayout;
import app.kandila.idex.view.common.NewTabAnchor;
import com.flowingcode.vaadin.addons.fontawesome.FontAwesome;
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

import java.util.Set;
import java.util.TreeSet;

import static java.util.stream.Collectors.toCollection;

public class MainTabSection extends VerticalLayout {
    protected final HorizontalLayout tickerLayout = CenterHorLayout.create().withPadding();

    protected final HorizontalLayout comboBoxLayout = CenterHorLayout.create();

    protected final HorizontalLayout infoLinksLayout = CenterHorLayout.create();

    protected final Label loadingText = new Label("");

    protected final ProgressBar progressBar = new ProgressBar();

    protected ComboBoxValueChangeFunction marketsComboBoxValueChangeFunction;

    protected VerticalLayout currentChart = CenterVertLayout.create();

    protected ComboBox<String> marketsComboBox = new ComboBox<>();

    protected ComboBox<String> basePairComboBox = new ComboBox<>();

    protected Scroller priceBlocksScroller;

    protected ComboBoxValueChangeFunction addPriceBlockFunction;

    protected MainTabSection(ComboBoxValueChangeFunction marketsComboBoxValueChangeFunction,
                             ComboBoxValueChangeFunction addPriceBlockFunction,
                             String marketsComboBoxLabel, String signUpUrl,
                             String feeScheduleUrl, String faqUrl, String ethContractUrl) {
        super();

        this.marketsComboBoxValueChangeFunction = marketsComboBoxValueChangeFunction;
        this.addPriceBlockFunction = addPriceBlockFunction;

        marketsComboBox.setLabel(marketsComboBoxLabel);
        marketsComboBox.addValueChangeListener(onChange ->
                marketsComboBoxValueChangeFunction.onChangeAction(VaadinService.getCurrent(),
                        UI.getCurrent(), onChange.getValue())
        );


        basePairComboBox.setLabel("Prices by Base Pair");
        basePairComboBox.addValueChangeListener(onChange ->
                addPriceBlockFunction.onChangeAction(VaadinService.getCurrent(),
                        UI.getCurrent(), onChange.getValue())
        );


        priceBlocksScroller = new Scroller(tickerLayout, Scroller.ScrollDirection.HORIZONTAL);
        priceBlocksScroller.setWidthFull();

        comboBoxLayout.add(basePairComboBox, marketsComboBox);

        final var signUpLink = NewTabAnchor.create(signUpUrl, new Button(FontAwesome.Solid.USER_PLUS.create()));
        final var feeScheduleLink = NewTabAnchor.create(feeScheduleUrl,
                new Button("Fee Schedule"));
        final var faqLink = NewTabAnchor.create(faqUrl,
                new Button(FontAwesome.Solid.QUESTION_CIRCLE.create()));
        final var ethContractLink = NewTabAnchor.create(ethContractUrl,
                new Button(FontAwesome.Brands.ETHEREUM.create()));
        infoLinksLayout.add(signUpLink, feeScheduleLink, faqLink, ethContractLink);

        add(infoLinksLayout, comboBoxLayout, priceBlocksScroller, loadingText,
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

    public static MainTabSection create(ComboBoxValueChangeFunction marketsComboBoxValueChangeFunction,
                                        ComboBoxValueChangeFunction addPriceBlockFunction,
                                        String tokenComboBoxLabel, String signUpUrl,
                                        String feeScheduleUrl, String faqString, String ethContractUrl) {

        return new MainTabSection(marketsComboBoxValueChangeFunction,
                addPriceBlockFunction, tokenComboBoxLabel, signUpUrl, feeScheduleUrl, faqString, ethContractUrl);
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

    public void populateMarketDataComboBoxes(Set<String> items) {
        marketsComboBox.setItems(items.stream());

        basePairComboBox.setItems(items.stream()
                .filter(item -> item.contains("-"))
                .map(item -> item.split("-")[0])
                .collect(toCollection(TreeSet::new)).stream());
    }

    public void updateCurrentChart(VerticalLayout verticalLayout) {
        currentChart = verticalLayout;
        add(currentChart);
    }

    @FunctionalInterface
    public interface ComboBoxValueChangeFunction {
        void onChangeAction(VaadinService vaadinService, UI ui, String value);
    }
}
