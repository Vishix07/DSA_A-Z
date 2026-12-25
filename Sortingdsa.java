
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
            int didrun = 0;
            for (int j = 0; j <= i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j + 1];
                    arr[j + 1] = arr[j];
                    arr[j] = temp;
                    didrun = 1;
                }
                
                }
                if(didrun == 0){
                    break;
            }
            System.out.println("runs");
        }
        return 0;
    }

    static int insertionSort(int n, int arr[]){

        for(int i = 0; i <= n-1 ; i++){
            int j = i; 
            while( j > 0 && arr[j-1] > arr[j]){
                int temp = arr[j-1];
                arr[j-1] = arr[j];
                arr[j] = temp;
                j--;

                System.out.println("runs"); 
            }
        }
        return 0;
    }

    static void  mergeSort(int low, int high, int arr[]){

        mergeSortHelper(low, high, arr);
    }

     static void mergeSortHelper(int left, int right, int arr[]){

        if( left >= right) return ;

        int mid = (left+right)/2;

        mergeSortHelper(left, mid, arr);
        mergeSortHelper(mid+1, right, arr);
        merge(arr, left, mid, right);

    }

     private static void  merge(int [] arr, int left, int mid, int right){

            List<Integer> leftPart = new ArrayList<>();
            List<Integer> rightPart = new ArrayList<>();

            for(int index = left; index <= mid; index++){
                leftPart.add(arr[index]);
            }
            for(int index = mid+1; index <= right; index++){
                rightPart.add(arr[index]);
            }

            int leftIndex = 0;
            int rightIndex = 0;
            int writeIndex = left;

            while(leftIndex < leftPart.size() && rightIndex < rightPart.size()){
                
                if(leftPart.get(leftIndex) <= rightPart.get(rightIndex) ) {
                    arr[writeIndex] = leftPart.get(leftIndex);
                    leftIndex++;
                }else{
                    arr[writeIndex] = rightPart.get(rightIndex);
                    rightIndex++;
                }
                writeIndex++;
            }

            while(leftIndex < leftPart.size()) {
                arr[writeIndex] = leftPart.get(leftIndex);
                leftIndex++;
                writeIndex++;
            }

            while(rightIndex < rightPart.size()){
                arr[writeIndex] = rightPart.get(rightIndex);
                rightIndex++;
                writeIndex++;
            }
        }
        
        static void quickSort(int arr[],int low , int high){

            qs(arr,low , high);

        }

        static void qs(int arr[],int low , int high){

            if(low < high){
                int partition = qshelper(arr, low, high);
                qs(arr, low, partition-1);
                qs(arr, partition+1, high);

            }
        }

        static int qshelper(int arr[], int low, int high){

            int pivot = arr[low];
            int i = low;
            int j = high;

            while(i < j){

                while( i<= high-1 && arr[i] <= pivot ) {
                    i++;
                }
                while( j > low+1 && arr[j] > pivot){
                    j--;
                }
            }
            int temp = arr[low];
            arr[low] = arr[j];
            arr[j] = temp;

            return j;
                
            }
        

       

     


    public static void main(String[] args) {

        int n = sc.nextInt();
        int arr[] = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // bubbleSort(n, arr);
        // for (int i = 0; i < n; i++) {
        //     System.out.print(arr[i] + " ");
        // }

            insertionSort(n, arr);
            for (int i = 0; i < n; i++) {
                System.out.print(arr[i] + " ");
            }

        // mergeSort(0, n-1, arr);
        // for (int i = 0; i < n; i++) {
        //     System.out.print(arr[i] + " ");
        // }

        // quickSort(arr,0,n-1);
        // for(int i = 0; i< n; i++){
        //     System.out.print(arr[i] + " ");
        // }

        sc.close();

    }

}
