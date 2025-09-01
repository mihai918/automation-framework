package steps;

import config.LoggerManager;
import io.cucumber.java.en.Then;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.When;
import org.apache.logging.log4j.Logger;
import pages.AddEmployeePage;
import pages.PimPage;

import java.util.List;
import java.util.Map;

public class AddEmployeeSteps {

    private final AddEmployeePage addEmployeePage = new AddEmployeePage();
    private final PimPage pimPage = new PimPage();
    private static final Logger log = LoggerManager.getLogger(AddEmployeeSteps.class);

    @When("user selects Add Employee section")
    public void selectAddEmployeeSection() {
        log.info("Selecting Add Employee section");
        pimPage.selectAddEmployeeSection();
    }

    @When("user populates fields with following data:")
    public void populateAddEmployeeField(DataTable dataTable) {
        List<Map<String, String>> data = dataTable.asMaps(String.class, String.class);

        String firstName = data.getFirst().get("First Name");
        String lastName = data.getFirst().get("Last Name");
        String employeeIdValue = data.getFirst().get("Employee Id");

        addEmployeePage.populateFirstName(firstName);
        addEmployeePage.populateLastName(lastName);

        if ("random".equalsIgnoreCase(employeeIdValue)) {
            int employeeId = addEmployeePage.populateRandomEmployeeId();
            log.info("Populating login field with First Name: '{}', Last Name: '{}' and random Employee ID: '{}'.",
                    firstName, lastName, employeeId);
        }
        else {
            addEmployeePage.populateEmployeeId(employeeIdValue);
            log.info("Populating Add Employee form with First Name: '{}', Last Name: '{}' and Employee ID: '{}'.",
                    firstName, lastName, employeeIdValue);
        }
    }

    @Then("a success notification is shown")
    public void assertEmployeeIsAdded() {
        log.info("Verifying if success notification is shown");
        addEmployeePage.assertEmployeeIsAdded();
    }
}
