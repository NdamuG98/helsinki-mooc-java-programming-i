/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author scott
 */
public class Timer {
    
    
    private ClockHand hundredthSecond; //= new ClockHand(100);
    private ClockHand second;    //      = new ClockHand(60);
    
    public Timer() {
        this.hundredthSecond = new ClockHand(100);
        this.second = new ClockHand(60);
    }
    
    public void advance() {
        this.hundredthSecond.advance();
        if (this.hundredthSecond.value() == 0) {
            this.second.advance();
        }
    }
    
    public String toString() {
        return this.second + ":" + this.hundredthSecond;
    }
}