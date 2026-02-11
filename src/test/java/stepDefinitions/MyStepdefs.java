package stepDefinitions;

import common.Filler;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.*;

import org.openqa.selenium.chrome.*;

import org.junit.Test;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.Assert.assertEquals;

public class MyStepdefs {
    WebDriver driver;

    private Filler filler;




    @Given("I am on the registration form section of the website")
    public void iAmOnTheRegistrationFormSectionOfTheWebsite() {
            driver = new ChromeDriver();

        driver.get("file:///C:/Users/simon/Downloads/Register/Register.html");

    }

    @When("I fill in dateofbirth {string}")
    public void iFillInDateofbirth(String dateofbirth) {
        driver.findElement(By.id("dp")).sendKeys(dateofbirth);
    }

    @And("I fill in firstname {string}")
    public void iFillInFirstname(String firstname) {
            driver.findElement(By.id("member_firstname")).sendKeys(firstname);
    }

    @And("I fill in lastname {string}")
        public void iFillInLastname(String lastname) {
            driver.findElement(By.id("member_lastname")).sendKeys(lastname);
    }

    @And("I fill in email {string}")
    public void iFillInEmail(String email) {
        driver.findElement(By.id("member_emailaddress")).sendKeys(email);
    }

    @And("I fill in retype email {string}")
    public void iFillInRetypeEmail(String retypeemail) {
        driver.findElement(By.id("member_confirmemailaddress")).sendKeys(retypeemail);
    }


    @And("I fill in password {string}")
    public void iFillInPassword(String password) {
        driver.findElement(By.id("signupunlicenced_password")).sendKeys(password);
    }

    @And("I fill in retype password {string}")
    public void iFillInRetypePassword(String retrypassword) {
        driver.findElement(By.id("signupunlicenced_confirmpassword")).sendKeys(retrypassword);
    }

    @And("I click the register button")
    public void iClickTheRegisterButton() {
        driver.findElement(By.name("join")).click();
    }







    @And("I confirm the terms and conditions")
    public void iConfirmTheTermsAndConditions() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement slow = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"signup_form\"]/div[11]/div/div[2]/div[1]/label/span[3]"))
        );

        slow.click();
    }

    @And("I confirm that im over 18")
    public void iConfirmThatImOver() {
        driver.findElement(By.xpath("//*[@id=\"signup_form\"]/div[11]/div/div[2]/div[2]/label/span[3]")).click();
    }





    @And("i confirm the ethicandconduct")
    public void iConfirmTheEthicandconduct() {
        driver.findElement(By.xpath("//*[@id=\"signup_form\"]/div[11]/div/div[7]/label/span[3]")).click();

    }

    @Then("I should become registered")
    public void iShouldBecomeRegistered() {



        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement message = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.xpath("/html/body/div/div[2]/div/div/div[2]/a"))
        );
        assertEquals("GO TO MY LOCKER", message.getText());


    }


    @Then("I should get an error about last name")
    public void iShouldGetAnErrorAboutLastName() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement message = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"signup_form\"]/div[5]/div[2]/div/span/span"))
        );
        assertEquals("Last Name is required", message.getText());

    }

    @Then("I should get an error about not matching passwords")
    public void iShouldGetAnErrorAboutNotMatchingPasswords() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement message = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"signup_form\"]/div[8]/div/div[2]/div[2]/div/span/span"))
        );
        assertEquals("Password did not match", message.getText());

    }

    @Then("I should get an error about not ticking terms and conditions")
    public void iShouldGetAnErrorAboutNotTickingTermsAndConditions() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement message = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"signup_form\"]/div[11]/div/div[2]/div[1]/span/span"))
        );
        assertEquals("You must confirm that you have read and accepted our Terms and Conditions", message.getText());

    }
}
//*[@id="signup_form"]/div[8]/div/div[2]/div[2]/div/span/span