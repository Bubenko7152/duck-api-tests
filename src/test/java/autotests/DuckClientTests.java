package autotests;

import base.BaseTest;
import autotests.clients.DuckClient;
import autotests.payloads.CreateDuckRequest;
import autotests.payloads.DuckModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.testng.annotations.Test;

public class DuckClientTests extends BaseTest {

    @Autowired
    private DuckClient duckClient;

    @Test(description = "Создание и проверка утки")
    public void testDuckScenario() {
        // Данные для утки
        CreateDuckRequest createReq = new CreateDuckRequest(
                "Tina",
                "white",
                10,
                2,
                "yellow"
        );

        DuckModel expectedModel = new DuckModel(
                "Tina",
                "white",
                10,
                2,
                "yellow"
        );

        // 1. Создаём утку
        duckClient.createDuck(createReq);

        // 2. Проверяем ответ на создание
        duckClient.validateCreateDuckResponse();

        // 3. Получаем свойства утки по имени
        duckClient.getDuckProperties("Tina");

        // 4. Проверяем свойства утки
        duckClient.validateDuckProperties(expectedModel);
    }
}