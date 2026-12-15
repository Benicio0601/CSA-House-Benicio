public class House
{
    //create 4 instance variables (one String, one boolean, two integers)
    private String address;
    private boolean forSale;
    private int bedrooms, squareFootage; 
    //create a default constructor
    public House() {
        this.address = "800 Worlds Fair Park Dr, Knoxville, TN 37902";
        this.forSale = false;
        this.bedrooms = 30;
        this.squareFootage = 50000;
    }
    //create a constructor
    public House(String address, boolean forSale, int bedrooms, int squareFootage) {
        this.address = address;
        this.forSale = forSale;
        this.bedrooms = bedrooms;
        this.squareFootage = squareFootage;
    }
    //create 4 accessors/"Getters"
    public String getAddress() {
        return address;
    }
    
    public boolean getSale() {
        return forSale;
    }

    public int getBedrooms() {
        return bedrooms;
    }

    public int getFootage() {
        return squareFootage;
    }

    //create 4 mutators/"Setters"
    public void setAddress(String input) {
        address = input;
    }
    
    public void setSale(boolean input) {
        forSale = input;
    }

    public void setBedrooms(int input) {
        bedrooms = input;
    }

    public void setFootage(int input) {
        squareFootage = input;
    }
    //create a toString method
    public String toString() {
        if (forSale) return "The house at address "+address+" has "+bedrooms+" bedroom(s) and has a footage of "+squareFootage+" ft squared, and is for sale.";
        return "The house at address "+address+" has "+bedrooms+" bedroom(s) and has a footage of "+squareFootage+" ft squared, and isn't for sale.";
    }
    //create a .equals method
    public boolean equals(House cHouse) {
        return address.equals(cHouse.getAddress()) && forSale == cHouse.getSale() && bedrooms == cHouse.getBedrooms() && squareFootage == cHouse.getFootage(); //change
    }

    /*create a method that prints the showing schedule
    * by asking the user for a showing start time, showing
    * end time, and how long each showing will last. Return the
    * number of possible showings during that time frame.
    */
    public int printShowingSchedule(int startHour, int endHour, int showingMinutes) {
        if (endHour<startHour) endHour+=12;
        int showings = ((endHour-startHour)*60)/showingMinutes;
        for(int i = 1; i <= showings; i++) {
            int startMin = ((i-1)*showingMinutes)+startHour*60;
            String startText = startMin/60 + ":", endText = (startMin+showingMinutes)/60 + ":";
            if(startMin%60<10) startText += 0;
            if((startMin+showingMinutes)%60<10) endText += 0;
            startText += startMin%60;
            endText   += (startMin+showingMinutes)%60;
            System.out.println("Showing #"+i+" from "+startText+" to "+endText+".");
        }
        return showings;
    }
}