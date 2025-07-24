class Addition {
 
    public static void main(String[] add){
           
    add(67,78);
	sub(78,67);
	 mul(10,2);
	 div(10,2);
	mod(10,2);

	}
public static void add(int num1, int num2)
{
      int total = num1+num2;
System.out.println(total);
}

public static void sub(int num1, int num2)
{
      int total = num1-num2;
System.out.println(total);
}

public static void mul(int num1, int num2)
{
      int total = num1*num2;
System.out.println(total);
}	  	  	  


public static void div(int num1, int num2)
{
      int total = num1/num2;
System.out.println(total);
}	  

public static void mod(int num1, int num2)
{
      int total = num1%num2;
System.out.println(total);
}	  
}