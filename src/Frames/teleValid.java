package Frames;

import javax.swing.JTextField;
import net.sf.jcarrierpigeon.WindowPosition;
import net.sf.jtelegraph.Telegraph;
import net.sf.jtelegraph.TelegraphQueue;
import net.sf.jtelegraph.TelegraphType;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
/**
 *
 * @author JAVA PRO
 */
public class teleValid {

    public String teleMsg(String Msg, boolean state) {

       
        if (state) {
            Telegraph tele = new Telegraph("System notification", Msg, TelegraphType.DOCUMENT_WARNING, WindowPosition.BOTTOMRIGHT, 2000);
            TelegraphQueue q = new TelegraphQueue();
            q.add(tele);
        } else {
            Telegraph tele = new Telegraph("System notification", Msg, TelegraphType.NOTIFICATION_DONE, WindowPosition.BOTTOMRIGHT, 2000);
            TelegraphQueue q = new TelegraphQueue();
            q.add(tele);
            
        }

        return Msg;
    }

}
