/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package final2016;

/**
 *
 * @author Contributor
 */
public class Weddings {
     private String  bride , groom ,weddingdate , venue;
      private int guest;

    public Weddings(String ibride, String igroom, String iweddingdate, String ivenue, int iguest) {
        this.bride = bride;
        this.groom = groom;
        this.weddingdate = weddingdate;
        this.venue = venue;
        this.guest = guest;
    }

    public String getWeddingdate() {
        return weddingdate;
    }

    public String getVenue() {
        return venue;
    }

    public int getGuest() {
        return guest;
    }
      
    public boolean equals (String inday, String invenue){
        if (inday.equals(getWeddingdate())&& invenue.equals(venue)) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public String toString() {
        return "Weddings{" + " " + bride + "& groom \t\t" + groom + ", guests " + guest + '}';
    }
      
    
}

