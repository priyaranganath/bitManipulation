public class ClearInRange {
    /*public static int clearIBitsInRange(int n,int i,int j){
        int a=1<<j+1;
        int b=1<<i -1;
        int bitMask=a|b;
        return n&bitMask;
    }
    public static void main(String args[]){
        System.out.println(clearIBitsInRange(10,2,4));
    }

     */
    public static boolean isPowerOfTwo(int n){
        return (n&(n-1))==0;
    }
    public static void main(String args[]){
        System.out.println(isPowerOfTwo(7));
    }
}
