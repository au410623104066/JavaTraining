import java.util.Arrays;

public class Sortzero12 {
    public static void main(String[] args) {
        int a[]={0,2,1,2,0,1};
        int c0=0, c1=0, c2=0;
        for(int i=0;i<a.length;i++){
            switch(a[i]){
                case 0 -> c0++;
                case 1 -> c1++;
                case 2 -> c2++;
            }
        }
     for (int i=0;i<c0;i++) {
            {
                a[i]=0;
            }
        }
        for(int i=c0;i<c0+c1;i++) {
            {
            a[i]=1;
            }
        }
        for(int i=c0+c1;i<c0+c1+c2;i++){
            {
             a[i]=2;
            }
        }
        System.out.println(Arrays.toString(a));
    }
}