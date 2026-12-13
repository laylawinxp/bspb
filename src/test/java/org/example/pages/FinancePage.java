package org.example.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class FinancePage extends BasePage {

    @FindBy(xpath = "//h3[text()='Курсы обмена валюты']")
    private WebElement currencyRatesTitle;

    @FindBy(xpath = "//th[text()='Валюта']//following-sibling::*[1]")
    private WebElement infoIcon;

    @FindBy(xpath = "//th[text()='Валюта']")
    private WebElement currencyColumnTitle;

    @FindBy(xpath = "//th[text()='Покупка']")
    private WebElement buyColumnTitle;

    @FindBy(xpath = "//th[text()='Продажа']")
    private WebElement sellColumnTitle;

    @FindBy(xpath = "//a[text()='Перейти' and @href='/finance/exchange']")
    private WebElement goToFinanceExchangeButton;

    @FindBy(xpath = "//a[@href='/map']")
    private WebElement map;

    @FindBy(xpath = "//table//tbody/tr")
    private List<WebElement> currencyRows;

    public FinancePage(WebDriver driver) {
        super(driver);
    }

    public boolean isCurrencyRatesTitleDisplayed() {
        return wait.until(ExpectedConditions.visibilityOf(currencyRatesTitle)).isDisplayed();
    }

    public boolean isCurrencyColumnTitleDisplayed() {
        return wait.until(ExpectedConditions.visibilityOf(currencyColumnTitle)).isDisplayed();
    }

    public boolean isBuyColumnTitleDisplayed() {
        return wait.until(ExpectedConditions.visibilityOf(buyColumnTitle)).isDisplayed();
    }

    public boolean isSellColumnTitleDisplayed() {
        return wait.until(ExpectedConditions.visibilityOf(sellColumnTitle)).isDisplayed();
    }

    public boolean isInfoIconDisplayed() {
        return wait.until(ExpectedConditions.visibilityOf(infoIcon)).isDisplayed();
    }

    public int getCurrencyRowsCount() {
        return wait.until(ExpectedConditions.visibilityOfAllElements(currencyRows)).size();
    }


    public void clickGoToFinanceExchangeButton() {
        wait.until(ExpectedConditions.elementToBeClickable(goToFinanceExchangeButton)).click();
    }

    public boolean isMapLinkDisplayed() {
        return wait.until(ExpectedConditions.visibilityOf(map)).isDisplayed();
    }

    public boolean isGoToFinanceExchangeButtonDisplayed() {
        return wait.until(ExpectedConditions.visibilityOf(goToFinanceExchangeButton)).isDisplayed();
    }
}