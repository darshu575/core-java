 class Marble {
    int marbleId;
    String color;
    String material;
    double diameter; 
    double weight; 
    String finishType;
    String origin;

    
    Marble() {
        System.out.println("Marble constructor is invoked");
    }


    Marble(int marbleId, String color, String material, double diameter, double weight, String finishType, String origin) {
        System.out.println("Marble constructor is invoked");
        this.marbleId = marbleId;
        this.color = color;
        this.material = material;
        this.diameter = diameter;
        this.weight = weight;
        this.finishType = finishType;
        this.origin = origin;
    }

    public void getMarbleInfo() {
        System.out.println("Marble ID: " + marbleId);
        System.out.println("Color: " + color);
        System.out.println("Material: " + material);
        System.out.println("Diameter: " + diameter + " cm");
        System.out.println("Weight: " + weight + " g");
        System.out.println("Finish Type: " + finishType);
        System.out.println("Origin: " + origin);
    }
}
