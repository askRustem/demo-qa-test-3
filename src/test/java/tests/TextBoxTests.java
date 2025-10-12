package tests;

import org.junit.jupiter.api.Test;
import pages.TextBoxPage;

public class TextBoxTests extends BaseTests {
    TextBoxPage textBoxPage = new TextBoxPage();
    @Test
    void fillFormTest() {
        textBoxPage.openPage()
                .setUserName("Rustem")
                .setUserEmail("example@example.com")
                .setUserCurrentAddress("Kazan")
                .setUserPermanentAddress("Address")
                .submitForm()
                .checkResult("name", "Rustem")
                .checkResult("email", "example@example.com")
                .checkResult("currentAddress", "Kazan")
                .checkResult("permanentAddress", "Address");
    }
}