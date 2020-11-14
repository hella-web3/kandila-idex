package app.kandila.idex.view.tabs.dex;

import app.kandila.idex.view.common.NewTabAnchor;
import com.flowingcode.vaadin.addons.fontawesome.FontAwesome;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

public class MainTabSectionInfoLinks extends HorizontalLayout {
    private final NewTabAnchor signUpLink;

    private final NewTabAnchor feeLink;

    private final NewTabAnchor faqLink;

    private final NewTabAnchor ethContractLink;

    private final NewTabAnchor newsLink;

    private MainTabSectionInfoLinks(String signUpUrl, String feeScheduleUrl, String faqUrl, String ethContractUrl, String newsUrl) {

        signUpLink = createButton(signUpUrl, FontAwesome.Solid.USER_PLUS.create(), "Sign up for DEX");
        feeLink = createButton(feeScheduleUrl, new Label("Fees"), "Fees Schedule");
        faqLink = createButton(faqUrl, FontAwesome.Solid.QUESTION_CIRCLE.create(), "FAQ");
        ethContractLink = createButton(ethContractUrl, FontAwesome.Brands.ETHEREUM.create(), "ETH Contract");
        newsLink = createButton(newsUrl, FontAwesome.Solid.NEWSPAPER.create(), "News");

        setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
        setAlignItems(FlexComponent.Alignment.CENTER);

        add(signUpLink, feeLink, faqLink, ethContractLink, newsLink);
    }

    public static MainTabSectionInfoLinksBuilder builder() {
        return new MainTabSectionInfoLinksBuilder();
    }

    private NewTabAnchor createButton(String url, Component icon, String tooltipText) {
        final var button = new Button(icon);
        button.getElement().setAttribute("title", tooltipText);

        final var link = NewTabAnchor.create(url, button);

        return link;
    }

    public static class MainTabSectionInfoLinksBuilder {
        private String signUpUrl;

        private String feeScheduleUrl;

        private String faqUrl;

        private String ethContractUrl;

        private String newsUrl;

        private MainTabSectionInfoLinksBuilder() {
        }

        public MainTabSectionInfoLinksBuilder setSignUpUrl(String signUpUrl) {
            this.signUpUrl = signUpUrl;
            return this;
        }

        public MainTabSectionInfoLinksBuilder setFeeScheduleUrl(String feeScheduleUrl) {
            this.feeScheduleUrl = feeScheduleUrl;
            return this;
        }

        public MainTabSectionInfoLinksBuilder setFaqUrl(String faqUrl) {
            this.faqUrl = faqUrl;
            return this;
        }

        public MainTabSectionInfoLinksBuilder setEthContractUrl(String ethContractUrl) {
            this.ethContractUrl = ethContractUrl;
            return this;
        }

        public MainTabSectionInfoLinksBuilder setNewsUrl(String newsUrl) {
            this.newsUrl = newsUrl;
            return this;
        }

        public MainTabSectionInfoLinks create() {
            return new MainTabSectionInfoLinks(signUpUrl, feeScheduleUrl, faqUrl, ethContractUrl, newsUrl);
        }
    }
}
