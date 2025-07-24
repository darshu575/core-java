class Projector{
   static boolean isConnected;
   static int maxVolume=10;
   static int currentVolume;
   static int minVolume=0;
     
	 
	  public static void onOrOff() {
	  
	  if(isConnected == false){
	  
	  isConnected=true;
	  System.out.println("the Projecter is on");
	  }
	  else{
	  
	  isConnected=false;
	  System.out.println("the Projector is off");
	  
	  }
	  } 
	  
	  
	  //increaseVolume
	  public static void increaseVolume() {
	      System.out.println("increaseVolume is started");
		  if(isConnected==true){
		          if(currentVolume<maxVolume){
					  currentVolume=currentVolume+1;
					  System.out.println("the currentVolume is "+currentVolume);
				  }
					  else{
						  System.out.println("Max volume reached");
						  
	       }
				  }
				  
				  else{
					  System.out.println("on madu first");
				  }
		   
	  
	  }
	  
	  
	  //decreasevolume
	  public static void decreaseVolume() {
		  
		  if(isConnected==true){
			  
			  if(currentVolume>minVolume){
				  currentVolume=currentVolume-1;
				  System.out.println("decreasevolume started");
				  System.out.println("the currentVolume is "+currentVolume);
			  }
				  else{
					  System.out.println("min volume reached");
				  }
			  }
		  
		  else{
			  System.out.println("on madu first");
		  }
	  }
	  
	  
	  }