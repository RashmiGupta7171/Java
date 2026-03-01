// public class Array {
//     public static void main(String[] args){
//         int[] numbers = {10 , 20 , 30 , 40};
//         int sum = 0;
//         for(int i = 0 ; i < numbers.length ; i++){
//             sum += numbers[i];
//         }
//         System.out.println("Sum of array :" + sum);
//     }

// }
// 

// public class Array {
//     public static int sumOfArray(int[] numbers) {
//         int sum = 0;
//         for (int i = 0; i < numbers.length; i++) {
//             sum += numbers[i];
//         }
//         return sum;
//     }

//     public static int productOfArray(int[] numbers) {
//         int product = 0;
//         for (int i = 0; i < numbers.length; i++) {
//             product += numbers[i];
//         }
//         return product;
//     }

//     public static void main(String[] args) {
//         int[] numbers = { 10, 20, 30 };
//         int sum = sumOfArray(numbers);
//         int product = productOfArray(numbers);
//         System.out.println("SUm of Array: " + sum);
//         System.out.println("product of Array: " + product);
//     }

// }


 class CalulateArray{
     public int sumOfArray(int[] numbers) {
        int sum = 0;
        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }
        return sum;
    }

    public int productOfArray(int[] numbers) {
        int product = 0;
        for (int i = 0; i < numbers.length; i++) {
            product += numbers[i];
        }
        return product;
    }
}

public class Array{
     public static void main(String[] args) {
        int[] numbers = { 10, 20, 30 };
        CalulateArray calculate = new CalulateArray();
           
        int sum = calculate.sumOfArray(numbers);
        int product = calculate.productOfArray(numbers);

        System.out.println("SUm of Array: " + sum);
        System.out.println("product of Array: " + product);
    }
}