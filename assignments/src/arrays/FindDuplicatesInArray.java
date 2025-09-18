package arrays;

import java.util.HashSet;

public class FindDuplicatesInArray {

    public static void main(String[] args) {
        int[] array = {10, 20, 30, 10, 40, 20, 50};

        System.out.println("Duplicate elements in the array:");
        findDuplicates(array);
    }

    public static void findDuplicates(int[] array) {
        HashSet<Integer> seen = new HashSet<>();
        HashSet<Integer> duplicates = new HashSet<>();

        for (int num : array) {
            if (!seen.add(num)) {
                duplicates.add(num);
            }
        }

        if (duplicates.isEmpty()) {
            System.out.println("No duplicates found.");
        } else {
            for (int dup : duplicates) {
                System.out.println(dup);
            }
        }
    }
}
