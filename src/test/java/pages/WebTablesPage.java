package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

public class WebTablesPage {

    public SelenideElement addButton = $("#addNewRecordButton");
    public SelenideElement registrationForm = $("#registration-form-modal");

    public SelenideElement firstNameInput = $("#firstName");
    public SelenideElement lastNameInput = $("#lastName");
    public SelenideElement emailInput = $("#userEmail");
    public SelenideElement ageInput = $("#age");
    public SelenideElement salaryInput = $("#salary");
    public SelenideElement departmentInput = $("#department");
    public SelenideElement submitButton = $("#submit");

    public void addRecord(String name, String last, String mail, String age, String salary, String dep) {
        addButton.shouldBe(visible).click();

        // FORMUN TAM AÇILDIĞINI BEKLE
        registrationForm.shouldBe(visible);

        firstNameInput.setValue(name);
        lastNameInput.setValue(last);
        emailInput.setValue(mail);
        ageInput.setValue(age);
        salaryInput.setValue(salary);
        departmentInput.setValue(dep);

        submitButton.click();
    }

    public String getLastAddedFirstName() {
        return $x("//div[@class='rt-tbody']/div[last()]//div[@class='rt-td'][1]")
                .shouldBe(visible)
                .getText();
    }

    public void editLastRecord(String newName) {
        SelenideElement editBtn = $x("//div[@class='rt-tbody']/div[last()]//span[@title='Edit']");
        editBtn.shouldBe(visible).click();

        registrationForm.shouldBe(visible);

        firstNameInput.clear();
        firstNameInput.setValue(newName);
        submitButton.click();
    }
}
