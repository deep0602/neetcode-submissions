class Solution {
    public int[][] intervalIntersection(int[][] firstList, int[][] secondList) {
        int[][] result=new int[2000][2];
        int a=0;
        int b=0;
        int c=0;
     //   int a_start=firstList[a][0];
     //   int a_end=firstList[a][1];
      //   int b_start=secondList[a][0];
       // int b_end=secondList[a][1];

        while(a<firstList.length && b<secondList.length)
        {
            while(a<firstList.length && firstList[a][1]< secondList[b][0])
                    a++;
                    if(a==firstList.length)
                    continue;
            while(b<secondList.length && secondList[b][1]< firstList[a][0])
                    b++;
                    if(b==secondList.length)
                    continue;
          // System.out.println(a+" "+b);
              result[c][0]=Math.max(firstList[a][0],secondList[b][0]);
               result[c++][1]=Math.min(firstList[a][1],secondList[b][1]);
              System.out.println(result[c-1][0]+" "+result[c-1][1]);
              // if(a<firstList.length && b<secondList.length )
               if(firstList[a][1]>=secondList[b][1])
               b++;
               else
               a++;
              

        }
        System.out.println(c);
        int result1[][]=new int[c][2];
        for(int i=0;i<c;i++)
        {result1[i][0]=result[i][0];
        result1[i][1]=result[i][1];
        }
        return result1;
        
    }
}