class Pipe {
 
 
  Pipe(){
      System.out.println("Pipe constructor is invoked");
  }
  Pipe(int pipeId, String material, String type, double length, double diameter, String manufacturer) {
        System.out.println("Pipe constructor is invoked");
        this.pipeId = pipeId;
        this.material = material;
        this.type = type;
        this.length = length;
        this.diameter = diameter;
        this.manufacturer = manufacturer;
    }

    int pipeId;
    String material;
    String type;
    double length;
    double diameter;
    String manufacturer;

    

    void getPipeInfo() {
        System.out.println("Pipe ID: " + pipeId);
        System.out.println("Material: " + material);
        System.out.println("Type: " + type);
        System.out.println("Length: " + length + " meters");
        System.out.println("Diameter: " + diameter + " cm");
        System.out.println("Manufacturer: " + manufacturer);
    }
}
