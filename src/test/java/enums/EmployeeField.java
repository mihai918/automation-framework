package enums;

import lombok.Getter;

@Getter
public enum EmployeeField {
    EMPLOYEE_NAME("Employee Name"),
    EMPLOYEE_ID("Employee Id"),
    SUPERVISOR_NAME("Supervisor Name"),
    EMPLOYMENT_STATUS("Employment Status"),
    JOB_TITLE("Job Title"),
    SUB_UNIT("Sub Unit"),
    INCLUDE("Include");

    private final String displayName;

    EmployeeField(String displayName) {
        this.displayName = displayName;
    }

    public static EmployeeField fromDisplayName(String displayName) {
        for (EmployeeField field : values()) {
            if (field.displayName.equalsIgnoreCase(displayName)) {
                return field;
            }
        }
        throw new IllegalArgumentException("Unknown field: " + displayName);
    }
}
