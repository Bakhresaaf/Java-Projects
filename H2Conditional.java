class condition
{
    public static void main(String args[])
    {
        //conditional statement
         int x=8;
         int y=7;
        
        if (x<y)
        {
            System.out.println("Hello");
        }
         else{
            System.out.println("bye");
         }
         int w=876;
         int e=1134;
         int r=224;
       if(w<e && e<r)
       {
        System.out.println("The lowest number is" + w);
       } 
       else if(e<r && r<w)
       {
        System.out.println("The lowest number is" + e);
       }
        else{
        System.out.println("The lowest number is" + r);
      }


      //ternary condition
      //?:
      int t=5;
      

      boolean result4= t%2==0;

      //result4=t%2==0?20:10

      System.out.println(result4);
    }
}
