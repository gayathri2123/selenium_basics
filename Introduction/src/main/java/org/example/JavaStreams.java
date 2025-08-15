package org.example;

import org.testng.Assert;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;


public class JavaStreams {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();
names.add("arun");
names.add("anu");
names.add("aparna");
names.add("sathvik");
        // Filter names starting with "a"
        Stream.of("arun", "anu", "aparna", "sathvik").filter(s -> s.startsWith("a")).map(s->s.toUpperCase()).forEach(System.out::println);
        long c=names.stream().filter(s->s.endsWith("a")).count();
        System.out.println("ends with a count:"+c);
        names.stream().filter(s->s.length()>3).limit(1).map(s->s.toUpperCase()).forEach(System.out::println);
        names.stream().sorted().map(s->s.toUpperCase()).forEach(System.out::println);
        List<String> values= Arrays.asList("adam","devi","gayathri","chitra");
        List<String>values1=Arrays.asList("anu","anudhiya","nirmala","ajay");
        Stream<String>combined=Stream.concat(values.stream(),values1.stream());
//        combined.forEach(System.out::println);

        boolean flag=combined.anyMatch(s->s.equalsIgnoreCase("anu"));
        Assert.assertTrue(flag);
        List<String>value2=values1.stream().filter(s->s.startsWith("a")).collect(Collectors.toList());
        System.out.println(value2);//we used collect to store value
        //print unique sorted arrays of list
        List<Integer>numbers=Arrays.asList(7,5,2,4,1,99,1,5,4);
        List<Integer> num=numbers.stream().distinct().sorted().collect(Collectors.toList());
        System.out.println(num.get(1));
            System.out.println(num);


    }
}
