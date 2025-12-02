package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

public class ButtonsPage {

    public SelenideElement buttonsMenu = $x("//span[text()='Buttons']");
    public SelenideElement clickMeButton = $x("//button[text()='Click Me']");
    public SelenideElement clickMessage = $("#dynamicClickMessage");

    public void clickButtonsMenu() {
        buttonsMenu.shouldBe(visible).click();
    }

    public void clickClickMeButton() {
        executeJavaScript("arguments[0].scrollIntoView(true);", clickMeButton);
        clickMeButton.shouldBe(visible).click();
    }

    public String getClickMessage() {
        return clickMessage.shouldBe(visible).getText();
    }
}
