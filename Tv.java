class Tv{
   static boolean isOn;
   static int maxVolume=100;
   static int currentVolume;
   static int minVolume=0;
     
	 
	  public static void onOrOff() {
	  if(isOn == false){
	  
	  isOn=true;
	  System.out.println("the Tv is on");
	  }
	  else{
	  
	  isOn=false;
	  System.out.println("the tv is off");
	  
	  }
	  } 
	  
	  
	  //increaseVolume
	  public static void increaseVolume() {
	      System.out.println("increaseVolume is started");
		  if(isOn==true){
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
		  
		  if(isOn==true){
			  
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