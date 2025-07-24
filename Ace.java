class Ace {
   static boolean isOn;
   static int maxTempreture=3;
   static int currentTempreture;
   static int minTempreture=-3;
     
	 
	  public static void onOrOff() {
	  
	  if(isOn== false){
	  
	  isOn=true;
	  System.out.println("the Ace is on");
	  }
	  else{
	  
	  isOn=false;
	  System.out.println("the Ace is off");
	  
	  }
	  } 
	  
	  
	  public static void increaseTempreture() {
	      System.out.println("increaseTempreteure is started");
		  if(isOn==true){
		          if(currentTempreture<maxTempreture){
					  currentTempreture=currentTempreture+1;
					  System.out.println("the currentTempreture is "+currentTempreture);
				  }
					  else{
						  System.out.println("MaxTempreture reached");
						  
	       }
				  }
				  
				  else{
					  System.out.println("on madu first");
				  }
		   
	  
	  }
	  
	  
	  public static void decreaseTempreture() {
		  
		  if(isOn==true){
			  
			  if(currentTempreture>minTempreture){
				  currentTempreture=currentTempreture-1;
				  System.out.println("decreaseTempreture started");
				  System.out.println("the currentTempreture is "+currentTempreture);
			  }
				  else{
					  System.out.println("min Tempreture reached");
				  }
			  }
		  
		  else{
			  System.out.println("on madu first");
		  }
	  }
	  
	  
	  }