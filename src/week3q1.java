import java.util.*;

public class week3q2 {

    static class client {
        String name;
        int riskScore;
        double accountBalance;

        // Constructor (must match class name)
        client(String name, int riskScore, double accountBalance) {
            this.name = name;
            this.riskScore = riskScore;
            this.accountBalance = accountBalance;
        }

        public String toString() {
            return name + ":" + riskScore;
        }
    }

    // Bubble Sort (Ascending by riskScore)
    public static void bubbleSort(client[] arr) {
        int n = arr.length;
        int swaps = 0;

        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;

            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j].riskScore > arr[j + 1].riskScore) {
                    client temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                    swaps++;
                }
            }

            if (!swapped) break;
        }

        System.out.println("Bubble Sort (Ascending): " + Arrays.toString(arr));
        System.out.println("Total swaps: " + swaps);
    }

    // Insertion Sort (Descending by riskScore, tie → accountBalance)
    public static void insertionSort(client[] arr) {
        for (int i = 1; i < arr.length; i++) {
            client key = arr[i];
            int j = i - 1;

            while (j >= 0 &&
                    (arr[j].riskScore < key.riskScore ||
                            (arr[j].riskScore == key.riskScore &&
                                    arr[j].accountBalance < key.accountBalance))) {

                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = key;
        }

        System.out.println("Insertion Sort (Descending): " + Arrays.toString(arr));
    }

    // Top 10 highest risk clients
    public static void topClients(client[] arr) {
        System.out.println("Top High Risk Clients:");
        int limit = Math.min(10, arr.length);

        for (int i = 0; i < limit; i++) {
            System.out.println(arr[i]);
        }
    }

    public static void main(String[] args) {

        client[] clients = {
                new client("clientC", 80, 5000),
                new client("clientA", 20, 2000),
                new client("clientB", 50, 3000),
                new client("clientD", 90, 7000),
                new client("clientE", 75, 1000)
        };

        // Bubble Sort
        client[] bubbleArr = clients.clone();
        bubbleSort(bubbleArr);

        // Insertion Sort
        client[] insertionArr = clients.clone();
        insertionSort(insertionArr);

        // Top 10
        topClients(insertionArr);
    }
}