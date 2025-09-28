//assignment operators
class operator{
    public static void main(String args[])
    {
        int num1=1;
        int num2=2;
        int result;
        int result1;

        int x=1;
        int y=3;
        int a=5;
        int b=7;
        result= num1%num2;// modulus operator gives a reminder
        result1= num1+num2;
        result+=2;
        //fetch value then increment
        result++; //preincrementing
        result--; //predecrementing
        //first increment then fetch value
        ++result1;//postincrement++
        --result1;//predecrementing
       
        //logical operators
        //and&           or|   t    not!
        //t/t=t         t/t=t       t= f
        //t/f=f         t/f=t       f=t
        //f/t=f         f/t=t
        //f/f=t         f/f=f

        //and&&           or||   t    not!
        //t/t=t         t/t=t       t= f
        //t/f=f         t/f=t       f=t
        //f/t=f         f/t=t
        //f/f=t         f/f=f
        boolean result2= x<y && a<b;


       System.out.println(result);
        System.out.println(result1);
        System.out.println(result2);  
    }
}


