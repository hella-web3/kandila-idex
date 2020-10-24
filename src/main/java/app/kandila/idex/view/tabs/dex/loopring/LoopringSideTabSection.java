package app.kandila.idex.view.tabs.dex.loopring;

import app.kandila.idex.view.common.NewTabAnchor;
import app.kandila.idex.view.tabs.dex.SideTabSection;
import com.flowingcode.vaadin.addons.fontawesome.FontAwesome;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

public class LoopringSideTabSection extends SideTabSection {
    public LoopringSideTabSection() {

        super(new HorizontalLayout[]{
                new HorizontalLayout(FontAwesome.Solid.HOME.create(), NewTabAnchor.create("https://loopring.org/#/", new Label("Website"))),
                new HorizontalLayout(FontAwesome.Solid.FILE_PDF.create(), NewTabAnchor.create("https://github.com/Loopring/protocols/blob/master/packages/loopring_v3/DESIGN.md",
                        new Label("Design Doc"))),
                new HorizontalLayout(FontAwesome.Solid.BLOG.create(), NewTabAnchor.create("https://loopring.org/#/blog",
                        new Label("Blog"))),
                new HorizontalLayout(FontAwesome.Solid.CODE.create(), NewTabAnchor.create("https://github.com/Loopring/protocols/tree/master/packages/loopring_v3/contracts",
                        new Label("ETH Contracts"))),
                new HorizontalLayout(FontAwesome.Brands.GITHUB.create(), NewTabAnchor.create("https://github.com/Loopring",
                        new Label("Repositories"))),
                new HorizontalLayout(FontAwesome.Brands.TWITTER.create(), NewTabAnchor.create("https://twitter.com/loopringorg",
                        new Label("Twitter"))),
                new HorizontalLayout(FontAwesome.Brands.DISCORD.create(), NewTabAnchor.create("https://discord.gg/KkYccYp",
                        new Label("Discord"))),
                new HorizontalLayout(FontAwesome.Brands.REDDIT.create(), NewTabAnchor.create("https://reddit.com/r/loopringorg",
                        new Label("Reddit"))),
                new HorizontalLayout(FontAwesome.Brands.MEDIUM.create(), NewTabAnchor.create("https://medium.com/loopring-protocol",
                        new Label("Medium")))
        }, "Loopring Exchange Info");
    }

    public static SideTabSection create() {

        return new LoopringSideTabSection();
    }
}
