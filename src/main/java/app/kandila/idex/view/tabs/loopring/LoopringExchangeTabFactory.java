package app.kandila.idex.view.tabs.loopring;

import app.kandila.idex.service.IdexHttpServiceImpl;
import app.kandila.idex.view.common.CenterVertLayout;
import app.kandila.idex.view.priceblock.PriceBlock;
import app.kandila.idex.view.tabs.ExchangeTab;
import app.kandila.idex.view.tabs.SideTabSection;
import app.kandila.idex.view.tabs.idex.IdexMainTabSection;
import app.kandila.idex.view.tabs.idex.IdexSideTabSection;
import com.flowingcode.vaadin.addons.fontawesome.FontAwesome;
import com.github.appreciated.apexcharts.ApexChartsBuilder;
import com.github.appreciated.apexcharts.config.builder.ChartBuilder;
import com.github.appreciated.apexcharts.config.builder.PlotOptionsBuilder;
import com.github.appreciated.apexcharts.config.builder.TitleSubtitleBuilder;
import com.github.appreciated.apexcharts.config.builder.TooltipBuilder;
import com.github.appreciated.apexcharts.config.builder.XAxisBuilder;
import com.github.appreciated.apexcharts.config.builder.YAxisBuilder;
import com.github.appreciated.apexcharts.config.chart.Type;
import com.github.appreciated.apexcharts.config.plotoptions.builder.CandlestickBuilder;
import com.github.appreciated.apexcharts.config.plotoptions.candlestick.builder.ColorsBuilder;
import com.github.appreciated.apexcharts.config.xaxis.XAxisType;
import com.github.appreciated.apexcharts.helper.Coordinate;
import com.github.appreciated.apexcharts.helper.Series;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.server.VaadinService;
import com.vaadin.flow.spring.annotation.SpringComponent;
import de.mekaso.vaadin.addon.compani.Animator;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.Optional;

import static app.kandila.idex.view.tabs.ExchangeTab.getISOString;
import static app.kandila.idex.view.tabs.MainTabSection.setSpinner;

@SpringComponent
public class LoopringExchangeTabFactory implements InitializingBean {

    private SideTabSection sideTabSection = LoopringSideTabSection.create();

    private LoopringMainTabSection mainTabSection = LoopringMainTabSection.create(this::getCandlesAndBuildChart, this::addTicker);

    public ExchangeTab create() {
        return ExchangeTab.create(mainTabSection, sideTabSection);
    }

    @Override
    public void afterPropertiesSet() {


        showExchangeInfo();
    }

    private void showExchangeInfo() {


    }

    private void addTicker(VaadinService vaadinService, UI currentUI) {


    }

    private void getCandlesAndBuildChart(VaadinService vaadinService, UI currentUI, String market) {

    }
}
