package app.kandila.idex.view.tabs.dex.loopring;

import app.kandila.idex.view.tabs.dex.ExchangeSocialDetails;
import app.kandila.idex.view.tabs.dex.SideTabSection;

public class LoopringSideTabSection extends SideTabSection {
    public LoopringSideTabSection() {

        super(ExchangeSocialDetails.create()
                .home("https://loopring.io/invite/6786")
                .whitepaper("https://github.com/Loopring/protocols/blob/master/packages/loopring_v3/DESIGN.md", "Design Doc")
                .blog("https://loopring.org/#/blog")
                .code("https://github.com/Loopring/protocols/tree/master/packages/loopring_v3/contracts", "ETH Contracts")
                .github("https://github.com/Loopring")
                .twitter("https://twitter.com/loopringorg")
                .discord("https://discord.gg/KkYccYp")
                .reddit("https://reddit.com/r/loopringorg")
                .medium("https://medium.com/loopring-protocol"), "Loopring Exchange Info");
    }

    public static SideTabSection create() {
        return new LoopringSideTabSection();
    }
}
