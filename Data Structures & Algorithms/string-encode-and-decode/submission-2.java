class Solution {

    public String encode(List<String> strs) {
      String s="";
      for(int i=0;i<strs.size();i++)
      {
        System.out.println("h");
        if(strs.get(i)=="")
        s+="null \n";
        else
        s+=strs.get(i)+" \n";
      }
      return s;
    }

    public List<String> decode(String str) {
              //List<String> s=new ArrayList<>();
              if(str.length()==0)
              return new ArrayList<>();
              String t[]=str.split(" \n");
              for(int i=0;i<t.length;i++)
              if(t[i].equals("null"))
              t[i]="";
             return Arrays.asList(t);
    }
}
