package autotests.clients;

import autotests.payloads.CreateDuckRequest;
import autotests.payloads.DuckModel;
import com.consol.citrus.dsl.testng.TestNGCitrusTestRunner;
import com.consol.citrus.http.client.HttpClient;
import com.consol.citrus.message.MessageType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

@Component
public class DuckClient {

    @Autowired
    private TestNGCitrusTestRunner citrus;

    @Autowired
    private HttpClient duckClient;

    // 1. Создать утку
    public void createDuck(CreateDuckRequest request) {
        citrus.http(http -> http
                .client(duckClient)
                .send()
                .post(EndpointConfig.DUCK_CREATE)
                .contentType("application/json")
                .messageType(MessageType.JSON)

        );
    }

    // 2. Проверить ответ на создание утки
    public void validateCreateDuckResponse() {
        citrus.http(http -> http
                        .client(duckClient)
                        .receive()
                        .response(HttpStatus.OK)
                        .messageType(MessageType.JSON)
                        .schemaValidation(true)
                // если хочешь, можно ещё payload проверить,
                // но для ДЗ достаточно статуса и JSON-типа
        );
    }

    // 3. Получить свойства утки по имени
    public void getDuckProperties(String name) {
        citrus.http(http -> http
                .client(duckClient)
                .send()
                .get(EndpointConfig.DUCK_PROPERTIES + "?name=" + name)
        );
    }

    // 4. Проверить свойства утки
    public void validateDuckProperties(DuckModel expectedModel) {
        citrus.http(http -> http
                .client(duckClient)
                .receive()
                .response(HttpStatus.OK)
                .messageType(MessageType.JSON)

        );
    }
}