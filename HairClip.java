class HairClip {

    int clipId;
    String brand;
    String color;
    String material;
    double length;
    double price;
    String type;

    HairClip() {
        System.out.println("HairClip constructor is invoked");
    }

    HairClip(int clipId, String brand, String color, String material, double length, double price, String type) {
        System.out.println("HairClip constructor is invoked");
        this.clipId = clipId;
        this.brand = brand;
        this.color = color;
        this.material = material;
        this.length = length;
        this.price = price;
        this.type = type;
    }

    public void getHairClipInfo() {
        System.out.println("Clip ID: " + clipId);
        System.out.println("Brand: " + brand);
        System.out.println("Color: " + color);
        System.out.println("Material: " + material);
        System.out.println("Length: " + length + " cm");
        System.out.println("Price: ₹" + price);
        System.out.println("Type: " + type);
    }
}
