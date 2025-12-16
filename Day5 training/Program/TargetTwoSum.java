public class TargetTwoSum {
    public static void main(String[] args) {
        int a[]={2,7,11,15};
        int k=9;
        for(int i=0;i<a.length;i++){
            for(int j=i+1;j<a.length;j++){
                if(a[i]+a[j]==k){
                    System.out.println("Indices: "+i+", "+j);
                }
            }
        }
    }
}