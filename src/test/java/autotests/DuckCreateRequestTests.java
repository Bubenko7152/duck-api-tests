package autotests;

import base.BaseTest;
import autotests.clients.DuckClient;
import autotests.payloads.CreateDuckRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DuckCreateRequestTests extends BaseTest {

    @Autowired
    private DuckClient duckClient;

    @DataProvider(name = "duckData")
    public Object[][] duckData() {
        return new Object[][]{
                {"Luna",   "white", 10, 2, "yellow"},
                {"Bob",    "black",  7, 1, "orange"},
                {"Cherry", "red",    8, 2, "pink"}
        };
    }

    @Test(dataProvider = "duckData", description = "Параметризованный тест на создание утки")
    public void createDuckTest(String name,
                               String color,
                               int height,
                               int weight,
                               String beakColor) {

        CreateDuckRequest request = new CreateDuckRequest(
                name,
                color,
                height,
                weight,
                beakColor
        );

        // Создаём утку
        duckClient.createDuck(request);

        // Проверяем ответ на создание
        duckClient.validateCreateDuckResponse();
    }
}