package tests;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import pages.PracticePage;
import pages.components.ResultTableComponents;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;

public class PracticeForm extends BaseTests {

    PracticePage practicePage = new PracticePage();
    ResultTableComponents resultTableComponents = new ResultTableComponents();


    @BeforeAll
    static void congiguration() {
        Configuration.browserSize = "1920x1080";
        Configuration.baseUrl = "https://demoqa.com";
        Configuration.pageLoadStrategy = "eager";
    }

    @Test
    void positiveTest() {

        practicePage.openPage()
                .setFirstName("Rustem")
                .setLastName("Askerov")
                .setEmail("example@example.com")
                .setGender("Male")
                .setUserNumber("3312390123")
                .setDateOfBirthDay("25", "November", "1997")
                .setSubject("a")
                .setHobbies("Sports")
                .uploadPicture("test.png")
                .setCurrentAddress("MyCurrentAddress")
                .setState("NCR")
                .setCity("Delhi")
                .clickSubmit();

        resultTableComponents.checkTableIsOpen()
                .checkResultInTable("Student Name", "Rustem Askerov")
                .checkResultInTable("Student Email", "example@example.com")
                .checkResultInTable("Gender", "Male")
                .checkResultInTable("Mobile", "3312390123")
                .checkResultInTable("Date of Birth", "25 November,1997")
                .checkResultInTable("Subjects", "Maths")
                .checkResultInTable("Hobbies", "Sports")
                .checkResultInTable("Picture", "test.png")
                .checkResultInTable("Address", "MyCurrentAddress")
                .checkResultInTable("State and City", "NCR Delhi");


    }

    @Test
    void setRequiredFields(){
        practicePage.openPage()
                .setFirstName("Rustem")
                .setLastName("Askerov")
                .setEmail("example@example.com")
                .setGender("Male")
                .setUserNumber("1234567890")
                .setDateOfBirthDay("25", "November", "1997")
                .clickSubmit();
        resultTableComponents.checkTableIsOpen()
                .checkResultInTable("Student Name", "Rustem Askerov")
                .checkResultInTable("Student Email", "example@example.com")
                .checkResultInTable("Gender", "Male")
                .checkResultInTable("Mobile", "1234567890")
                .checkResultInTable("Date of Birth", "25 November,1997");
    }

    @Test
    void requiredFieldsIsNull(){
        practicePage.openPage()
                .clickSubmit();

        resultTableComponents.tableIsNotOpen();
    }

}
