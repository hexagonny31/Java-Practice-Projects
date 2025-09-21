package olea_lab3;

import java.util.Stack;

class Creature {
    //  attributes for the creature.
    String name;
    int power_level;
    
    //  constructor for "Creature" class.
    Creature(String name, int power_level) {
        this.name = name;
        this.power_level = power_level;
        System.out.println("Creature created!");
    }
}

public class Olea_Lab3 {
    public static void main(String[] args) {
        //  a stack of creature objects.
        Stack<Creature> stackOfCreatures = new Stack<>();
        //  arrays for names and power levels.
        int[] power_levels = {95, 88, 78, 92, 85};
        String[] names = {"Dragon", "Griffin", "Unicorn", "Pheonix", "Centaur"};
        //  constant value for the max size of objects.
        final int MAX_SIZE = Math.min(names.length, power_levels.length);
        
        //  pushing all creatures to the stack by using for loop.
        for(int i = 0; i < MAX_SIZE; i++) {
            stackOfCreatures.push(new Creature(names[i], power_levels[i]));
        }
        
        //  popping all creatures until the stack is empty.
        while(!stackOfCreatures.empty()) {
            Creature c = stackOfCreatures.pop();
            System.out.println("Popped: " + c.name + " - " + c.power_level);
            
            //  notifies if the stack is now empty.
            if(stackOfCreatures.empty()) {
                System.out.println("The stack is now empty.");
            }
        }
    }
}