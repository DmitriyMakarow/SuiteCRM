package tests;

import org.openqa.selenium.By;
import org.testng.annotations.Test;
import wrappers.AddressTextarea;
import wrappers.Input;

import static java.lang.Thread.sleep;

public class NewAccountTest extends BaseTest {

    @Test
    public void checkAddNewAccount() throws InterruptedException {
        driver.get("https://demo.suiteondemand.com/index.php?module=Users&action=Login");
        driver.findElement(By.id("user_name")).sendKeys("will");
        driver.findElement(By.id("username_password")).sendKeys("will");
        driver.findElement(By.name("Login")).click();
        driver.get("https://demo.suiteondemand.com/index.php?module=Accounts&action=EditView&return_module=" +
                "Accounts&return_action=DetailView");
        sleep(2000);
        new Input(driver, "Name").write("test");
        sleep(2000);
        new Input(driver, "Office Phone").write("+1234567890");
        sleep(2000);
        new Input(driver, "Fax").write("+1234567890");
        sleep(2000);
        new Input(driver, "Website").write("avito.ru");
        sleep(2000);
        new AddressTextarea(driver, "Billing Address", "Street").write("test1");
        sleep(2000);
        new AddressTextarea(driver, "Shipping Address", "Street").write("test2");
        sleep(2000);



    }
}
