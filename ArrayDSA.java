
public class ArrayDSA {

    // static Scanner sc = new Scanner(System.in);

    static int largestElement(int n, int arr[]){

        int larg = arr[0];

        for(int i = 1; i < n; i++){
            if(arr[i] > larg){
                larg = arr[i];
            }
        }
        return larg;
    }

    static int secondLargestElements(int n , int arr[]){

        int largest = arr[0];
        int slargest = Integer.MIN_VALUE;

        for(int i = 1; i< n; i++){
            if(arr[i] > largest){
                slargest = largest;
                largest = arr[i];
            }else if(arr[i] > slargest && arr[i] < largest){
                slargest = arr[i];
            }
        }
        return slargest;
    }

    static int secondsmallestElement(int n , int arr[]){

        int smallest = arr[0];
        int ssmallest = Integer.MAX_VALUE;
        
        for(int i = 1; i< n; i++){
            if(arr[i] < smallest){
                ssmallest = smallest;
                smallest = arr[i];
            }else if(arr[i] < ssmallest && arr[i] > smallest){
                ssmallest = arr[i];

            }
        }
        return ssmallest;
    }
     
    static boolean isSorted(int n, int arr[]){

        for(int i = 1; i< n; i++){
            if(arr[i] >= arr[i-1]){
               
            } else{
                return false;
            }
        }
        return true;
    }

    static int removeDup(int n, int arr[]){
        int i = 0;
        for(int j = 1; j < n; j++){
            if(arr[i] != arr[j]){
                arr[i+1] = arr[j];
                i++;
            }
        }
        return i+1;
    }

    static void leftRotate(int n, int arr[]){

        int temp = arr[0];

        for(int i=1; i<n; i++){
            arr[i-1] = arr[i];

        }
        arr[n-1] = temp;
    }

    static void leftRotateByD(int n, int d, int arr[]){

        int temp[] = new int[d];

        for(int i = 0; i< d; i++){
            temp[i] = arr[i]; 
        }

        for(int i = d; i < n; i++){
            arr[i-d] = arr[i];
        }

        for( int i = n-d; i< n; i++){
            arr[i] = temp[i-(n-d)];
        }

    }

    static void reverse(int arr[], int left, int right){

        while(left < right){
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;

         }

        }

    static void leftRoateByReverse(int arr[], int k){

        if(arr.length <= 1){
            return;
        }

        int n = arr.length;
        
        k = k % n;

        if(k == 0){
            return;
        }


        reverse(arr, 0, k-1);
        reverse(arr,k, n-1);

        reverse(arr, 0, n-1);
    
    }

    static void removeZero(int arr[], int n){

        int j = -1;

        for(int i = 0; i< n; i++){
            if(arr[i] != 0){
                j =i;
                break;
            }
        }

        for(int i = j+1; i < n; i++){

            if( arr[i] != 0){
                 int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
                j++;
            }
        }
    }
    


    public static void main(String[] args){

        int arr[] = new int[]{2,5,4,9,8,6,4};

        int arr1[] = new int[]{1,2,2,2,3,4,4,5,7,8,9};

        int arr2[] = new int[]{1,2,3,4,5,6,7,8,9};

        int arr3[] = new int[]{1,2,0,3,0,0,4,5,0,0,7,8,0,0,9};

        int n = arr3.length;

        // int largest = largestElement(n, arr);
        // System.out.println("The largest element in the array is: " + largest);
        
        // int secondLargest = secondLargestElements(n, arr);
        // System.out.println("The second largest element in the array is: " + secondLargest);

        // int secondSmallest = secondsmallestElement(n, arr);
        // System.out.println("The second smallest element in the array is: " +secondSmallest);

        // boolean sorted = isSorted(n, arr);
        // System.out.println("The array is sorted: " + sorted);

        // int newLength = removeDup(arr1.length, arr1);
        // System.out.println("The new length of the array after removing duplicates is: " + newLength);

        // leftRotate(n, arr1);
        // System.out.print("The array after left rotation is: ");
        // for(int i = 0; i < n; i++){
        //     System.out.print(arr1[i] + " ");

        // leftRotateByD(n, 5, arr2);
        // System.out.print("The array after left rotation by d is: ");
        // for(int i =0 ; i< n; i++){
        //     System.out.print(arr2[i] + " ");

        // }

        // leftRoateByReverse(arr2, 3);
        // System.out.print("The array after left rotation by reverse is: ");
        // for(int i = 0; i < n; i++){
        //     System.out.print(arr2[i] + " ");
        // }

        removeZero(arr3, n);
        System.out.print("The array after removing zeros is: ");
        for(int i = 0; i < n; i++){
            System.out.print(arr3[i] + " ");
        }
    }
}
