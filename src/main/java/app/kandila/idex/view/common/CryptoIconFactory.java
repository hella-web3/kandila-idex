package app.kandila.idex.view.common;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.server.StreamResource;
import org.springframework.core.io.ClassPathResource;

import java.io.ByteArrayInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import static java.lang.String.format;

public class CryptoIconFactory {
    public static Image getCryptoIcon(String tokenName, UI ui) throws FileNotFoundException {

        UI.setCurrent(ui);
        return getCryptoIcon(tokenName);
    }

    public static Image getCryptoIcon(String tokenName) throws FileNotFoundException {

        final String formattedImageName = format("tokens-32/%s.png", tokenName).toLowerCase();
        final var imgFile = new ClassPathResource(formattedImageName);

        try (ByteArrayInputStream bytes =
                     new ByteArrayInputStream(imgFile.getInputStream().readAllBytes())) {

            return new Image(new StreamResource(tokenName, () -> bytes), tokenName);
        } catch (FileNotFoundException e) {
            throw e;
        } catch (IOException e2) {
            return new Image();
        }
    }

    public static Image getCryptoIconForTradingPair(String label) throws IOException {

        String tokenName;

        try {
            tokenName = label.split("-")[0];
            return getCryptoIcon(tokenName);
        } catch (FileNotFoundException e) {

            tokenName = label.split("-")[1];
            return getCryptoIcon(tokenName);
        }
    }
}
