public class GetIthBit {
    public static int getIthBit(int n,int i){
        int Bitmask=1<<i;
        if((n&Bitmask)==0){
            return 0;
        }else{
            return 1;
        }
    }
    /*
    public static void main(String args[]){
        System.out.println(getIthBit(13,2));
    }

     */


    public static int setBit(int n,int i){
        int bitMask=1<<i;
        return n|bitMask;
    }
    /*
    public static void main(String args[]){
        System.out.println(setBit(10,2));
    }

 */

    public static int clearIthBit(int n,int i){
        int bitMask=~(1<<i);
        return n&bitMask;
    }/*
    public static void main(String args[]){
        System.out.println(clearIthBit(10,1));
    }
    */
    /*
    public static int updateBit(int n,int i,int newBit){
        if (newBit == 0) {
            return clearIthBit(n,i);
        }else{
           return setBit(n,i);
        }

    }

     */

    public static int removeLastIBits(int n,int i){

        return n&((~0)<<i);
    }
    public static void main(String args[]){
        //System.out.println(updateBit(10,2,1));
        System.out.println(removeLastIBits(10,3));
    }
}
