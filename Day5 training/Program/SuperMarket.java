public class SuperMarket {
    public static void main(String[] args) {
        String items[]={"Milk","Biscut","Eggs","Bread"};
        double prices[]={80.0,10.0,14.0,40.0};
        String cart[]={"Biscut","Eggs","Milk"};
        double total=0.0;
        for(String cartItem : cart){
            for(int j=0;j<items.length;j++){
                if(cartItem.equals(items[j])){
                    total+=prices[j];
                }
            }
        }
    
        System.out.println("Total Bill: "+total);
    }  
}
