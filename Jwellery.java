class Jwellery {

    int jwelleryId;
    String type;
    String material;
    double weight;
    double price;
    String designName;
    String origin;

    Jwellery() {
        System.out.println("Jwellery constructor is invoked");
    }

    Jwellery(int jwelleryId, String type, String material, double weight, double price, String designName, String origin) {
        System.out.println("Jwellery constructor is invoked");
        this.jwelleryId = jwelleryId;
        this.type = type;
        this.material = material;
        this.weight = weight;
        this.price = price;
        this.designName = designName;
        this.origin = origin;
    }

    public void getJwelleryInfo() {
        System.out.println("Jwellery ID: " + jwelleryId);
        System.out.println("Type: " + type);
        System.out.println("Material: " + material);
        System.out.println("Weight: " + weight + "g");
        System.out.println("Price: ₹" + price);
        System.out.println("Design Name: " + designName);
        System.out.println("Origin: " + origin);
    }
}
