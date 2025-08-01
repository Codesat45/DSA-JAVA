public class FibonacciDP {
    static int [] fibSeries(int n) {
        int [] dp =new int[n+1];
        if(n>=1){
            dp[1]=1;
            for(int i=1;i<=n;i++){
                dp[i]=dp[i-1]+dp[i-2];

            }
            return dp ;
        }
        public static void main(String [] args){
            int n=10;
            int [] result=fibSeries(n);
            for(int i=0;i<=n;i++){
                System.out.println(result[i]+" ");
            }
        
        }
    
}
