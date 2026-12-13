package org.example.tests.ui;

import org.example.config.Config;
import org.example.pages.FinancePage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

@Tag("ui")
public class FinanceExchangeTest extends BaseTest {

    private FinancePage openFinancePage() {
        driver.get(Config.BASE_URL + "/finance");
        return new FinancePage(driver);
    }

    @Test
    @DisplayName("Страница финансов: заголовок 'Курсы обмена валюты' отображается")
    public void testCurrencyRatesTitleIsDisplayed() {
        FinancePage financePage = openFinancePage();

        assertThat(financePage.isCurrencyRatesTitleDisplayed())
                .as("Заголовок 'Курсы обмена валюты' должен быть виден")
                .isTrue();
    }

    @Test
    @DisplayName("Страница финансов: заголовки колонок 'Валюта', 'Покупка', 'Продажа' отображаются")
    public void testCurrencyTableHeadersAreDisplayed() {
        FinancePage financePage = openFinancePage();

        assertThat(financePage.isCurrencyColumnTitleDisplayed())
                .as("Колонка 'Валюта' должна быть видна")
                .isTrue();
        assertThat(financePage.isBuyColumnTitleDisplayed())
                .as("Колонка 'Покупка' должна быть видна")
                .isTrue();
        assertThat(financePage.isSellColumnTitleDisplayed())
                .as("Колонка 'Продажа' должна быть видна")
                .isTrue();
    }

    @Test
    @DisplayName("Страница финансов: иконка информации рядом с 'Валюта' отображается")
    public void testInfoIconIsDisplayed() {
        FinancePage financePage = openFinancePage();

        assertThat(financePage.isInfoIconDisplayed())
                .as("Иконка информации должна быть видна")
                .isTrue();
    }

    @Test
    @DisplayName("Страница финансов: таблица курсов содержит хотя бы одну строку с валютой")
    public void testCurrencyTableHasRows() {
        FinancePage financePage = openFinancePage();

        assertThat(financePage.getCurrencyRowsCount())
                .as("В таблице курсов должна быть хотя бы одна строка")
                .isGreaterThan(0);
    }

    @Test
    @DisplayName("Страница финансов: кнопка 'Перейти' на страницу обмена доступна")
    public void testGoToFinanceExchangeButtonIsDisplayed() {
        FinancePage financePage = openFinancePage();

        assertThat(financePage.isGoToFinanceExchangeButtonDisplayed())
                .as("Кнопка 'Перейти' должна быть видна")
                .isTrue();
    }

    @Test
    @DisplayName("Страница финансов: ссылка на карту отображается")
    public void testMapLinkIsDisplayed() {
        FinancePage financePage = openFinancePage();

        assertThat(financePage.isMapLinkDisplayed())
                .as("Ссылка на карту должна быть видна")
                .isTrue();
    }
}