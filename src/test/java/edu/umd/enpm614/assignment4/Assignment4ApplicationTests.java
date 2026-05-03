package edu.umd.enpm614.assignment4;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.junit.jupiter.SpringExtension;

@ExtendWith(SpringExtension.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class Assignment4ApplicationTests {
	public static WebDriver driver;

	@LocalServerPort
	private int port;

	@BeforeAll
	public static void setUpClass() throws Exception {
//		Download the version of chrome driver compatible with your OS
//		from here: https://chromedriver.storage.googleapis.com/index.html
//		Copy the unzipped file to "src/test/resources"
//		If you are using Windows, you may need to rename the file to "chromedriver.exe"
//		If you are using Mac/Linux, you may need to rename the file to "chromedriver"
//		Replace the string "chromedriver" below with the name of the file you copied (chromedriver.exe or chromedriver)
		SeleniumTest.setUpWebDriver("chromedriver");
		driver = new ChromeDriver();
	}

	@BeforeEach
	public void setUp () {
		driver.get("http://localhost:" + port + "/index");
	}

	@AfterAll
	public static void tearDownClass() {
		driver.quit();
	}

	@Test
	void contextLoads() throws InterruptedException {
		Thread.sleep(5000);
	}

}
