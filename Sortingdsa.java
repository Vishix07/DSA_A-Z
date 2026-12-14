
import java.util.*;

public class Sortingdsa {

    static Scanner sc = new Scanner(System.in);

    static int selectionSort(int n, int arr[]) {

        for (int i = 0; i <= n - 2; i++) {

            int min = i;
            for (int j = i; j <= n - 1; j++) {
                if (arr[j] < arr[min]) {
                    min = j;
                }
            }
            //Swap 

            int temp = arr[i];
            arr[i] = arr[min];
            arr[min] = temp;
        }
        return 0;
    }

    static int bubbleSort(int n, int arr[]) {

        for (int i = n - 1; i >= 0; i--) {

            for (int j = 0; j <= i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j + 1];
                    arr[j + 1] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        return 0;
    }

    public static void main(String[] args) {

        int n = sc.nextInt();
        int arr[] = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        bubbleSort(n, arr);
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        sc.close();

    }

}
