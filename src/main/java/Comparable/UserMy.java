package Comparable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public record UserMy(int id, String name)
//        implements Comparable<UserMy>
{
//    @Override
//    public int compareTo(UserMy o) {
//        return this.id()-o.id();
//    }


    public static void main(String[] args) {
        List<UserMy> list = List.of(
                new UserMy(4,"User4"),
                new UserMy(1,"User1"),
                new UserMy(3,"User3"),
                new UserMy(2,"User2")
                );

        List<UserMy> collect = new ArrayList<>(list);

        System.out.println(list);
        Collections.sort(collect, (a,b)-> a.id-b.id);
        System.out.println("sorted list :" +collect);

        String s = "abc";
        s.equals("abc");
    }
}
