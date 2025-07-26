 class Network {
       
	   Network(){
	   
	   System.out.println("Network  constractor is invoked");
	   }
     Network(int networkId, String networkName, String networkType, int numberOfNodes, String protocol, double bandwidth, String paymentMode) {
        System.out.println("Network  constractor is invoked");
	   this.networkId = networkId;
		
        this.networkName = networkName;
        this.networkType = networkType;
        this.numberOfNodes = numberOfNodes;
        this.protocol = protocol;
        this.bandwidth = bandwidth;
        this.paymentMode = paymentMode;
    }
	int networkId;
    String networkName;
    String networkType;
    int numberOfNodes;
    String protocol;
    double bandwidth;
    String paymentMode;

    public void getNetworkInfo() {
        System.out.println("Network ID: " + networkId);
        System.out.println("Network Name: " + networkName);
        System.out.println("Network Type: " + networkType);
        System.out.println("Number of Nodes: " + numberOfNodes);
        System.out.println("Protocol: " + protocol);
        System.out.println("Bandwidth: " + bandwidth + " Mbps");
        System.out.println("Payment Mode: " + paymentMode);
    }
}
