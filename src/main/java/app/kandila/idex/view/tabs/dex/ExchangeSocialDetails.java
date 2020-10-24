package app.kandila.idex.view.tabs.dex;

import app.kandila.idex.view.common.NewTabAnchor;
import com.flowingcode.vaadin.addons.fontawesome.FontAwesome;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class ExchangeSocialDetails extends VerticalLayout {
    private HorizontalLayout home;

    private HorizontalLayout whitepaper;

    private HorizontalLayout blog;

    private HorizontalLayout code;

    private HorizontalLayout github;

    private HorizontalLayout twitter;

    private HorizontalLayout discord;

    private HorizontalLayout reddit;

    private HorizontalLayout medium;

    private ExchangeSocialDetails() {
        super();
    }

    public static ExchangeSocialDetails create() {
        return new ExchangeSocialDetails();
    }

    public HorizontalLayout getHome() {
        return home;
    }

    public ExchangeSocialDetails home(String home) {
        this.home = new HorizontalLayout(FontAwesome.Solid.HOME.create(), NewTabAnchor.create(home, new Label("Website")));
        add(this.home);
        return this;
    }

    public HorizontalLayout getWhitepaper() {
        return whitepaper;
    }

    public ExchangeSocialDetails whitepaper(String whitepaper, String label) {
        this.whitepaper = new HorizontalLayout(FontAwesome.Solid.FILE_PDF.create(), NewTabAnchor.create(whitepaper, new Label(label)));
        add(this.whitepaper);
        return this;
    }

    public HorizontalLayout getBlog() {
        return blog;
    }

    public ExchangeSocialDetails blog(String blog) {
        this.blog = new HorizontalLayout(FontAwesome.Solid.BLOG.create(), NewTabAnchor.create(blog, new Label("Blog")));
        add(this.blog);
        return this;
    }

    public HorizontalLayout getCode() {
        return code;
    }

    public ExchangeSocialDetails code(String code, String label) {
        this.code = new HorizontalLayout(FontAwesome.Solid.CODE.create(), NewTabAnchor.create(code, new Label(label)));
        add(this.code);
        return this;
    }

    public HorizontalLayout getGithub() {
        return github;
    }

    public ExchangeSocialDetails github(String github) {
        this.github = new HorizontalLayout(FontAwesome.Brands.GITHUB.create(), NewTabAnchor.create(github, new Label("Repositories")));
        add(this.github);
        return this;
    }

    public HorizontalLayout getTwitter() {
        return twitter;
    }

    public ExchangeSocialDetails twitter(String twitter) {
        this.twitter = new HorizontalLayout(FontAwesome.Brands.TWITTER.create(), NewTabAnchor.create(twitter, new Label("Twitter")));
        add(this.twitter);
        return this;
    }

    public HorizontalLayout getDiscord() {
        return discord;
    }

    public ExchangeSocialDetails discord(String discord) {
        this.discord = new HorizontalLayout(FontAwesome.Brands.DISCORD.create(), NewTabAnchor.create(discord, new Label("Discord")));
        add(this.discord);
        return this;
    }

    public HorizontalLayout getReddit() {
        return reddit;
    }

    public ExchangeSocialDetails reddit(String reddit) {
        this.reddit = new HorizontalLayout(FontAwesome.Brands.REDDIT.create(), NewTabAnchor.create(reddit, new Label("Reddit")));
        add(this.reddit);
        return this;
    }

    public HorizontalLayout getMedium() {
        return medium;
    }

    public ExchangeSocialDetails medium(String medium) {
        this.medium = new HorizontalLayout(FontAwesome.Brands.MEDIUM.create(), NewTabAnchor.create(medium, new Label("Medium")));
        add(this.medium);
        return this;
    }
}
