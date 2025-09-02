package Data;

public class ArrIntro {
    public static void swap(int[] arr,int i , int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    public static void main(String[] args) {
        int [] arr;
        arr = new int[5];
        arr[0] = 30;
        arr[1] = 25;
        arr[2] = 80;
        arr[3] = 78;
        arr[4] = 12;

        swap(arr, 0,4);

//        System.out.println(arr.length);
        for(int i = 0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
    }
}
