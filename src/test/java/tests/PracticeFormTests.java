package tests;

import com.codeborne.selenide.Configuration;
import data.TestData;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import pages.PracticePage;
import pages.components.ResultTableComponents;

public class PracticeFormTests extends BaseTests {

    PracticePage practicePage = new PracticePage();
    ResultTableComponents resultTableComponents = new ResultTableComponents();
    TestData testData = new TestData();

    @BeforeAll
    static void congiguration() {
        Configuration.browserSize = "1920x1080";
        Configuration.baseUrl = "https://demoqa.com";
        Configuration.pageLoadStrategy = "eager";
    }

    @Test
    void positiveTest() {

        practicePage.openPage()
                .setFirstName(testData.firstName)
                .setLastName(testData.lastName)
                .setEmail(testData.email)
                .setGender(testData.gender)
                .setUserNumber(testData.phoneNumber)
                .setDateOfBirthDay(testData.day, testData.month, testData.year)
                .setSubject(testData.subject)
                .setHobbies(testData.hobby)
                .uploadPicture(testData.avatar)
                .setCurrentAddress(testData.streetAddress)
                .setState(testData.state)
                .setCity(testData.city)
                .clickSubmit();

        resultTableComponents.checkTableIsOpen()
                .checkResultInTable("Student Name", testData.firstName + " " + testData.lastName)
                .checkResultInTable("Student Email", testData.email)
                .checkResultInTable("Gender", testData.gender)
                .checkResultInTable("Mobile", testData.phoneNumber)
                .checkResultInTable("Date of Birth", testData.day + " " + testData.month + "," + testData.year)
                .checkResultInTable("Subjects", testData.subject)
                .checkResultInTable("Hobbies", testData.hobby)
                .checkResultInTable("Picture", testData.avatar)
                .checkResultInTable("Address", testData.streetAddress)
                .checkResultInTable("State and City", testData.state + " " + testData.city);


    }

    @Test
    void setRequiredFields(){
        practicePage.openPage()
                .setFirstName(testData.firstName)
                .setLastName(testData.lastName)
                .setEmail(testData.email)
                .setGender(testData.gender)
                .setUserNumber(testData.phoneNumber)
                .setDateOfBirthDay(testData.day, testData.month, testData.year)
                .clickSubmit();
        resultTableComponents.checkTableIsOpen()
                .checkResultInTable("Student Name", testData.firstName + " " + testData.lastName)
                .checkResultInTable("Student Email", testData.email)
                .checkResultInTable("Gender", testData.gender)
                .checkResultInTable("Mobile", testData.phoneNumber)
                .checkResultInTable("Date of Birth", testData.day + " " + testData.month + "," + testData.year);
    }

    @Test
    void requiredFieldsIsNull(){
        practicePage.openPage()
                .clickSubmit();

        resultTableComponents.tableIsNotOpen();
    }

}
