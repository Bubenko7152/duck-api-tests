package autotests;

import com.consol.citrus.dsl.testng.TestNGCitrusTestRunner;
import com.consol.citrus.http.client.HttpClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;

@ContextConfiguration(classes = CitrusConfig.class)
public class BaseTest extends TestNGCitrusTestRunner {

    // общий http-клиент для всех тестов
    @Autowired
    protected HttpClient duckClient;
}