public class FastExponentiation {
    public static int fastExponentiation(int x,int n){
        int m=n;
        int ans=1;
        while(n>0){
            if(n%2==1){
                ans*=x;
                n=n-1;
            }
            else{
                x=x*x;
                n=n/2;
            }
        }
        if(m<0){
            ans=1/ans;
        }
        return ans;
    }
    public static void main(String args[]){
        System.out.println(fastExponentiation(2,5));
    }
}
