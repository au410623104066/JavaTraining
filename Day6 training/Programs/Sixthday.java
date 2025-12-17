// public class Sixthday {
    
// }
// String 
// String methods
// length()
// isBlank()
// isEmpty()
public class Sixthday{
    public static void main(String[] args) {
        String str1= new String("Hello");
        String str2="World";
        System.out.println(str1+" "+str2);  
        // length
        System.out.println(str1.length()); 
        // isBlank
        // returns true if the string is empty or contains only white space codepoints
        // otherwise flase
        String str3=" t";
    System.out.println(str3.isBlank()); 
    
        // isEmpty
        // it returns true when the length of the string is 0 otherwise false
        // to check the spaces
        String s2="";
        System.out.println(s2.isEmpty());

        // compare
        String s1= new String("ABC");
        String s3=new String("ABC");
        if(s1==s3){
            System.out.println("s1 and s3 are equal");
        }else{
            System.out.println("s1 and s3 are not equal");
        }
        String str5="abc";
        String str6="abc";
        if(str5==str6){
            System.out.println("It is equal");
        }else{
            System.out.println("It is not equal");
        }

        //equals()
        String ss1="abc";
        String ss2="abc";
        System.out.println(ss1.equals(ss2)); // true

        // equalsIgnoreCase()
        String st1 ="Abc";
        String st2="abC";
        System.out.println(st1.equalsIgnoreCase(st2));

        //compareTo()
        String string1="abc";
        String string2="abc";
        System.out.println(string1.compareTo(string2));

        //compareToIgnoreCase()
        String stt1="ABC";
        String stt2="abc";
        System.out.println(stt1.compareToIgnoreCase(stt2));

        //startsWith()
        String start="HelloWorld";
        System.out.println(start.startsWith("Hello")); // true

        // endsWith()
        String end="HelloWorld";
        System.out.println(end.endsWith("World")); // true

        // contains()
        String contain="HelloWorld";
        System.out.println(contain.contains("World")); // true

        // contains()
        String con="HelloWorld";
        System.out.println(con.contains("world")); // false


    }
}