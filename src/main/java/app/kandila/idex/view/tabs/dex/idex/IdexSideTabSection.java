package app.kandila.idex.view.tabs.dex.idex;

import app.kandila.idex.view.tabs.dex.ExchangeSocialDetails;
import app.kandila.idex.view.tabs.dex.SideTabSection;

public class IdexSideTabSection extends SideTabSection {
    public IdexSideTabSection() {

        super(ExchangeSocialDetails.create()
                .home("https://idex.io/")
                .whitepaper("https://idex.io/document/IDEX-2-0-Whitepaper-2019-10-31.pdf", "White Paper")
                .blog("https://blog.idex.io/")
                .code("https://github.com/idexio/idex-contracts", "ETH Contracts")
                .github("https://github.com/idexio")
                .twitter("https://twitter.com/idexio")
                .discord("https://discordapp.com/invite/UHAGGBz")
                .reddit("https://www.reddit.com/r/IDEX/")
                .medium("https://medium.com/idex"), "IDEX Exchange Info");
    }

    public static SideTabSection create() {
        return new IdexSideTabSection();
    }
}
