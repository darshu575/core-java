class PassPortSevaRun{
	
	
	public static void main(String args[]){
	boolean userIsRegistered=PassPortSeva.registerUser("Darshan","Chitradruga","darshan@123","darshan@123");
	System.out.println("is user registered:"+userIsRegistered);
	
	if(userIsRegistered){
	PassPortSeva.getUserInfo();
	}
	}

}