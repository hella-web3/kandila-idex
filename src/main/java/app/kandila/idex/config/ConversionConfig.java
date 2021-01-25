package app.kandila.idex.config;

import app.kandila.idex.convert.IdexTickerToPriceBlock;
import app.kandila.idex.convert.LoopringTickerToPriceBlock;
import app.kandila.idex.convert.UiConversionService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.convert.ConversionService;

@Configuration
public class ConversionConfig {

    @Bean
    public ConversionService conversionService() {
        UiConversionService service = new UiConversionService();
        service.addConverter(new IdexTickerToPriceBlock());
        service.addConverter(new LoopringTickerToPriceBlock());

        return service;
    }
}
