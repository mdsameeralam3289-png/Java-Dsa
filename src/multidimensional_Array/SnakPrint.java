package multidimensional_Array;

public class SnakPrint {
    static void main(String[] args) {
        int[][] arr = {{2,5,7,8}, {5,8,6,7}, {8,5,9,7}};
        for(int i=0; i<arr.length; i++){
            if(i%2==0){
                for( int j=0;j<arr[0].length;j++){
                    System.out.print(arr[i][j]+" ");
                }
            }
            else{
                for(int j=arr[0].length-1; j>=0; j--){
                    System.out.print(arr[i][j]+" ");
                }
            }
            System.out.println();
        }

    }
}

//Snak Print Column Wise

//package multidimensional_Array;
//
//public class SnakPrint {
//    public static void main(String[] args) {
//
//        int[][] arr = {{2,5,7,8}, {5,8,6,7}, {8,5,9,7}};
//
//        for(int j = 0; j < arr[0].length; j++) {
//
//            if(j % 2 == 0) {
//
//                for(int i = 0; i < arr.length; i++) {
//                    System.out.print(arr[i][j] + " ");
//                }
//            }
//            else {
//
//                for(int i = arr.length-1; i >= 0; i--) {
//                    System.out.print(arr[i][j] + " ");
//                }
//            }
//
//            System.out.println();
//        }
//    }
//}