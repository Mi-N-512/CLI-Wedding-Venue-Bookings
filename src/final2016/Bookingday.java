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
public class Bookingday {
    //q 3.1
    //q 3.2
    private String  bookingdate;
    private Weddings garden;
    private Weddings lake;

    public Bookingday(String ibookingdate, Weddings igardern, Weddings ilake) {
        this.bookingdate = bookingdate;
        this.garden = garden;
        this.lake = lake;
    }
    
    //q 3.4
    public String getoverbooked(){
        String rstring = "";
        if (garden != null && garden.getGuest() >130) {
            rstring = "GArden is overbooked by " + (garden.getGuest()-130) + " guests \n";
        } 
        
          if (lake != null && lake.getGuest() >160) {
            rstring = rstring + " lake is over booked by " + (lake.getGuest()-160) + " guests \n";
        } 
        
        return rstring;
    }
    public String toString(){
        String rstring = bookingdate;
        if (garden != null) {
            rstring = rstring + "\n" + " Garden booked";
        }
        if (lake != null) {
             rstring = rstring + "\n" + " lake booked";
        }
        if (lake != null && garden != null) {
             rstring = rstring + "\n" + " Garden and lake empty ";
        } 
        return rstring + "\n" +getoverbooked();
    }
}
