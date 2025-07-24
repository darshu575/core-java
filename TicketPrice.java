class TicketPrice{
    public static void prices(String movieName, int noOfTickets,int price){
        TicketCounter.counter(movieName,noOfTickets);
		System.out.println("the ticket price is "+price);
		
    }
}