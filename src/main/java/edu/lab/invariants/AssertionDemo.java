package edu.lab.invariants;

public class AssertionDemo {
    public static void main(String[] args) {
        SortedIntList list = new SortedIntList();
        list.insert(5);
        list.insert(1);
        list.insert(9);
        list.insert(3);

        System.out.println("size=" + list.size());
        System.out.print("values: ");
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i) + " ");
        }
        System.out.println();

        // Side-effect experiment
        int[] counter = {0};
        assert ++counter[0] > 0;
        System.out.println("counter = " + counter[0]);
    }
}