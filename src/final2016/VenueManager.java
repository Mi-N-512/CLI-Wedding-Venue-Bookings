/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package final2016;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.Scanner;

/**
 *
 * @author Contributor
 */
public class VenueManager {

    //q 4.2
    private Weddings[] weddings = new Weddings[50];
    private Bookingday[] bookings = new Bookingday[50];

    //q 4.3
    public VenueManager(String inFilename) {
        try {
            Scanner inFile = new Scanner(new FileReader(inFilename));
            for (int loop = 0; loop < 50; loop++) {
                String line = inFile.nextLine();
                Scanner scanTokens = new Scanner(line).useDelimiter("#");

                weddings[loop] = new Weddings (scanTokens.next(), scanTokens.next(), scanTokens.next() , scanTokens.next() ,scanTokens.nextInt() );
            }
        } catch (FileNotFoundException fne) {
            System.out.println("FIle not found");
        }
    }

    public Weddings getweddingonday(String inDay, String inVenue) {
        Weddings rwedding = null;

        for (int loop = 0; loop < weddings.length; loop++) {
            if (weddings[loop].equals(inDay, inVenue)) {
                rwedding = weddings[loop];
            }
        }
        return rwedding;
    }
    
    
    //q4.6
    public String processBookings(){
        String rstring = "";
        for (int loop = 0; loop < 30; loop++) {
            String bdate = "";
            int day = loop +1;
            if (day < 10) {
                bdate = "2016-11-0" + day;
            } else {
                bdate = "2016-11-" + day;
            }
            Weddings garden = getweddingonday(bdate , "Garden");
              Weddings lake = getweddingonday(bdate , "Lake");
              
              bookings[loop] = new Bookingday(bdate , garden ,lake);
              rstring = rstring + bookings[loop] + "\n";
        }
        return rstring;
    }
    
    
    
}
