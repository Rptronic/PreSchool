/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Frames;

import java.util.Arrays;
import javax.swing.JOptionPane;

/**
 *
 * @author JAVA PRO
 */
public class mobileValidation {

    public String mobileno(String mobilenox) {
String test="";
        if (mobilenox.length() == 10) {

            String mobileprovider = mobilenox.substring(0, 3);

            String mobilepro[] = {"071", "077", "076", "070", "072", "078", "074", "075"};
            Arrays.parallelSort(mobilepro);
            int index = Arrays.binarySearch(mobilepro, mobileprovider);
            System.out.println(index);
            if (index < 0) {
                JOptionPane.showMessageDialog(null, "Pleae Check your Mobile Number", "Service Provider Error", JOptionPane.ERROR_MESSAGE); //Set Message
                 test = "ok";
            } else {
                System.out.println("X found in the array");
                test = "no";
            }

        } else {
            JOptionPane.showMessageDialog(null, "Pleae Check your Mobile Number", "Number Mismatch error", JOptionPane.ERROR_MESSAGE); //Set Message
        }

        return test;
    }
}
