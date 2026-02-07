
public class Printer {

    public static void main(String[] args) {
        // You can test the method here
        int[] array = {5, 1, 3, 4, 2};
        printArrayInStars(array);
    }

    public static void printArrayInStars(int[] array) {
        // Write some code in here
        for (int i = 0; i < array.length; i++) {
            
            int numberOfStars = array[i];
            
            int j = 0;
            
            while (j < numberOfStars) {
                System.out.print("*");
                j += 1;
            }
            
            System.out.println("");
        }
    }

}
