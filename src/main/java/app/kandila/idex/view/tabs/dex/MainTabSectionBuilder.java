package app.kandila.idex.view.tabs.dex;

public class MainTabSectionBuilder {
    private MainTabSection.ComboBoxValueChangeFunction marketsComboBoxValueChangeFunction;

    private MainTabSection.ComboBoxValueChangeFunction addPriceBlockFunction;

    private String marketsComboBoxLabel;

    private String signUpUrl;

    private String feeScheduleUrl;

    private String faqUrl;

    private String ethContractUrl;

    private String newsUrl;

    public MainTabSectionBuilder marketsComboBoxValueChangeFunction(MainTabSection.ComboBoxValueChangeFunction marketsComboBoxValueChangeFunction) {
        this.marketsComboBoxValueChangeFunction = marketsComboBoxValueChangeFunction;
        return this;
    }

    public MainTabSectionBuilder addPriceBlockFunction(MainTabSection.ComboBoxValueChangeFunction addPriceBlockFunction) {
        this.addPriceBlockFunction = addPriceBlockFunction;
        return this;
    }

    public MainTabSectionBuilder marketsComboBoxLabel(String marketsComboBoxLabel) {
        this.marketsComboBoxLabel = marketsComboBoxLabel;
        return this;
    }

    public MainTabSectionBuilder signUpUrl(String signUpUrl) {
        this.signUpUrl = signUpUrl;
        return this;
    }

    public MainTabSectionBuilder feeScheduleUrl(String feeScheduleUrl) {
        this.feeScheduleUrl = feeScheduleUrl;
        return this;
    }

    public MainTabSectionBuilder faqUrl(String faqUrl) {
        this.faqUrl = faqUrl;
        return this;
    }

    public MainTabSectionBuilder ethContractUrl(String ethContractUrl) {
        this.ethContractUrl = ethContractUrl;
        return this;
    }

    public MainTabSectionBuilder newsUrl(String newsUrl) {
        this.newsUrl = newsUrl;
        return this;
    }

    public MainTabSection create() {
        return new MainTabSection(marketsComboBoxValueChangeFunction,
                addPriceBlockFunction,
                marketsComboBoxLabel,
                signUpUrl,
                feeScheduleUrl,
                faqUrl,
                ethContractUrl, newsUrl);
    }
}