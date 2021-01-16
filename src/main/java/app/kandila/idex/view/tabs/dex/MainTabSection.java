package app.kandila.idex.view.tabs.dex;

import app.kandila.idex.view.common.CenterHorLayout;
import app.kandila.idex.view.common.CenterVertLayout;
import app.kandila.idex.view.div.toppair.TopPairDiv;
import app.kandila.idex.view.div.toppair.TopPairListContainer;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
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
import com.vaadin.flow.server.VaadinSession;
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

    protected final Label loadingText = new Label("");

    protected final ProgressBar progressBar = new ProgressBar();

    protected ComboBoxValueChangeFunction marketsComboBoxValueChangeFunction;

    protected VerticalLayout currentChart = CenterVertLayout.create();

    protected ComboBox<String> marketsComboBox;

    protected ComboBox<String> basePairComboBox;

    protected Scroller priceBlocksScroller;

    protected HorizontalLayout mainView;

    protected ComboBoxValueChangeFunction addPriceBlockFunction;

    MainTabSection(ComboBoxValueChangeFunction marketsComboBoxValueChangeFunction,
                   ComboBoxValueChangeFunction addPriceBlockFunction,
                   String marketsComboBoxLabel, String signUpUrl,
                   String feeScheduleUrl, String faqUrl, String ethContractUrl, String newsUrl) {
        super();

        this.marketsComboBoxValueChangeFunction = marketsComboBoxValueChangeFunction;
        this.addPriceBlockFunction = addPriceBlockFunction;

        marketsComboBox = MainTabComboBox.create(marketsComboBoxLabel);
        marketsComboBox.addValueChangeListener(onChange ->
                marketsComboBoxValueChangeFunction.onChangeAction(VaadinService.getCurrent(),
                        UI.getCurrent(), VaadinSession.getCurrent(), onChange.getValue())
        );


        basePairComboBox = MainTabComboBox.create("Prices by Base Pair");
        basePairComboBox.addValueChangeListener(onChange ->
                addPriceBlockFunction.onChangeAction(VaadinService.getCurrent(),
                        UI.getCurrent(), VaadinSession.getCurrent(), onChange.getValue())
        );


        priceBlocksScroller = new Scroller(tickerLayout, Scroller.ScrollDirection.HORIZONTAL);
        priceBlocksScroller.setWidthFull();


        comboBoxLayout.add(createHomeButton(), basePairComboBox, marketsComboBox);

        final var mainTabSectionInfoLinks = MainTabSectionInfoLinks.builder()
                .setEthContractUrl(ethContractUrl)
                .setFaqUrl(faqUrl)
                .setFeeScheduleUrl(feeScheduleUrl)
                .setNewsUrl(newsUrl)
                .setSignUpUrl(signUpUrl)
                .create();

        this.mainView = getMainView();

        add(mainTabSectionInfoLinks, comboBoxLayout, mainView, priceBlocksScroller, loadingText, progressBar, currentChart);

        setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
        setAlignItems(FlexComponent.Alignment.CENTER);
        setAlignSelf(Alignment.CENTER);
        setSpacing(true);
        setPadding(false);
        setWidthFull();
        setHeightFull();

        progressBar.setIndeterminate(true);
        progressBar.setVisible(false);
        loadingText.setText("Loading Chart...");
        loadingText.setVisible(false);
    }

    public static MainTabSectionBuilder builder() {
        return new MainTabSectionBuilder();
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

    private HorizontalLayout getMainView() {
        final HorizontalLayout centerHorLayout = new HorizontalLayout();

        final TopPairListContainer topPairListContainer = new TopPairListContainer();
        topPairListContainer.add(new Label("Top Pairs By Volume"));
        topPairListContainer.add(new TopPairDiv());

        centerHorLayout.add(topPairListContainer);

        return centerHorLayout;
    }

    private Button createHomeButton() {
        final var button = new Button("Dashboard");
        button.getElement().setAttribute("title", "DEX Home Dashboard");
        button.addClickListener(clickEvent ->
                System.out.println("clickEvent = " + clickEvent)
        );
        button.addThemeVariants(ButtonVariant.LUMO_CONTRAST, ButtonVariant.LUMO_LARGE);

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
        mainView.removeAll();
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
        void onChangeAction(VaadinService vaadinService, UI ui, VaadinSession vaadinSession, String value);
    }

    public class TopPair {
        String s;

        public String getS() {
            return s;
        }

        public TopPair setS(String s) {
            this.s = s;
            return this;
        }
    }
}
