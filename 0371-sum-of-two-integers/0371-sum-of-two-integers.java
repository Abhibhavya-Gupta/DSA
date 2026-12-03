class Solution {
    public int getSum(int a, int b) {
        while(b!=0)
        {
            int carry = (a & b)<<1; //generating carry with & and shifting it to the left for next iteration
            a=a^b; // XOR behaves like sum without carry; 'a' mein hum sum ko accumulate kr rhe hai
            // 2 + 3 :iteration1 mein carry wala factor nhi ayega joki next iteration2 mein add hoga  
            b=carry;
        }
        return a;
    }
}