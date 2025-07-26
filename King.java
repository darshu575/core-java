class King {


    King() {
        System.out.println("King constructor is invoked");
    }

    King(int kingId, String name, String kingdom, int reignStartYear, int reignEndYear, String notableAchievement, String successor) {
        System.out.println("King constructor is invoked");
        this.kingId = kingId;
        this.name = name;
        this.kingdom = kingdom;
        this.reignStartYear = reignStartYear;
        this.reignEndYear = reignEndYear;
        this.notableAchievement = notableAchievement;
        this.successor = successor;
    }
 int kingId;
    String name;
    String kingdom;
    int reignStartYear;
    int reignEndYear;
    String notableAchievement;
    String successor;
    public void getKingInfo() {
        System.out.println("King ID: " + kingId);
        System.out.println("Name: " + name);
        System.out.println("Kingdom: " + kingdom);
        System.out.println("Reign: " + reignStartYear + " to " + reignEndYear);
        System.out.println("Notable Achievement: " + notableAchievement);
        System.out.println("Successor: " + successor);
    }
}
