public class EqualCheck{
    // Coompare to string
    public static void main(String[] args){
        String a = "AVATAR";
        String b = "avatar";

        if(a.equals(b)){
            System.out.println("Both string are equal.");
        }
        else {
            System.out.println("Both string are not equal.");
        }

        if(a.equalsIgnoreCase(b)){
            System.out.println("Both strings are equal.");
        }else{
            System.out.println("Both strings are not equal.");
        }
    }
}