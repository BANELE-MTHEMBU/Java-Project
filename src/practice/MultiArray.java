package practice;

public class MultiArray {
    public static  void main(String[] args){
        int[][] twoD = new int[3][6];
        for(int i=0;i<twoD.length;i++){
            for(int j=0;j<twoD[i].length;j++){
                twoD[i][j] = i+j;
                System.out.printf("%d ",twoD[i][j]);
            }
        }

        int[] array = {1,2,3,4,5};

        System.out.printf("%nThe new enhanced for loop below:");
        int sum = 0;
        for(int num:array){
            num=num+1;
            sum+=num;
            System.out.printf("%n%d ",sum);
        }
    }




}

