package multidimensional_Array;

public class Maximum_element {
    public static void main(String[] args) {

        int[][] arr = {{2,5,7,8}, {5,8,6,7}, {8,5,9,7}};

        int max = arr[0][0];

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (arr[i][j] > max) {
                    max = arr[i][j];
                }
            }
        }

        System.out.println(max);
    }
}