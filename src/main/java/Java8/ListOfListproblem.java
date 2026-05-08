package Java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ListOfListproblem {
    public static void main(String[] args) {

        List<List<String>> skills =
                Arrays.asList(
                        Arrays.asList("Java", "Spring","Springboot"),
                        Arrays.asList("react","Angular","Javascript"),
                        Arrays.asList("Mysql","Postgresql","Oracle")
                );

        List<String> collect = skills.stream()
                .flatMap(list -> list.stream())
                .collect(Collectors.toList());

        System.out.println(collect);

        List<String> collect1 = collect.stream()
                .filter(i -> i.startsWith("S"))
                .collect(Collectors.toList());

        System.out.println(collect1);
    }
}

