package steps;

import io.cucumber.java.en.*;
import pages.WebTablesPage;

import static com.codeborne.selenide.Selenide.open;
import static org.junit.Assert.assertEquals;

public class AddRecordSteps {

    WebTablesPage page = new WebTablesPage();

    @Given("kullanıcı WebTables sayfasındadır")
    public void kullanıcı_web_tables_sayfasındadır() {
        open("https://demoqa.com/webtables");
    }

    @When("yeni bir kayıt ekler")
    public void yeni_bir_kayıt_ekler() {
        page.addRecord("Test", "User", "test@test.com", "30", "5000", "IT");

        String firstName = page.getLastAddedFirstName();
        assertEquals("Test", firstName);
    }

    @When("eklenen kaydı düzenler")
    public void eklenen_kaydı_düzenler() {
        page.editLastRecord("Updated");
    }

    @Then("kaydın değiştiğini doğrular")
    public void kaydın_değiştiğini_doğrular() {
        String updatedName = page.getLastAddedFirstName();
        assertEquals("Updated", updatedName);
    }
}
