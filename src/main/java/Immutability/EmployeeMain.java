package Immutability;

public class EmployeeMain {


    public static void main(String[] args) {
        Address add = new Address(250, "GGN");
        Employee emp1 = new Employee(1,add);

        add.setAddress("GGNNew");
       Address add2 = emp1.getAddress();
       add2.setAddress("dfsf");
        System.out.println(emp1);

    }


}
