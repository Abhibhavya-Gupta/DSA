class Solution {
    public String convert(String s, int numRows) {
        //n-1 + n-2
        if(numRows==1) return s;

        int c=0;
        boolean flag=true;
        int temp=s.length();
        StringBuilder sb = new StringBuilder("");
        while(temp>0)
        {
            if(flag) 
            {
                temp-=numRows;
                c++;
            }
            else 
            {
                
                int diagonal = Math.min(temp, numRows - 2);
                c += diagonal;
                temp -= diagonal;
            }
            flag=!flag;
            
        }
        System.out.println(c);
        char[][] m = new char[numRows][c];
        for(char r[]:m)
        {
            Arrays.fill(r,'0');
        }
        int k=0;
        flag=true;
        int i=0;
        while(i<c) //col
        {
            if(flag)
            {
                for(int j=0;j<numRows;j++) //row
                {
                    if(k>=s.length()) break;
                    m[j][i]=s.charAt(k);
                    k++;
                } 
                i++; 
            }
            else{
                for(int j=numRows-2;j>0;j--) //row
                {
                    if(k>=s.length()) break;
                    m[j][i]=s.charAt(k);
                    k++;
                    i++;
                }
            }

            if(k>=s.length()) break;
            flag=!flag;
        }


        for(char[] r:m)
        {
            for(char ch:r)
            {
                if(ch!='0')
                sb.append(ch);
            }
        }
        return sb.toString();
    }
}