class MovieRunner{
    public static void main(String[] movie){
        String movieName="KANTARA";
        int noOfTickets=1000;
		int price=300;
        
        System.out.println(" Showing Movie Tickets ");
        Customer1.purchasing(movieName,noOfTickets,price);
        System.out.println(" The Movie Name:"+movieName);
        System.out.println("No Of Tickets is avialable :"+noOfTickets);
        System.out.println("Movie Ticket Closed....");
    }
}