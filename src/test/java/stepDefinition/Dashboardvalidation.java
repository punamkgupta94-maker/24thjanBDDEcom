package stepDefinition;

import com.velocityEcom.driverFactory.DriverFactory;
import com.velocityEcom.pages.EcomDashBoardPage;
import com.velocityEcom.pages.EcomInventoryUpdatePage;
import com.velocityEcom.pages.EcomLoginPage;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.*;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.asserts.SoftAssert;

public class Dashboardvalidation {
    EcomLoginPage ecomLoginPage = new EcomLoginPage(DriverFactory.getDriver());
    EcomDashBoardPage ecomDashBoardPage = new EcomDashBoardPage(DriverFactory.getDriver());
    SoftAssert softAssert= new SoftAssert();
    EcomInventoryUpdatePage ecomInventoryUpdatePage = new EcomInventoryUpdatePage(DriverFactory.getDriver());

    @Given("user clicks on admin button of VelocityEcom application")
    public void user_clicks_on_admin_button_of_velocity_ecom_application() {
        ecomLoginPage.clickOnAdminButton();
    }

    @When("user enters userName as {string} on VelocityEcom application")
    public void user_enters_user_name_as_on_velocity_ecom_application(String username) {
        ecomLoginPage.enterUserName(username);
    }

    @When("user enters password as {string} on VelocityEcom application")
    public void user_enters_password_as_on_velocity_ecom_application(String password) throws InterruptedException {
        ecomLoginPage.enterPassword(password);
    }

    @When("user clicks on access dashboard button on VelocityEcom application")
    public void user_clicks_on_access_dashboard_button_on_velocity_ecom_application() throws InterruptedException {
        ecomLoginPage.clickOnAccessDashBoardButton();
//          Assert.fail();
    }

    @Then("user navigates to dashboard and validate details")
    public void user_navigates_to_dashboard_and_validate_details() throws InterruptedException {
        Thread.sleep(5000);
        //getTotal orders
        String actualTotalOrders = ecomDashBoardPage.getTotalOrders();
        //getTotal products
        String actualTotalProducts = ecomDashBoardPage.getTotalProducts();
        Reporter.log("total orders are " + actualTotalOrders, true);
        Reporter.log("total products are " + actualTotalProducts, true);
//        softAssert.assertNull(actualTotalOrders,"actual total orders are null, TC failed");
//        softAssert.assertNull(actualTotalProducts,"actual total products are null, TC failed");
//        softAssert.assertAll();



    }

    @And("user clicks on Inventory Update")
    public void userClicksOnInventoryUpdate() throws InterruptedException {
        ecomInventoryUpdatePage.clickOnInventoryUpdateButton();
        Thread.sleep(4000);
    }

    @Then("user validates total entries, open_partial, fullyreceived orders")
    public void userValidatesTotalEntriesOpen_partialFullyreceivedOrders() {
        Reporter.log("Total entries are " + ecomInventoryUpdatePage.getTotalEntries(), true);
        Reporter.log("Total open_partialOrders are " + ecomInventoryUpdatePage.getOpen_PartialOrders(), true);
        Reporter.log("Fully received orders are " + ecomInventoryUpdatePage.getfullyReceivedOrders(), true);
        Reporter.log("Pending receiving orders are " + ecomInventoryUpdatePage.getPendingReceivingOrders(), true);
        String expectedTotalEntries = "53";
        String actualTotalEntries = ecomInventoryUpdatePage.getTotalEntries();
        softAssert.assertEquals(actualTotalEntries, expectedTotalEntries, "Actual and expected entries are not matching, TC failed");
        String expectedOpenPartialOrders = "12";
        String actualOpenPartialOrders = ecomInventoryUpdatePage.getOpen_PartialOrders();
        softAssert.assertEquals(actualOpenPartialOrders, expectedOpenPartialOrders, "Actual and expected open_partial orders are not matching, TC failed");
        String expectedFullyReceivedOrders = "39";
        String actualFullyReceivedOrders = ecomInventoryUpdatePage.getfullyReceivedOrders();
        softAssert.assertEquals(actualFullyReceivedOrders, expectedFullyReceivedOrders, "Actual and expected fully received orders are not matching, TC failed");
        softAssert.assertAll();
    }
}
