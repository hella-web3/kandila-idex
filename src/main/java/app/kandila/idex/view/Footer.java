package app.kandila.idex.view;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.html.Anchor;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import static com.vaadin.flow.component.icon.VaadinIcon.TWITTER;

public class Footer extends VerticalLayout {
    public Footer(Text errorDebugText) {

        HorizontalLayout footerSocial = new HorizontalLayout();
        footerSocial.setWidthFull();
        footerSocial.setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
        footerSocial.setAlignItems(FlexComponent.Alignment.CENTER);
        footerSocial.setSpacing(true);
        footerSocial.setPadding(true);
        footerSocial.add(new Anchor("https://telegram.com", FontAwesome.Brands.TELEGRAM_PLANE.create()),
                new Anchor("https://twitter.com", TWITTER.create()),
                new Anchor("https://medium.com", FontAwesome.Brands.MEDIUM.create())
        );

        HorizontalLayout footerInfo = new HorizontalLayout();
        footerInfo.setWidthFull();
        footerInfo.setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
        footerInfo.setAlignItems(FlexComponent.Alignment.CENTER);
        footerInfo.setSpacing(true);
        footerInfo.add(new Text("2020 Copyright Kandila | Current Version: Alpha | All rights reserved."));

        HorizontalLayout footerlinks = new HorizontalLayout();
        footerlinks.setWidthFull();
        footerlinks.setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
        footerlinks.setAlignItems(FlexComponent.Alignment.CENTER);
        footerlinks.setSpacing(true);
        footerlinks.add(new Anchor("https://telegram.com", "About Us"),
                new Anchor("https://twitter.com", "Feedback"),
                new Anchor("https://medium.com", "Blog"),
                new Anchor("https://medium.com", "Terms of Service"),
                new Anchor("https://medium.com", "Privacy Policy"),
                new Anchor("https://medium.com", "Team")
        );


        final Image footerLogo = new Image("frontend/img/kandila-logo1@2x.png", "Kandila");
        footerLogo.setHeight("250px");

        VerticalLayout footerMission = new VerticalLayout();
        footerMission.setWidthFull();
        footerMission.setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
        footerMission.setAlignItems(FlexComponent.Alignment.CENTER);
        footerMission.setHorizontalComponentAlignment(FlexComponent.Alignment.CENTER);
        footerMission.add(footerLogo,
                new Text("Kandila's mission is to become an Enrichment " +
                        "layer over the Decentralized Exchange Ecosystem.")
        );

        add(new Hr(),
                errorDebugText,
                footerlinks,
                footerSocial,
                footerInfo,
                footerMission);

        setWidthFull();
        setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
    }
}
