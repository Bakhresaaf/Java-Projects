class type{
    public static void main(String a[])
    {
         //type conversion and casting
   int b=257;
   byte c=12;
   int d=2;
   float r=234f;
   //explicit castin
    c=(byte)b;
    d=(int)r;
   //automatic conversion
     b=c;
//for large to small casting a modulus is done
    System.out.println(c); 
    System.out.println(d);
    }
   
}

