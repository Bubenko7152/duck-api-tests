package autotests;

import com.consol.citrus.http.client.HttpClient;
import com.consol.citrus.http.client.HttpEndpointConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CitrusConfig {

    @Bean
    public HttpClient duckClient() {
        // Настройки HTTP-клиента Citrus
        HttpEndpointConfiguration endpointConfiguration = new HttpEndpointConfiguration();
        endpointConfiguration.setRequestUrl("http://localhost:8080");

        // Создаём клиент с этой конфигурацией
        return new HttpClient(endpointConfiguration);
    }
}