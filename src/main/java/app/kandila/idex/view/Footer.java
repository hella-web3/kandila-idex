package app.kandila.idex.view;

import app.kandila.idex.view.common.CenterHorLayout;
import app.kandila.idex.view.common.CenterVertLayout;
import com.flowingcode.vaadin.addons.fontawesome.FontAwesome;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.html.Anchor;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.html.Image;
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
        footerSocial.add(new Anchor("https://telegram.com", FontAwesome.Brands.TELEGRAM_PLANE.create()),
                new Anchor("https://twitter.com/AppKandila", TWITTER.create()),
                new Anchor("https://medium.com/kandila", FontAwesome.Brands.MEDIUM.create()),
                new Anchor("https://github.com/kandila-app", FontAwesome.Brands.GITHUB.create())
        );

        footerInfo.setWidthFull();
        footerInfo.add(new Text("2020 Copyright Kandila | Current Version: Alpha | All rights reserved."));

        footerlinks.setWidthFull();
        footerlinks.add(new Anchor("https://telegram.com", "About Us"),
                new Anchor("https://twitter.com", "Feedback"),
                new Anchor("https://twitter.com/AppKandila", "Blog"),
                new Anchor("https://medium.com", "Terms of Service"),
                new Anchor("https://medium.com", "Privacy Policy"),
                new Anchor("https://medium.com", "Team")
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
