package stu;

import java.time.LocalDate;

public class Student {
    //Khai báo thuộc tính của lớp
    private String stuId;
    private String fullName;
    private Boolean gender;
    private LocalDate birthday;
    private String address;
    private String className;

    //Các hàm tạo  (constructor)
    public Student() {
    }

    public Student(String stuId, String fullName, Boolean gender, LocalDate birthday, String address, String className) {
        this.stuId = stuId;
        this.fullName = fullName;
        this.gender = gender;
        this.birthday = birthday;
        this.address = address;
        this.className = className;
    }

    //Các hàm getter/setter

    public String getStuId() {
        return stuId;
    }

    public void setStuId(String stuId) {
        this.stuId = stuId;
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

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }
}


/*
Quy tắc đặt tên:
    1. Tên Project
        - Đặt tên với chữ cái hoa ở đầu các từ (phổ biến)

    2. Tên class + Interface:
        - Theo quy tắc pascal case: Viết hoa tất cả các chữ cái đầu của các từ

        Ví dụ:
                VietNamStudent
                ThaiLandStudent
                EmployeeService
    3. Tên package:
        - Viết thường hết các từ (nếu có dấu chấm sẽ tạo ra các package con)

        Ví dụ:
            package demo.bai1.cau1;  -> Tạo ra thư mục: cau1 nằm trong thư mục
                                        bai1, bai1 nằm trong thư mục demo
                                        demo nằm trong thư mục src
    4. Tên thuộc tính và tên phương thức:
        - Từ đầu tiên viết thường, các từ sau viết hoa chữ cái đầu
        - Thuộc tính: Tính từ + danh từ
        - Phương thức: Trạng từ + động từ
 */