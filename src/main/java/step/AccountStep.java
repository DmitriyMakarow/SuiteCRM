package step;

import dto.Account;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.WebDriver;
import pages.AccountPage;
import pages.AddAccountPage;

@Log4j2
public class AccountStep {

    WebDriver driver;
    AddAccountPage addAccountPage;

    public AccountStep(WebDriver driver) {
        this.driver = driver;
        addAccountPage = new AddAccountPage(driver);
    }

    public AccountPage createAccount(Account account) {
        log.info("Adding new account with positive data");
        addAccountPage.open()
            .isPageOpened()
            .addNewAccount(account)
            .clickSave();
        return new AccountPage(driver);
    }
}
