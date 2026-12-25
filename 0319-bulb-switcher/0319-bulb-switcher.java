class Solution {
    public int bulbSwitch(int n) {
        // boolean[] bits = new boolean[n];
        // Arrays.fill(bits,true);
        // int i=1;
        // while(i<n)
        // {
        //     for(int j=i;j<n;j+=i+1)
        //     {
        //         bits[j]=!bits[j];
        //     }
        //     i++;
        // }
        
        // int totalSet=0;
        // for(boolean bit:bits)
        // {
        //     if(bit) totalSet+=1;
        // }
        // return totalSet;
        // //time = Theta(n logn)

        return (int) Math.sqrt(n);
         //This formula works because perfect squares have an odd number of divisors (i.e., even presses After all bulbs are on) therefore, they always remain on. 
    }
}
