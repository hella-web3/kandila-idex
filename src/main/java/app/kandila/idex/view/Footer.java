package app.kandila.idex.view;

import app.kandila.idex.view.common.CenterHorLayout;
import app.kandila.idex.view.common.CenterVertLayout;
import app.kandila.idex.view.common.NewTabAnchor;
import com.flowingcode.vaadin.addons.fontawesome.FontAwesome;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.html.Anchor;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import static com.vaadin.flow.component.icon.VaadinIcon.TWITTER;

public class Footer extends VerticalLayout {
    private final CenterHorLayout footerSocial = CenterHorLayout.create().withPadding();

    private final CenterHorLayout footerInfo = CenterHorLayout.create();

    private final CenterHorLayout footerlinks = CenterHorLayout.create();

    private final CenterVertLayout footerMission = CenterVertLayout.create();

    private Footer() {

        footerSocial.setWidthFull();
        footerSocial.add(NewTabAnchor.create("https://telegram.com", FontAwesome.Brands.TELEGRAM_PLANE.create()),
                NewTabAnchor.create("https://twitter.com/AppKandila", FontAwesome.Brands.TWITTER.create()),
                NewTabAnchor.create("https://medium.com/kandila", FontAwesome.Brands.MEDIUM.create()),
                NewTabAnchor.create("https://github.com/kandila-app", FontAwesome.Brands.GITHUB.create()),
                NewTabAnchor.create("https://www.linkedin.com/company/kandila-app/about/", FontAwesome.Brands.LINKEDIN.create())
        );

        footerInfo.setWidthFull();
        footerInfo.add(new Text("2020 Copyright Kandila | Current Version: Alpha | All rights reserved."));

        footerlinks.setWidthFull();
        footerlinks.add(NewTabAnchor.create("https://info.kandila.app", new Label("About Us")),
                NewTabAnchor.create("https://forms.gle/vFwqqPcURtsmxGyTA", new Label("Feedback")),
                NewTabAnchor.create("https://medium.com/kandila", new Label("Blog")),
                NewTabAnchor.create("https://info.kandila.app", new Label("Terms of Service")),
                NewTabAnchor.create("https://info.kandila.app", new Label("Privacy Policy")),
                NewTabAnchor.create("https://info.kandila.app", new Label("Team"))
        );

        final Image footerLogo = new Image("frontend/img/kandila-logo1@2x.png", "Kandila");
        footerLogo.setHeight("250px");

        footerMission.setWidthFull();
        footerMission.add(footerLogo,
                new Text("Kandila's mission is to become an Enrichment " +
                        "layer over the Decentralized Exchange Ecosystem.")
        );

        add(new Hr(),
                footerlinks,
                footerSocial,
                footerInfo,
                footerMission);

        setWidthFull();
        setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
    }

    public static Footer create() {
        return new Footer();
    }
}
