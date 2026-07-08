//package DSA_Java;


class RecursionBasics{

    // Print in Decreasing order
    public static void printDec(int n){
        if(n==1){
            System.out.println(n);
            return;
        }
        System.out.println(n + " ");
        printDec(n-1);
    }
    //Factorial 
    public static int factorial(int n){
        if(n==0){
            return 1;
        }
        int fnm1 = factorial(n-1);
        int fn = n * fnm1;
        return fn;
    }
    //Sum of n integers
    public static int CalSum(int n){
        if(n==1){
            return 1;
        }
        int snm1 = CalSum(n-1);
        int sum = n + snm1;
        return sum;
    }
    // Calculate nth fibonacci
    public static int fib(int n){
        if(n==0 || n==1){
            return n;
        }
       int fibnm1 = fib(n-1);
       int  fibnm2 = fib(n-2);
       int fibn = fibnm1 + fibnm2;
       return fibn;
    }
    //Sorted Array 
    public static boolean isSorted(int []arr, int i){
        if(i==arr.length-1){
            return true;
        }
        if(arr[i] > arr[i+1]){
            return false;
        }
       return  isSorted(arr, i+1);
    }
    //First Occurence
    public static int FirstOccur(int[] arr,  int key, int i){
        if(i==arr.length -1){
            return -1;
        }
        if(arr[i] == key){
            return i;
        }
        return FirstOccur(arr, key, i + 1);
    }

    //Last Occurence
    public static int lastOccur(int [] arr, int key, int i){
        if(i==arr.length){
            return -1;
        }
        int isFound = lastOccur(arr, key, i + 1);
        if(isFound == -1 && arr[i] == key){
            return i;
        }
        return isFound;
    }

    //Print x^n
    public static int power(int x, int n){
        if(n==0){
            return 1;
        }
        int nm1 = power(x, n -1);
        int xn = x * nm1;
        return xn;
    }
    //Print x^n optimized
    public static int OpPow(int a, int n){
        if(n==0){
            return 1;
        }
        int halfpow = OpPow(a, n/2);
        int halfpowsq = halfpow * halfpow;
        if(n %2 !=0){
            halfpowsq = a * halfpowsq;
        }
        return halfpowsq;
    }
    
    public static void main(String[] args) {
       int ans = fib(25);
       int arr[] = {1,3,4, 2,4};
        System.out.println(OpPow(2, 5));
    }
}