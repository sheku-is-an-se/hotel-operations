package com.pluralsight;

public class Employee {
    private int employeeId;
    private String name;
    private String department;
    private double payRate;
    private double hoursWorked;
    private int startTime;

    public Employee(int employeeId, String name, String department, double payRate) {
        this.employeeId = employeeId;
        this.name = name;
        this.department = department;
        this.payRate = payRate;
        this.hoursWorked = 0;
    }

    public double getHoursWorked() { return this.hoursWorked; }

    public double getRegularHours()  { return Math.min(hoursWorked, 40); }
    public double getOvertimeHours() { return Math.max(hoursWorked - 40, 0); }
    public double getTotalPay()      { return getRegularHours() * payRate + getOvertimeHours() * payRate * 1.5; }

    public void punchIn(int time)  { this.startTime = time; }
    public void punchOut(int time) { this.hoursWorked += (time - this.startTime); }
}