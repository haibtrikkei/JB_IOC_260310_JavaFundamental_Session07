package run.app.demo;

import stu.Student;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class InitialStudent {
    public static void main(String[] args) {
        Student s1,s2, s3;

        s1 = new Student();
        s2 = new Student("s01","Nguyễn Tuấn Anh",true, LocalDate.of(2000, 6,25),"Ba Vì - Hà Nội","CNTT01");
        s3 = new Student("s03","Ngô Tiến Nam",true,LocalDate.of(2001,3,12),"Tam Điệp - Ninh Bình","CNTT3");

        s1.setStuId("s02");
        s1.setFullName("Trần Thị Lan");
        s1.setGender(false);
        s1.setBirthday(LocalDate.of(2000,11,29));
        s1.setAddress("Tiên Lãng - Hải Phòng");
        s1.setClassName("CNTT02");

        System.out.println("Thông tin sinh viên thứ nhất: ");
        System.out.println("Mã sinh viên: "+s2.getStuId());
        System.out.println("Họ tên: "+s2.getFullName());
        System.out.println("Giới tính: "+(s2.getGender()?"Nam":"Nữ"));
        System.out.println("Ngày sinh: "+s2.getBirthday().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        System.out.println("Quê quán: "+s2.getAddress());
        System.out.println("Lớp học: "+s2.getClassName());
        System.out.println("----------------------------");
        System.out.println("Thông tin sinh viên thứ hai: ");
        System.out.println("Mã sinh viên: "+s1.getStuId());
        System.out.println("Họ tên: "+s1.getFullName());
        System.out.println("Giới tính: "+(s1.getGender()?"Nam":"Nữ"));
        System.out.println("Ngày sinh: "+s1.getBirthday().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        System.out.println("Quê quán: "+s1.getAddress());
        System.out.println("Lớp học: "+s1.getClassName());
        System.out.println("----------------------------");
        System.out.println("Thông tin sinh viên thứ ba: ");
        System.out.println("Mã sinh viên: "+s3.getStuId());
        System.out.println("Họ tên: "+s3.getFullName());
        System.out.println("Giới tính: "+(s3.getGender()?"Nam":"Nữ"));
        System.out.println("Ngày sinh: "+s3.getBirthday().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        System.out.println("Quê quán: "+s3.getAddress());
        System.out.println("Lớp học: "+s3.getClassName());
    }
}
