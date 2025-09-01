package steps;

import enums.EmployeeField;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.logging.log4j.Logger;
import config.LoggerManager;
import pages.EmployeeListPage;

import java.util.Map;

public class SearchEmployeeSteps {

    private final EmployeeListPage employeeListPage = new EmployeeListPage();
    private static final Logger log = LoggerManager.getLogger(SearchEmployeeSteps.class);

    @When("user selects {} from {} dropdown")
    @When("user enters {} in {} field")
    public void populateSearchField(String value, String fieldName) {
        log.info("Populating field '{}' with value '{}'", fieldName, value);
        EmployeeField field = EmployeeField.fromDisplayName(fieldName);
        employeeListPage.populateField(field, value);
    }

    @Then("search results should only display employees where {} is {}")
    public void verifySearchResults(String fieldName, String value) {
        log.info("Verifying search results: field '{}' should equal '{}'", fieldName, value);
        EmployeeField field = EmployeeField.fromDisplayName(fieldName);
        employeeListPage.verifyResponse(field, value);
    }

    @Then("all filters should be cleared")
    public void assertFiltersAreCleared() {
        log.info("Verifying that all filters are cleared");
        employeeListPage.verifyIfFiltersAreCleared();
    }

    @When("user completes Employee Information form with following data:")
    public void applyAllFilters(DataTable dataTable) {
        Map<String, String> formData = dataTable.asMap(String.class, String.class);

        log.info("Completing Employee Information form with data: {}", formData);
        formData.forEach((fieldName, value) -> {
            EmployeeField field = EmployeeField.fromDisplayName(fieldName);
            log.debug("Populating field '{}' with value '{}'", fieldName, value);
            employeeListPage.populateField(field, value);
        });
    }
}
