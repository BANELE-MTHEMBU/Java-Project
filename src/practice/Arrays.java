package practice;

public class Arrays {
    double[] temperature = new double[35];
    public double modifyArray(double[] temperature){
        return temperature.length;
    }

    public static void main(String[] args){
        int[] arry = new int[]{10, 10, 4, 4, 3, 2};
//        int[] arry = {10, 10, 4, 4, 3, 2};
        int total = 0;
        for(int number:arry){
            total+=number;
        }
        for(int count=0;count<arry.length;count++){
            System.out.print(arry[count] +" ");

        }

    }
}
