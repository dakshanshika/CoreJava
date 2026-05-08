package EquslHashCodeConcept;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class TestMain {

    public static void main(String[] args) {

        Map<Student,String> map = new HashMap<>();
        Student s1 = new Student(1,"student");
        Student s2 = new Student(1,"student");
        Student s3 = new Student(2,"student2");

        s1.checkingVarArgs(25, "ad","asdfa","sfs","sdfs");
        System.out.println(s1.hashCode());
        System.out.println(s2.hashCode());
        System.out.println(s1.equals(s2));
        System.out.println(s1 == s2);
        System.out.println(s1.hashCode() == s2.hashCode());

//        String student1 = map.put(s1, "user1");
//        System.out.println("1:" +map);
//
//        String student2 = map.put(s1, "user2");
//        System.out.println("2:" +map);
//
//        String student3 = map.put(s3, "user3");
//        System.out.println("3:" +map);
//
//        System.out.println(map.get(s1));
//
//        String str1 = "Anshika";
//        String str2 = "Anshika";
//        String str3 = new String("Anshika");
//
//        System.out.println(str1.hashCode());
//        System.out.println(str2.hashCode());
//        System.out.println(str3.hashCode());
//
//        System.out.println(str1.equals(str2));
//        System.out.println(str1.equals(str3));
//
//        System.out.println(System.identityHashCode(str1));
//        System.out.println(System.identityHashCode(str2));


    }
}
