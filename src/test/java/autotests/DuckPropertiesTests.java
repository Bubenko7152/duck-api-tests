package autotests;

import base.BaseTest;
import com.consol.citrus.annotations.CitrusResource;
import com.consol.citrus.annotations.CitrusTest;
import com.consol.citrus.dsl.runner.TestRunner;
import com.consol.citrus.message.MessageType;
import org.springframework.http.HttpStatus;
import org.testng.annotations.Test;

public class DuckPropertiesTests extends BaseTest {

    @Test(description = "Несуществующий ID – утки нет в БД")
    @CitrusTest
    public void duckNotExistsTest(@CitrusResource TestRunner runner) {

        // Отправляем запрос с несуществующим id
        runner.http(http -> http
                .client(duckClient)
                .send()
                .get("/api/duck/action/properties?id=0"));

        // Проверяем ответ: 404 и какой-то JSON
        runner.http(http -> http
                .client(duckClient)
                .receive()
                .response(HttpStatus.NOT_FOUND)
                .messageType(MessageType.JSON)
                .payload("@ignore@"));
    }
}