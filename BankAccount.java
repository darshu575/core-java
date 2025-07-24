class BankAccount {
     
	 
	     static double balance;
		 public static  void credit(double amount) 
		 {
			 
			 boolean check=amount>0.00;
		   if (check) {
			   
		 balance=+amount;
	   
		   }
		   else {
			    System.out.println("amount should be greter than 0");
		   }
		   
		 }
		   
		  public static void debit(double amount)
		  {
			  
			  
			  boolean check = amount <balance;
					if (check ) {
				  balance = balance- amount;

				    }
				   else {
					  
			 
				  System.out.println("amount is debit sussfully");
	
			  }
		 
		  }
}
		  