class WashingMachine {
   static boolean isOn;
   static int maxSpeed=50;
   static int currentSpeed;
   static int minSpeed=0;
	  public static void onOrOff() {
	  
	  if(isOn== false){
	  
	  isOn=true;
	  System.out.println("the WashingMAchine is on");
	  }
	  else{
	  
	  isOn=false;
	  System.out.println("the WashingMachine is off");
	  
	  }
	  } 
	  
	  
	  public static void increaseSpeed() {
	      System.out.println("increaseSpeed is started");
		  if(isOn==true){
		          if(currentSpeed<maxSpeed){
					  currentSpeed=currentSpeed+1;
					  System.out.println("the currentSpeed is "+currentSpeed);
				  }
					  else{
						  System.out.println("wahingmachine Speed reached");
						  
	       }
				  }
				  
				  else{
					  System.out.println("on madu first");
				  }
		   
	  
	  }
	  
	  
	  public static void decreaseSpeed() {
		  
		  if(isOn==true){
			  
			  if(currentSpeed>minSpeed){
				  currentSpeed=currentSpeed-1;
				  System.out.println("decreaseSpeed started");
				  System.out.println("the currentSpeed is "+currentSpeed);
			  }
				  else{
					  System.out.println("min Speed reached");
				  }
			  }
		  
		  else{
			  System.out.println("on madu first");
		  }
	  }
	  
	  
	  }