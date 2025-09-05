public class Bitmask {
    public static void oddOrEven(int n){
        int bitmask=1;
        if((n&bitmask)==0){
            System.out.println("The number is even");
        }else{
            System.out.println("The number is odd");
        }
    }
    public static void main(String args[]){
        oddOrEven(5);
        oddOrEven(12);
    }
}
