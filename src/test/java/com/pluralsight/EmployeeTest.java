package com.pluralsight;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EmployeeTest {

    @Test
    public void punchOutShouldAddCorrectHoursWorked() {
        // arrange
        Employee emp = new Employee(1, "Alice", "Engineering", 20.00);
        int punchInTime = 9;
        int punchOutTime = 17;
        double expectedHours = 8.0;
        // act
        emp.punchIn(punchInTime);
        emp.punchOut(punchOutTime);
        // assert
        assertEquals(expectedHours, emp.getHoursWorked());
    }

    @Test
    public void punchOutShouldAccumulateHoursOverMultipleShifts() {
        // arrange
        Employee emp = new Employee(2, "Bob", "HR", 18.00);
        // act
        emp.punchIn(8);
        emp.punchOut(12);  // 4 hours
        emp.punchIn(13);
        emp.punchOut(17);  // 4 more hours
        // assert
        assertEquals(8.0, emp.getHoursWorked());
    }

    @Test
    public void getTotalPayShouldBeCorrectWithNoOvertime() {
        // arrange
        Employee emp = new Employee(3, "Carol", "Accounting", 25.00);
        double expectedPay = 8 * 25.00;
        // act
        emp.punchIn(9);
        emp.punchOut(17);
        // assert
        assertEquals(expectedPay, emp.getTotalPay());
    }

    @Test
    public void getOvertimeHoursShouldBeZeroForShortShift() {
        // arrange
        Employee emp = new Employee(4, "Dave", "Sales", 20.00);
        // act
        emp.punchIn(8);
        emp.punchOut(16); // 8 hours, no overtime
        // assert
        assertEquals(0.0, emp.getOvertimeHours());
    }

    @Test
    public void getRegularHoursShouldCapAt40() {
        // arrange
        Employee emp = new Employee(5, "Eve", "Engineering", 20.00);
        // act
        emp.punchIn(0);
        emp.punchOut(45); // 45 hours total
        // assert
        assertEquals(40.0, emp.getRegularHours());
    }

    @Test
    public void getOvertimeHoursShouldCalculateCorrectly() {
        // arrange
        Employee emp = new Employee(6, "Frank", "Engineering", 20.00);
        // act
        emp.punchIn(0);
        emp.punchOut(45); // 5 hours of overtime
        // assert
        assertEquals(5.0, emp.getOvertimeHours());
    }
}