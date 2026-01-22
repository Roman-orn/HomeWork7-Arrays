import java.util.Arrays;
import java.util.Random;

public class Main {
    static void main(String[] args){

        int[] array = new int[20];
        Random random = new Random();

        for (int i = 0; i < array.length; i++) {
            array[i] = random.nextInt(-100, 101);
        }

        System.out.print("Array: " + Arrays.toString(array) + "\n");

        sumNegativeNumber(array);
        evenNumbers(array);
        oddNumbers(array);
        minNumber(array);
        maxNumber(array);
        arithmeticMean(array);
    }

    public static void sumNegativeNumber(int[] array) {
        int sum = 0;
        for(int number : array){
            if(number < 0){
                sum += number;
            }
        }
        System.out.println("Sum of negative number: " + sum);
    }

    public static void evenNumbers(int[] array) {
        int count = 0;
        for(int number : array){
            if(number % 2 == 0 && number != 0) count++;
        }
        System.out.println("Number of even numbers: " + count);
    }

    public static void oddNumbers(int[] array) {
        int count = 0;
        for(int number : array){
            if(number % 2 != 0 || number == 0) count++;
        }
        System.out.println("Number of odd numbers: " + count);
    }

    public static void minNumber(int[] array) {
        int minNumber = array[0];
        int index = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] < minNumber) {
                minNumber = array[i];
                index = i;
            }
        }
        System.out.println("Minimum number: " + minNumber + " (index " + index + ")");
    }

    public static void maxNumber(int[] array) {
        int maxNumber = array[0];
        int index = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] > maxNumber) {
                maxNumber = array[i];
                index = i;
            }
        }
        System.out.println("Maximum number: " + maxNumber + " (index " + index + ")");
    }

    public static void arithmeticMean(int[] array) {
        int sum = 0;
        int count = 0;
        double average;
        for (int i = 0; i < array.length; i++) {
            if (array[i] < 0) {
                for (int j = i + 1; j < array.length; j++) {
                    sum += array[j];
                    count++;
                }
                average = (double) sum / count;
                System.out.printf("Arithmetic mean after the first negative number: %.2f", average);
                return;
            }
        }
        System.out.println("There are no negative numbers");
    }
}
