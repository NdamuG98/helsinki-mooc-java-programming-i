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

public class Room {
    // list of persons as an instance variable
    private ArrayList<Person> persons;
    
    // parameterless constructor
    public Room() {
        this.persons = new ArrayList<>();
    }
    
    // methods
    // add a persion passed as a parameter to the list
    public void add(Person person) {
        this.persons.add(person);
    }
     
    // check if the room is empty or not
    public boolean isEmpty() {
        return this.persons.isEmpty();
    }
    
    // getPersons to return a list of the persons in the room
    public ArrayList<Person> getPersons() {
        return this.persons;
    }
    
    public Person shortest() {
        if (this.persons.isEmpty()) {
            return null;
        }
        
        Person shortestPerson = this.persons.get(0);
        
        for(Person person: this.persons) {
            if(person.getHeight() < shortestPerson.getHeight()) {
                shortestPerson = person;
            }
        }
        
        return shortestPerson;
    }
    
    public Person take() {
        if(this.persons.isEmpty()) {
            return null;
        }
        
        Person shortestPerson = this.shortest();
        this.persons.remove(shortestPerson);
        return shortestPerson;
    }
    
    
}
