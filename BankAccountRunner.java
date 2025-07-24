class BankAccountRunner 
{
  public static void main(String[] accouts) {
       
	   
	    System.out.println("main started");
		
		
		//methodName();
		  BankAccount.credit(1000.00);
		   System.out.println(BankAccount.balance);
		
		    
			   
	      BankAccount.debit(500.00);
		  		   System.out.println(BankAccount.balance);

		  

			   
			System.out.println("the main ended");
	}
}