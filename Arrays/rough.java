import java.util.Scanner;
// aise hi rough prac of writting code in java : getting used to java

public class rough{

    // mehthod for printing elements in array \
    static int printElement(int[]arr){
         for(int i=0;i<arr.length;i++){
             System.out.println(arr[i]);
         }

         return 0;  // abb kuch retrun karne ko nahi he tph 0 hi kar do retrun best >> 


    }

    // method for inputing elemeent in the array 
     int inputElement(int arr2[]){                                    // btw not a static mehtod : iska obj bana padega >>
         Scanner sc = new Scanner(System.in);

         for(int a=0;a<arr2.length;a++){
             System.out.println("enter the element in the array ");
              arr2[a] = sc.nextInt();
         } 
         return 0;

    }

    static int print2dArray(int[][]arr3){
        for(int i=0;i<arr3.length;i++){  // this is for row like abhi agar 3 rows he in matrix toh i=1 i=2 i=3 buss khatam 

            for(int j=0;j<arr3[i].length;j++){   // this one is for printing each and every element like see arr2[i] measn ekk pura row right will contain 3 elements toh jab tak wo kahatam na hoajye keep printing 

                System.out.println(arr3[i][j]);
            }
        }
        return 0;
    }


    public static void main(String[] args) {
        // int[] arr = {11,44,55,22};
        // int[] arr2= new int[3];

        // // pehele print karate he okay
        // for(int i=0;i<arr.length;i++){
        //     System.out.println(arr[i]);

        // }

        // //abhi input lete in array like array ko bharte he arr2 ko 
        // Scanner sc = new Scanner(System.in);

        // for(int a=0;a<arr2.length;a++){
        //     System.out.println("enter the element in the array ");
        //      arr[a] = sc.nextInt();
        // }

        int[] arr={23,44,22,11};
        printElement(arr);

        //------------------------

        int []arr2=new int[4];
        rough obj = new rough();
        obj.inputElement(arr2);

        //------------------
        int[][] arr3 = {
    {1, 2, 3},
    {4, 5, 6},
    {7, 8, 9}
                    };
     
    print2dArray(arr3);


    }
}
