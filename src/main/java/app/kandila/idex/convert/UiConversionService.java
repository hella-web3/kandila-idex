package app.kandila.idex.convert;

import org.springframework.core.convert.support.DefaultConversionService;

public class UiConversionService extends DefaultConversionService {

    @Override
    public <T> T convert(Object source, Class<T> targetType) {

        return super.convert(source, targetType);
    }
}
