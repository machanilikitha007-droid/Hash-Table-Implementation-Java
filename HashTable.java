import java.util.Scanner;

public class HashTable {

    static int[] table;
    static int size;

    static void insert(int key) {
        int index = key % size;

        while (table[index] != -1) {
            index = (index + 1) % size;
        }

        table[index] = key;
        System.out.println("Element inserted successfully.");
    }

    static void search(int key) {
        int index = key % size;
        int start = index;

        while (table[index] != -1) {
            if (table[index] == key) {
                System.out.println("Element found at index " + index);
                return;
            }

            index = (index + 1) % size;

            if (index == start) {
                break;
            }
        }

        System.out.println("Element not found.");
    }

    static void display() {
        System.out.println("\nHash Table:");

        for (int i = 0; i < size; i++) {
            System.out.println(i + " -> " + table[i]);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter hash table size: ");
        size = sc.nextInt();

        table = new int[size];

        for (int i = 0; i < size; i++) {
            table[i] = -1;
        }

        while (true) {
            System.out.println("\n===== HASH TABLE =====");
            System.out.println("1. Insert");
            System.out.println("2. Search");
            System.out.println("3. Display");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter element: ");
                    insert(sc.nextInt());
                    break;

                case 2:
                    System.out.print("Enter element to search: ");
                    search(sc.nextInt());
                    break;

                case 3:
                    display();
                    break;

                case 4:
                    System.out.println("Program ended.");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
