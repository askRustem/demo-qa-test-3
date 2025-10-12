package pages.components;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;

public class ResultTableComponents {
    private SelenideElement
        resultTable = $(".modal-content"),
        closeButton = $("#closeLargeModal");

    public ResultTableComponents checkResultInTable(String key, String value){
        resultTable.$(byText(key)).parent().shouldHave(text(value));

        return this;
    }

    public ResultTableComponents checkTableIsOpen(){
        resultTable.shouldHave(text("Thanks for submitting the form"));

        return this;
    }

    public ResultTableComponents tableIsNotOpen(){
        resultTable.shouldNotBe(visible);

        return this;
    }



}
