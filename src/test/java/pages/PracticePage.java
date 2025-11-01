package pages;

import com.codeborne.selenide.SelenideElement;
import pages.components.CalendarComponent;

import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;

public class PracticePage {


    private final SelenideElement
            firstNameInput = $("#firstName"),
            lastNameInput = $("#lastName"),
            userEmailInput = $("#userEmail"),
            genderWrapperInput = $("#genterWrapper"),
            userNumberInput = $("#userNumber"),
            calendarInpud = $("#dateOfBirthInput"),
            subjectInput = $("#subjectsInput"),
            hobbiesWrapeprInput = $("#hobbiesWrapper"),
            uploadPictureInput =  $("#uploadPicture"),
            currentAddressInput = $("#currentAddress"),
            stateInput = $("#state"),
            cityInput = $("#city"),
            submitButton = $("#submit");


    CalendarComponent calendarComponent = new CalendarComponent();

    public PracticePage openPage() {
        open("/automation-practice-form");
        executeJavaScript("document.body.style.zoom='50%'");

        return this;
    }

    public PracticePage setFirstName(String value) {
        firstNameInput.setValue(value);
        return this;
    }

    public PracticePage setLastName(String value) {
        lastNameInput.setValue(value);
        return this;
    }

    public PracticePage setEmail(String value) {
        userEmailInput.setValue(value);
        return this;

    }

    public PracticePage setGender(String value) {
        genderWrapperInput.$(byText(value)).click();
        return this;

    }

    public PracticePage setUserNumber(String value) {
        userNumberInput.setValue(value);
        return this;
    }

    public PracticePage setDateOfBirthDay(String day, String month, String year) {

        calendarInpud.click();
        calendarComponent.setDate(day, month, year);

        return this;
    }

    public PracticePage setSubject(String value) {
        subjectInput.setValue(value).pressEnter();

        return this;
    }

    public PracticePage setHobbies(String value) {
        hobbiesWrapeprInput.$(byText(value)).click();

        return this;
    }

    public PracticePage uploadPicture(String path){
        uploadPictureInput.uploadFromClasspath(path);

        return this;
    }
    public PracticePage setCurrentAddress(String value){
        currentAddressInput.setValue(value);

        return this;
    }
    public PracticePage setState(String value){
        stateInput.click();
        $(byText(value)).click();

        return this;

    }

    public PracticePage setCity(String value){
        cityInput.click();
        $(byText(value)).click();

        return this;

    }
    public PracticePage clickSubmit(){
        submitButton.click();

        return this;
    }


}
