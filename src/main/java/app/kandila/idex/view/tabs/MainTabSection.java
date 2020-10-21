package app.kandila.idex.view.tabs;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.progressbar.ProgressBar;

public abstract class MainTabSection extends VerticalLayout {
    protected Label loadingText = new Label("");

    protected ProgressBar progressBar = new ProgressBar();

    public MainTabSection() {
        super();

        progressBar.setIndeterminate(true);
        progressBar.setVisible(false);
        loadingText.setText("Loading Chart...");
        loadingText.setVisible(false);
        
        setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
        setAlignItems(FlexComponent.Alignment.CENTER);
        setAlignSelf(Alignment.CENTER);
        setSpacing(true);
        setPadding(true);
        setMargin(true);
        setWidthFull();
        setHeightFull();
    }

    protected abstract Button createButton();

    public void showLoading() {
        progressBar.setVisible(true);
        loadingText.setVisible(true);
    }

    public void hideLoading() {
        progressBar.setVisible(false);
        loadingText.setVisible(false);
    }
}
