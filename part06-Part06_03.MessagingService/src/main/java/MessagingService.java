/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author scott
 */

import java.util.ArrayList;

public class MessagingService {
    private ArrayList<Message> messageList;
    
    public MessagingService() {
        this.messageList = new ArrayList<>();
    }
    
    public void add(Message message) {
        
        int messageLength = message.getContent().length();
        
        if(messageLength <= 280) {
            messageList.add(message);
            return;
        }
        
        return;
    }
    
    public ArrayList<Message> getMessages() {
        return this.messageList;
    }
        
    
}
