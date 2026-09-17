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
public class WeddingUI {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        //q5.2
        VenueManager vArr = new VenueManager ("weddings.txt");
        //q 5.3
     //   System.out.println("Weddings\n=======\n" + vArr.listallWeddings());
        System.out.println("Weddings\n=======\n" + vArr.processBookings());
        
        //q 6.2
      //  System.out.println("Calender \n========\n" + vArr.displayCalender(7));
    }
    
}
