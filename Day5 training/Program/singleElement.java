public class singleElement {
    public static void main(String[] args) {
        int a[]={4,1,2,5,6,1,2};
        int uniqe =0;
        for(int i=0;i<a.length;i++){
            uniqe=uniqe ^a[i];
        }
        System.out.println(uniqe);
    }
}