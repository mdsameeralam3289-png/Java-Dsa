package multidimensional_Array;

public class MaxsumwithIndex {
    static void main(String[] args) {
        int[][] arr = {{2,5,7,8}, {5,8,6,7}, {8,5,9,7}};
        int maxSum =Integer.MIN_VALUE;
        int row=-1;
        for(int i=0; i<arr.length;i++){
            int sum=0;
            for(int j=0; j<arr[0].length;j++){
                sum+=arr[i][j];

            }
            if(sum>maxSum){
                maxSum=sum;
                row=i;
            }
        }
        System.out.println(row+" "+maxSum);
    }
}
