class PersonInfo{

    static String firstName;
    static String lastName;
    static int age;
    static long phoneNo;
    static double weight;
    static float height;
    static char gender;

    public static String getFirstName(){
        firstName="Darshan";
        firstName="";
        System.out.println("The Person Name Is:"+firstName);
        return firstName;
    }
    public static String getLastName(){
        lastName="o";
        System.out.println("The Person Last Name Is:"+lastName);
        return lastName;
    }
    public static int getAge(){
        age=23;
        System.out.println("The Person Age Is:"+age);
        return age;
    }
    public static long getPhoneNo(){
        
        phoneNo=9019828925L;
        System.out.println("The Person PhoneNo Is:"+phoneNo);
        return phoneNo;
    }
    public static double  getWeight(){
        weight=58.30;
        System.out.println("The Person Weight Is:"+weight+"KG");
        return weight;
    }
    public static float getHeight(){
        height=135.6f;
        System.out.println("The Person Height Is:"+height);
        return height;
    }
    public static char getGender(){
        gender='M';
        System.out.println("The Person Gender Is:"+gender);
        return gender;
    }
    
    }
