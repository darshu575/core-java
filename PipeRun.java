class PipeRunner {
    public static void main(String[] args) {
        System.out.println("Main Started");

        Pipe pipe1 = new Pipe(1, "PVC", "Water", 3.0, 10.0, "AquaFlow");
        pipe1.getPipeInfo();
        System.out.println();

        Pipe pipe2 = new Pipe(2, "Steel", "Gas", 6.5, 15.5, "MetalCore");
        pipe2.getPipeInfo();
        System.out.println();

        Pipe pipe3 = new Pipe(3, "Copper", "Heating", 4.2, 8.0, "HeatLine");
        pipe3.getPipeInfo();
        System.out.println();

        Pipe pipe4 = new Pipe(4, "Plastic", "Drainage", 5.0, 12.0, "DrainTech");
        pipe4.getPipeInfo();
        System.out.println();

        Pipe pipe5 = new Pipe(5, "Concrete", "Sewer", 8.0, 20.0, "CementWorks");
        pipe5.getPipeInfo();
        System.out.println();

        Pipe pipe6 = new Pipe(6, "HDPE", "Water", 4.5, 9.0, "PolyPipe Inc.");
        pipe6.getPipeInfo();
        System.out.println();

        Pipe pipe7 = new Pipe(7, "Cast Iron", "Gas", 7.0, 18.0, "IronFoundry Ltd.");
        pipe7.getPipeInfo();
        System.out.println();

        Pipe pipe8 = new Pipe(8, "Stainless Steel", "Industrial", 6.0, 14.0, "SteelMasters");
        pipe8.getPipeInfo();
        System.out.println();

        Pipe pipe9 = new Pipe(9, "Aluminum", "HVAC", 3.5, 11.0, "AirFlow Co.");
        pipe9.getPipeInfo();
        System.out.println();

        Pipe pipe10 = new Pipe(10, "Fiberglass", "Chemical", 5.5, 13.0, "FiberPipe Corp.");
        pipe10.getPipeInfo();
        System.out.println();

        System.out.println("Main Ended");
    }
}
