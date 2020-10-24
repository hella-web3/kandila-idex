package app.kandila.idex.view.tabs.dex.idex;

import app.kandila.idex.view.common.NewTabAnchor;
import app.kandila.idex.view.tabs.dex.SideTabSection;
import com.flowingcode.vaadin.addons.fontawesome.FontAwesome;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

public class IdexSideTabSection extends SideTabSection {
    public IdexSideTabSection() {

        super(new HorizontalLayout[]{
                new HorizontalLayout(FontAwesome.Solid.HOME.create(), NewTabAnchor.create("https://idex.io/", new Label("Website"))),
                new HorizontalLayout(FontAwesome.Solid.FILE_PDF.create(), NewTabAnchor.create("https://idex.io/document/IDEX-2-0-Whitepaper-2019-10-31.pdf",
                        new Label("White Paper"))),
                new HorizontalLayout(FontAwesome.Solid.BLOG.create(), NewTabAnchor.create("https://blog.idex.io/",
                        new Label("Blog"))),
                new HorizontalLayout(FontAwesome.Solid.CODE.create(), NewTabAnchor.create("https://github.com/idexio/idex-contracts",
                        new Label("ETH Contracts"))),
                new HorizontalLayout(FontAwesome.Brands.GITHUB.create(), NewTabAnchor.create("https://github.com/idexio",
                        new Label("Repositories"))),
                new HorizontalLayout(FontAwesome.Brands.TWITTER.create(), NewTabAnchor.create("https://twitter.com/idexio",
                        new Label("Twitter"))),
                new HorizontalLayout(FontAwesome.Brands.DISCORD.create(), NewTabAnchor.create("https://discordapp.com/invite/UHAGGBz",
                        new Label("Discord"))),
                new HorizontalLayout(FontAwesome.Brands.REDDIT.create(), NewTabAnchor.create("https://www.reddit.com/r/IDEX/",
                        new Label("Reddit"))),
                new HorizontalLayout(FontAwesome.Brands.REDDIT.create(), NewTabAnchor.create("https://medium.com/idex",
                        new Label("Medium")))
        }, "IDEX Exchange Info");
    }

    public static SideTabSection create() {

        return new IdexSideTabSection();
    }
}
