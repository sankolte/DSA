/*
for basic probs > array ko shuru karne se pehele in SHEET ye kar leta hu atleast 

Largest element
Second largest element
third largest element 
1796. Second Largest Digit in a String
Reverse array -> two pointer method 
283. move zero's -> another two pointer     <<<<<<<<****fast-slow pointer pattern >>>>>>>>>
Check sorted array ( order agnostic wala)
also follow up some leetcode quis :: Monotonic Array : last me kiya cover after main func

Linear search


*/


public class basicProb {
    

    // Prob1 >> LARGEST PROB
     int LargestElement(int[]arr){
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
             }
     }
        return max;
    }


    //PROB2 >> Second LARGEST NUMBER
    int SecondLargest(int[]arr2){
        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;

        for (int i = 0; i < arr2.length; i++) {

            if (arr2[i] > max) {

                secondMax = max;   // max becomes previous-max 
                max = arr2[i];     // and then update max

            }

            else if ((arr2[i] > secondMax) && (arr2[i] < max)) {

                secondMax = arr2[i];    // dry karo khud samajh aayega 

            }
        }
        return secondMax;
    }


    //PROB3 >> THIRD LARGEST NUMBER   ( distinct chahiye tha toh had to handle duplicate values also)  
    // leetcode : https://leetcode.com/problems/third-maximum-number/ 

    
class Solution {
    public int thirdMax(int[] nums) {

        /*
         * INT vs LONG IN JAVA
         *
         * 1. int is a 32-bit data type.
         *    Range: -2,147,483,648 to 2,147,483,647
         *
         * 2. long is a 64-bit data type.
         *    It can store much larger and smaller values than int.
         *
         * 3. Integer.MIN_VALUE represents the smallest possible int.
         *    Long.MIN_VALUE represents the smallest possible long.
         *
         *
         * WHY ARE WE USING LONG IN THIS PROBLEM?
         *
         * We initially used:
         * int max = Integer.MIN_VALUE;
         *
         * But Integer.MIN_VALUE is also a valid element   agar array me Integer.MIN_VALUE ki hi value present hui toh ?? toh we have a cond  nums[i]==thirdMax continue; wo diresc takip jo jayega >> matlab wo ans hote hue bhi usko grahya nahi dhara jayega 
         * that can exist inside the input array.
         *
         * This creates a problem:
         * Our duplicate-check condition might mistake an actual
         * array element for an uninitialized variable.
         *
         * Example:
         * nums = [1, 2, -2147483648]
         *
         * If thirdMax is initialized with Integer.MIN_VALUE,
         * the actual third element gets mistaken as a duplicate.
         *
         * SOLUTION:
         * Use Long.MIN_VALUE as the initial placeholder.
         *
         * Long.MIN_VALUE is smaller than every possible int value.
         * Therefore, no element from an int array can equal
         * this placeholder.
         *
         *
         * AUTOMATIC TYPE PROMOTION:
         *
         * nums[i] is int, whereas max/secMax/thirdMax are long.
         *
         * Java automatically converts int to long during comparison.
         * This is called widening primitive conversion.
         *
         * Example:
         * int a = 10;
         * long b = a;  // Allowed automatically
         *
         *
         * WHY DOES THE RETURN TYPE REMAIN INT?
         *
         * Our input is an int array.
         * Every actual element of this array fits within int range.
         *
         * We use long only for internal calculations and
         * to maintain a safe placeholder value.
         *
         * Therefore, we can safely typecast the final answer:
         * return (int) thirdMax;
         *
         *
         * TYPE CONVERSION RULE:
         *
         * int -> long : Automatically allowed (Widening)
         * long -> int : Explicit casting required (Narrowing)
         *
         * Example:
         * int a = 10;
         * long b = a;             // Valid
         *
         * long x = 10000000000L;
         * int y = (int) x;       // Explicit casting required
         *
         * Note: Narrowing can cause data loss if the value
         * is outside the destination data type's range.
         */

        long max = Long.MIN_VALUE;
        long secMax = Long.MIN_VALUE;
        long thirdMax = Long.MIN_VALUE;

        for (int i = 0; i < nums.length; i++) {

            // Skip duplicate elements
            if (nums[i] == max || nums[i] == secMax ||
                nums[i] == thirdMax) {
                continue;
            }

            // New maximum: shift all three positions
            if (nums[i] > max) {
                thirdMax = secMax;
                secMax = max;
                max = nums[i];
            }

            // New second maximum: shift old second to third
            else if (nums[i] > secMax) {
                thirdMax = secMax;
                secMax = nums[i];
            }

            // New third maximum
            else if (nums[i] > thirdMax) {
                thirdMax = nums[i];
            }
        }

        // If third maximum doesn't exist, return maximum
        if (thirdMax == Long.MIN_VALUE) {
            return (int) max;
        }

        return (int) thirdMax;
    }
}


// PROB4 >> 1796. Second Largest Digit in a String     LEETCODE : https://leetcode.com/problems/second-largest-digit-in-a-string/description/


    public int secondHighest(String s) {

        // Initialize max and secMax with -1.
        // Why -1?
        // Because valid digits are only from 0 to 9.
        // So -1 is a safe placeholder.

        int max = -1;
        int secMax = -1;

        // Traverse the entire string character by character.
        for (int i = 0; i < s.length(); i++) {

            // Get the character at the current index.
            // Note: This is a char, not an int.
            char ch = s.charAt(i);

            // Check whether the current character is a digit.
            // If it is a letter, we simply ignore it.
            if (Character.isDigit(ch)) {

                // Convert the digit character into an integer.
                // Example: '7' - '0' = 55 - 48 = 7
                int num = ch - '0';

                // Skip duplicates.
                // We need the second LARGEST DISTINCT digit.
                if (num == max || num == secMax) {
                    continue;
                }

                // Case 1: We found a new maximum.
                // Shift the old maximum into secMax.
                if (num > max) {
                    secMax = max;
                    max = num;
                }

                // Case 2: Number is smaller than max
                // but greater than secMax.
                // So it becomes our new second maximum.
                else if (num > secMax) {
                    secMax = num;
                }
            }
        }

        // If no second-largest distinct digit exists,
        // secMax will remain -1.
        return secMax;
    }


    //PROB5 >> REVERSE THE ARRAY -> TWO POINTER OP 
 
    public int[] ReverseArray(int[] arr3){       // dekho array ko return karna he : toh return type array rakho > this is how we retrun a araay >>

        
        int left=0;
        int right = arr3.length-1;
        int temp;

        while(left<right){

            temp=arr3[left];
            arr3[left]=arr3[right];
            arr3[right]=temp;
            
            left++;
            right --;


        }
        return arr3;
    }


    // PROB6 >> CHECK WHTHER THE ARRAY IS SORTED : ABB IT CAN BE INCR OR DECR OR ORDER AGNOSTIC ARRAY 
    
    boolean isAscending(int[] arr4){
        if(arr4[0]<arr4[arr4.length-1]){
            return true;
        }
        else
        {
            return false;
        }
    }

    boolean sortedOrNot(int[] arr4){
        // we will do order agnostic array ka 
        //pehele see ki order kya ho sakta he okay uske liye booleans fucntion banaya : isAscending

        if(isAscending(arr4)){
            // yacha arth check karat ahe ki if true asla he statment matlab agar array is ascending good abhi check karo agge ka sorted ka logic 
            // firslty chekcing for ascsorted he kya 
           for(int i=0;i<arr4.length-1;i++){

            if(arr4[i]>arr4[i+1]){
                return false;
            }

            }
        }
        else{
            for(int i=0;i<arr4.length-1;i++){

            if(arr4[i]<arr4[i+1]){
                return false;
            }

            }

        }
        
        return true;

        }
    



    public static void main(String[] args) {
        basicProb obj = new basicProb();

        int[] arr={22,33,44,55,66};
        int result=obj.LargestElement(arr);
        System.out.println(result);

//-------------------------------------------------
        int[] arr2 ={22,33,44,55,55,66};
        int result2=obj.SecondLargest(arr2);
        System.out.println(result2);
//-------------------------------------------------


    }
}


/*
psvm(string[] args){

    int[]arr={22,33,44,55};
    int max= Integer.MIN_VALUE;

    for(int i=0;i<arr.length;i++){
    
        if(max<arr[i]){
        
            max=arr[i];
        
        }

    
    }
        return max;
}
        
// second largest number
he bagh aoan ne find kiya largest okay abhi main logic is ki jo previous max he it will be second max right >


int secondLargestNum(int[] arr){

    int max=Integer.MIN_VALUE;
    int sec_max;

    for(int i=0;i<arr.length;i++){

        if(arr[i]>max){
        sec_max=max;
        max=arr[i];
        }

        // now dekho wjat of aise ekk aye number which is max se chota but which is a sec_max like what is wo iss wale if() check me betha hi nahi >

        if(sec_max<arr[i]){
            sec_max=arr[i];
        }
    
    }

}



*/

//LeetCode 896 – Monotonic Array  : https://leetcode.com/problems/monotonic-array/

class Solution {
    public boolean isMonotonic(int[] nums) {

        // Initially assume both directions are possible
        boolean isIncreasing = true;
        boolean isDecreasing = true;

        // Traverse and compare adjacent elements
        for (int i = 0; i < nums.length - 1; i++) {

            // Increasing order is violated
            if (nums[i] > nums[i + 1]) {
                isIncreasing = false;
            }

            // Decreasing order is violated
            if (nums[i] < nums[i + 1]) {
                isDecreasing = false;
            }
        }

        // If either direction is still valid, return true
        return isIncreasing || isDecreasing;
    }
}


/*
Meaning: An array is monotonic if it is either:

Increasing (non-decreasing)

Decreasing (non-increasing)

Equal elements are allowed.

My Approach

Initially, I thought of using my isAscending() method from Order Agnostic Binary Search to identify the direction using the first and last elements.

But that approach has a loophole.

Example:

[1, 5, 3, 7, 9]

First element is smaller than the last, but the array is not sorted.

So instead of identifying the direction first, we can maintain two boolean variables:

boolean isIncreasing = true;
boolean isDecreasing = true;

Traverse the array and eliminate whichever direction gets violated.

*/