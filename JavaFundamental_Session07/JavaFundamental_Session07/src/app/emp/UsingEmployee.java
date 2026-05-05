package app.emp;

import java.time.LocalDate;

public class UsingEmployee {
    public static void main(String[] args) {
        Employee e = new Employee("emp01","Nguyễn Tuấn Minh",true, LocalDate.of(1995,12,31),"Sơn Tây - Hà Nội","Rikkei Software","Development","DEV",5000000D,1.5F,1000000D);

        System.out.println(e);
        System.out.println("Lương: "+e.calSalary());
    }
}
