package app.emp;

import java.time.LocalDate;

public class Employee {
    private String empId;
    private String fullName;
    private Boolean gender;
    private LocalDate birthday;
    private String address;
    private String company;
    private String department;
    private String position;
    private Double basicSalary;
    private Float salaryRate;
    private Double bonus;

    public Employee() {
    }

    public Employee(String empId, String fullName, Boolean gender, LocalDate birthday, String address, String company, String department, String position, Double basicSalary, Float salaryRate, Double bonus) {
        this.empId = empId;
        this.fullName = fullName;
        this.gender = gender;
        this.birthday = birthday;
        this.address = address;
        this.company = company;
        this.department = department;
        this.position = position;
        this.basicSalary = basicSalary;
        this.salaryRate = salaryRate;
        this.bonus = bonus;
    }

    public String getEmpId() {
        return empId;
    }

    public void setEmpId(String empId) {
        this.empId = empId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public Boolean getGender() {
        return gender;
    }

    public void setGender(Boolean gender) {
        this.gender = gender;
    }

    public LocalDate getBirthday() {
        return birthday;
    }

    public void setBirthday(LocalDate birthday) {
        this.birthday = birthday;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public Double getBasicSalary() {
        return basicSalary;
    }

    public void setBasicSalary(Double basicSalary) {
        this.basicSalary = basicSalary;
    }

    public Float getSalaryRate() {
        return salaryRate;
    }

    public void setSalaryRate(Float salaryRate) {
        this.salaryRate = salaryRate;
    }

    public Double getBonus() {
        return bonus;
    }

    public void setBonus(Double bonus) {
        this.bonus = bonus;
    }

    //Cài đặt hàm tính lương theo công thức: lương = lương cơ bản * hệ số lương + thưởng
    public double calSalary(){
        return basicSalary*salaryRate+bonus;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "empId='" + empId + '\'' +
                ", fullName='" + fullName + '\'' +
                ", gender=" + gender +
                ", birthday=" + birthday +
                ", address='" + address + '\'' +
                ", company='" + company + '\'' +
                ", department='" + department + '\'' +
                ", position='" + position + '\'' +
                ", basicSalary=" + basicSalary +
                ", salaryRate=" + salaryRate +
                ", bonus=" + bonus +
                '}';
    }
}


/*
    Cú pháp cài đặt hàm
    <access_modifier>  <return_type> <method_name> (parameter_list){
        //body
    }
 */
