class Solution {
    public int countPrimes(int n) {
        if(n==0 || n==1) return 0;
        boolean[] prime = new boolean[n];
        Arrays.fill(prime,true);
        prime[0]=false;
        prime[1]=false;
        int p=2;
        for(int i=p; i*i < n ; i++)
        {
            for(int j=i*i; j<n; j+=i)
            {
                prime[j]=false;
            }
        }
        int count=0;
        for(int i=0;i<n;i++)
        {
            if(prime[i]) count++;
        }
        return count;
    }
}