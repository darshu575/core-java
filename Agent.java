class Agent{
           public static void purchase(String vegatable,int quantity){
		  System.out.println(" purchase is started");
		  Broker.brokerage(vegatable,quantity);
		  System.out.println("purchase is ended");
}
}
