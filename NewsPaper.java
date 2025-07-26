class NewsPaper {
    // Default constructor
    NewsPaper() {
        System.out.println("NewsPaper constructor is invoked");
    }

    // Parameterized constructor
    NewsPaper(int paperId, String name, String language, double price, String publisher, int circulation) {
        System.out.println("NewsPaper constructor is invoked");
        this.paperId = paperId;
        this.name = name;
        this.language = language;
        this.price = price;
        this.publisher = publisher;
        this.circulation = circulation;
    }
	
	 // Instance variables
    int paperId;
    String name;
    String language;
    double price;
    String publisher;
    int circulation;


    // Method to display newspaper details
    void getNewsPaperInfo() {
        System.out.println("Paper ID: " + paperId);
        System.out.println("Name: " + name);
        System.out.println("Language: " + language);
        System.out.println("Price: ₹" + price);
        System.out.println("Publisher: " + publisher);
        System.out.println("Circulation: " + circulation + " copies");
    }
}

