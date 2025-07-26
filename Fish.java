class Fish {

    int fishId;
    String name;
    String type;
    double length;
    double weight;
    String waterType;
    String origin;

    Fish() {
        System.out.println("Fish constructor is invoked");
    }

    Fish(int fishId, String name, String type, double length, double weight, String waterType, String origin) {
        System.out.println("Fish constructor is invoked");
        this.fishId = fishId;
        this.name = name;
        this.type = type;
        this.length = length;
        this.weight = weight;
        this.waterType = waterType;
        this.origin = origin;
    }

    public void getFishInfo() {
        System.out.println("Fish ID: " + fishId);
        System.out.println("Name: " + name);
        System.out.println("Type: " + type);
        System.out.println("Length: " + length + " cm");
        System.out.println("Weight: " + weight + " kg");
        System.out.println("Water Type: " + waterType);
        System.out.println("Origin: " + origin);
    }
}
