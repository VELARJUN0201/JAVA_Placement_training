package java11.collections__;

import java.util.LinkedList;

public class task2 {
    public static void main(String[] args) {
        LinkedList<String> Students = new LinkedList<>();
        Students.add("chennai");
        Students.add("Mumbai");
        Students.add("Kolkata");
        Students.add("Delhi");
        Students.add("kochi");
        for (int i = 0; i < Students.size(); i++) {
            System.out.print(Students.get(i) + " ");
        }
        Students.set(2, "newyork");
        System.out.println();
        for (int i = 0; i < Students.size(); i++) {
            System.out.print(Students.get(i) + " ");
        }
        Students.remove(1);
        System.out.println();
        for (int i = 0; i < Students.size(); i++) {
            System.out.print(Students.get(i) + " ");
        }
        System.out.println();
        Students.addFirst("paris");
        Students.addLast("Mumbai");

        System.out.println("IS chennai Included : " + Students.contains("chennai"));
        System.out.println("Total city is  : " + Students.size());
        System.out.println("is city List Empty : " + Students.isEmpty());


    }

}