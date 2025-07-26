class Flower {

    Flower() {
        System.out.println("Flower constructor is invoked");
    }

    Flower(int flowerId, String name, String color, String fragrance, boolean isMedicinal, String origin) {
        System.out.println("Flower constructor is invoked");
        this.flowerId = flowerId;
        this.name = name;
        this.color = color;
        this.fragrance = fragrance;
        this.isMedicinal = isMedicinal;
        this.origin = origin;
    }

    int flowerId;
    String name;
    String color;
    String fragrance;
    boolean isMedicinal;
    String origin;

    public void getFlowerInfo() {
        System.out.println("Flower ID: " + flowerId);
        System.out.println("Name: " + name);
        System.out.println("Color: " + color);
        System.out.println("Fragrance: " + fragrance);
        System.out.println("Medicinal: " + isMedicinal);
        System.out.println("Origin: " + origin);
    }
}
