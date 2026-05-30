package tests;

import dto.Account;
import dto.AccountFactory;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import static com.google.common.base.Ascii.equalsIgnoreCase;
import static java.lang.Thread.sleep;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class AddAccountTest extends BaseTest {

    Account account = Account.builder()
            .name("test_name29")
            .phone("+123456789")
            .fax("+987654321")
            .website("avito.ru")
            .street1("test_street1")
            .street2("test_street2")
            .city1("test_city1")
            .city2("test_city2")
            .region1("test_region1")
            .region2("test_region2")
            .postalCode1("190000")
            .postalCode2("190001")
            .country1("Russia")
            .country2("Belarus")
            .employees("employee_test")
            .type("Other")
            .industry("Banking")
            .optedOut("Opted Out")
            .invalid("Invalid")
            .description("test_description")
            .annualRevenue("test")
            .build();

    Account account2 = Account.builder()
            .phone("+123456789")
            .fax("+987654321")
            .website("avito.ru")
            .street1("test_street1")
            .build();

    Account account3 = AccountFactory.getAccount("Company_name5", "Other", "Banking",
            "Opted Out", "Invalid");

    @Test
    public void checkAddNewAccount() {
        loginStep.auth("will", "will")
                .isPageOpened();
        accountStep.createAccount(account3)
                .isPageOpened();
        String text = driver.findElement(By.className("module-title-text")).getText();
        assertTrue("Company_name5".equalsIgnoreCase(text));
    }
}
