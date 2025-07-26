class NetworkRun {
    public static void main(String[] args) {
        System.out.println("Main Started");

        Network network1 = new Network(1, "Local Area Network", "Wired", 10, "TCP/IP", 100.0, "Credit Card");
        network1.getNetworkInfo();
        System.out.println();

        Network network2 = new Network(2, "Wide Area Network", "Wireless", 25, "UDP", 250.0, "Debit Card");
        network2.getNetworkInfo();
        System.out.println();

        Network network3 = new Network(3, "Metropolitan Area Network", "Wired", 50, "TCP/IP", 500.0, "Net Banking");
        network3.getNetworkInfo();
        System.out.println();

        Network network4 = new Network(4, "Personal Area Network", "Wireless", 100, "Bluetooth", 10.0, "UPI");
        network4.getNetworkInfo();
        System.out.println();

        Network network5 = new Network(5, "Campus Area Network", "Wired", 5, "Ethernet", 1000.0, "Cash");
        network5.getNetworkInfo();
        System.out.println();

        Network network6 = new Network(6, "Enterprise Network", "Wired", 15, "TCP/IP", 2000.0, "Credit Card");
        network6.getNetworkInfo();
        System.out.println();

        Network network7 = new Network(7, "Virtual Private Network", "Wireless", 30, "IPSec", 300.0, "Debit Card");
        network7.getNetworkInfo();
        System.out.println();

        Network network8 = new Network(8, "Storage Area Network", "Wired", 60, "Fibre Channel", 4000.0, "Net Banking");
        network8.getNetworkInfo();
        System.out.println();

        Network network9 = new Network(9, "Home Network", "Wireless", 20, "Wi-Fi", 150.0, "UPI");
        network9.getNetworkInfo();
        System.out.println();

        Network network10 = new Network(10, "Guest Network", "Wireless", 8, "Wi-Fi", 50.0, "Cash");
        network10.getNetworkInfo();
        System.out.println();

        Network network11 = new Network(11, "IoT Network", "Wireless", 12, "MQTT", 20.0, "Credit Card");
        network11.getNetworkInfo();
        System.out.println();

        Network network12 = new Network(12, "Data Center Network", "Wired", 40, "Ethernet", 10000.0, "Debit Card");
        network12.getNetworkInfo();
        System.out.println();

        Network network13 = new Network(13, "Cloud Network", "Wireless", 18, "HTTP", 500.0, "Net Banking");
        network13.getNetworkInfo();
        System.out.println();

        Network network14 = new Network(14, "Mesh Network", "Wireless", 22, "Zigbee", 25.0, "UPI");
        network14.getNetworkInfo();
        System.out.println();

        Network network15 = new Network(15, "Sensor Network", "Wireless", 35, "LoRaWAN", 5.0, "Cash");
        network15.getNetworkInfo();
        System.out.println();

        Network network16 = new Network(16, "Satellite Network", "Wireless", 28, "Satellite", 100.0, "Credit Card");
        network16.getNetworkInfo();
        System.out.println();

        Network network17 = new Network(17, "Backbone Network", "Wired", 45, "TCP/IP", 20000.0, "Debit Card");
        network17.getNetworkInfo();
        System.out.println();

        Network network18 = new Network(18, "Public Network", "Wireless", 55, "Wi-Fi", 300.0, "Net Banking");
        network18.getNetworkInfo();
        System.out.println();

        Network network19 = new Network(19, "Private Network", "Wired", 65, "Ethernet", 1500.0, "UPI");
        network19.getNetworkInfo();
        System.out.println();

        Network network20 = new Network(20, "Hybrid Network", "Wired/Wireless", 80, "TCP/IP", 5000.0, "Cash");
        network20.getNetworkInfo();
        System.out.println();

        System.out.println("Main Ended");
    }
}
