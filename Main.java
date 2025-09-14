import java.util.*;
public class Main {
    public static void main(String[] args) {

        int n = 1000;
        int [] a = new int[n];

        Random ran = new Random();
        for (int i = 0; i < n; i++){
            a [i] = ran.nextInt(0, 10000);
        }

        long mR = -1;
        for (int i = 0; i < n; i++){
            for ( int j = 0; j < n && j != i; j++){
              for (int k = 0; k < n && k != i && k != j; k++){
                  if(a[i] == a[j] * a[k] && a[i] % 14 == 0 && a[i] > mR){
                   mR = a[i];
                      System.out.println(mR + " = "+ a[j] + " * " + a[k]);
                  }
                }
            }
        }
        System.out.println(mR);
    }
}
