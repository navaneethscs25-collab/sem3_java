import java.util.Scanner;

class Main {
    public static void main (String args[]) {
        Scanner sc = new Scanner(System.in);
        double arr[] = new double[10];
        System.out.println("Eneter array elements : ");
        for(int i=0; i<10; i++) {
            arr[i] = sc.nextDouble();
        }
        double max=arr[0];
        double min=arr[0];
        double totalprice =0;
        int count=0;
        for(int i=0; i<10; i++) {
            if(arr[i] > max) {
                max = arr[i];
            }
            if(arr[i] < min) {
                min = arr[i];
            }
            totalprice += arr[i];
            if(arr[i] > 1000) {
                count ++;
            }
        }
        double avg = totalprice/10;
        System.out.println("Max :" + max);
        System.out.println("Min :" + min);
        System.out.println("Average :" + avg);
        System.out.println("No of prdts above 1000 :" + count);

    }

}