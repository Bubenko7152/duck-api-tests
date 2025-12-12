package base;

import autotests.CitrusConfig;
import com.consol.citrus.dsl.testng.TestNGCitrusTestRunner;
import com.consol.citrus.http.client.HttpClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;

// Allure
import io.qameta.allure.testng.AllureTestNg;
import org.testng.annotations.Listeners;

@ContextConfiguration(classes = CitrusConfig.class)
@Listeners({AllureTestNg.class})
public abstract class BaseTest extends TestNGCitrusTestRunner {

    // общий http-клиент для всех тестов Citrus
    @Autowired
    protected HttpClient duckClient;
}