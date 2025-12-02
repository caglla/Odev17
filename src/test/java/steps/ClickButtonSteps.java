package steps;

import io.cucumber.java.en.*;
import pages.ButtonsPage;

import static com.codeborne.selenide.Selenide.open;
import static org.junit.Assert.assertEquals;

public class ClickButtonSteps {

    ButtonsPage page = new ButtonsPage();

    @Given("kullanıcı Elements sayfasındadır")
    public void kullanıcı_elements_sayfasındadır() {
        open("https://demoqa.com/elements");
    }

    @When("Buttons menüsüne gider")
    public void buttons_menüsüne_gider() {
        page.clickButtonsMenu();
    }

    @When("Click Me butonuna tıklar")
    public void click_me_butonuna_tıklar() {
        page.clickClickMeButton();
    }

    @Then("doğru bilgilendirme mesajını görmelidir")
    public void doğru_bilgilendirme_mesajını_görmelidir() {
        assertEquals("You have done a dynamic click", page.getClickMessage());
    }
}
