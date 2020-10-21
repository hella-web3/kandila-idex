package app.kandila.idex.view.tabs.idex;

import app.kandila.idex.view.common.CenterHorLayout;
import app.kandila.idex.view.common.CenterVertLayout;
import app.kandila.idex.view.tabs.MainTabSection;
import app.kandila.idex.view.tabs.SideTabSection;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.progressbar.ProgressBar;
import com.vaadin.flow.server.VaadinService;

import java.util.function.BiConsumer;

public class IdexMainTabSection extends MainTabSection {
    final HorizontalLayout tickerLayout = CenterHorLayout.create();

    private Label loadingText = new Label("");

    private ProgressBar progressBar = new ProgressBar();

    private ComboBox<String> idexTokens = new ComboBox<>();

    private VerticalLayout currentChart = CenterVertLayout.create();

    private SideTabSection idexInfoLayout = IdexSideTabSection.create();

    private ButtonValueChange buttonValueChange;

    private BiConsumer<VaadinService, UI> showTickerButtonFunction;

    private IdexMainTabSection(ButtonValueChange buttonValueChange, BiConsumer<VaadinService, UI> showTickerButtonFunction) {
        super();

        progressBar.setIndeterminate(true);
        progressBar.setVisible(false);
        loadingText.setText("Loading Chart...");
        loadingText.setVisible(false);
        this.buttonValueChange = buttonValueChange;
        this.showTickerButtonFunction = showTickerButtonFunction;


        add(tickerLayout, currentChart);

        idexTokens.setLabel("IDEX Markets");
        idexTokens.addValueChangeListener(onChange ->
                buttonValueChange.buttonAction(VaadinService.getCurrent(), UI.getCurrent(), onChange.getValue())
        );

        add(createButton(), idexTokens, loadingText, progressBar);
    }

    public static IdexMainTabSection create(ButtonValueChange buttonValueChange, BiConsumer<VaadinService, UI> showTickerButtonFunction) {
        return new IdexMainTabSection(buttonValueChange, showTickerButtonFunction);
    }

    public HorizontalLayout getTickerLayout() {
        return tickerLayout;
    }

    @Override
    protected Button createButton() {
        final var button = new Button("View Tokens");
        button.addClickListener(onClick -> showTickerButtonFunction.accept(VaadinService.getCurrent(), UI.getCurrent()));

        return button;
    }

    public void updateCurrentChart(VerticalLayout verticalLayout) {
        remove(currentChart);
        currentChart = verticalLayout;
        add(currentChart);
    }

    public void showLoading() {
        progressBar.setVisible(true);
        loadingText.setVisible(true);
    }

    public void hideLoading() {
        progressBar.setVisible(false);
        loadingText.setVisible(false);
    }

    public ComboBox<String> getIdexTokens() {
        return idexTokens;
    }

    @FunctionalInterface
    public interface ButtonValueChange {
        void buttonAction(VaadinService vaadinService, UI ui, String value);
    }
}
