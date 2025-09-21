package duliente_nacario_olea_q1;
import java.util.Random;
import java.util.Scanner;
import java.util.Stack;

class Participant {
    private String id;
    private String name;
    private float registration_fee;
    
    Participant(String name, float registration_fee, float id) {
        this.id = "P-" + id;
        this.name = name;
        this.registration_fee = registration_fee;
    }
    
    Participant(String name, float registration_fee) {
        Random rand = new Random();
        this.id = "P-" + String.format("%04d", rand.nextInt(10000));
        this.name = name;
        this.registration_fee = registration_fee;
    }
    
    public String getId() { return id; }
    public String getName() { return name; }
    public float getFeePaid() { return registration_fee; }
    
    @Override
    public String toString() {
        return id + " | " + name + " | " + registration_fee;
    }
}

class Queue {
    private Participant[] queue;
    private int front, rear, SIZE, CAPACITY;
    
    public Queue(int capacity) {
        this.CAPACITY = capacity;
        queue = new Participant[capacity];
        front = 0;
        rear  = -1;
        SIZE  = 0;
    }
    
    public void enQueue(Participant participant) {
        if(isFull()) return;
        rear = (rear + 1) % CAPACITY;
        queue[rear] = participant;
        SIZE++;
        System.out.println("Added to queue: Print Job for " + participant.getId());
    }
    
    public Participant deQueue() {
        if(isEmpty()) return null;
        Participant served = queue[front];
        front = (front + 1) % CAPACITY;
        SIZE--;
        return served;
    }
    
    public void sort(SORT_TYPE type) {
        if(isEmpty()) return;
        Participant[] sortList = new Participant[SIZE];
        //  copying queue list to a new temporary list.
        for(int i = 0; i < SIZE; i++) {
            int position = (front + i) % CAPACITY;
            sortList[i] = queue[position];
        }
        //  selection sort for both alphabetical and numerical (registration fee).
        int minStringIndex;
        for(int i = 0; i < sortList.length - 1; i++) {
            minStringIndex = i;
            for(int j = i + 1; j < sortList.length; j++) {
                if(type == SORT_TYPE.ALPHABETICAL) {
                    if(sortList[j].getName().compareTo(sortList[minStringIndex].getName()) < 0) minStringIndex = j;
                } else if(type == SORT_TYPE.NUMERICAL) {
                    if(sortList[j].getFeePaid() < sortList[minStringIndex].getFeePaid()) minStringIndex = j;
                }
            }
            //  swapping operation.
            Participant temp = sortList[i];
            sortList[i] = sortList[minStringIndex];
            sortList[minStringIndex] = temp;
        }
        //  displaying the sorted queue list.
        int count = 0;
        if(type == SORT_TYPE.ALPHABETICAL) System.out.println("--- Sorted by Name ---");
        else if(type == SORT_TYPE.NUMERICAL) System.out.println("--- Sorted by Fees ---");
        // layout: ID | Name | Fee
        while(count < sortList.length) System.out.println(sortList[count++]);
    }
    
    public void display() {
        if(isEmpty()) return;
        System.out.print("Queue now: [");
        for(int i = 0; i < SIZE; i++) {
            int position = (front + i) % CAPACITY;
            System.out.print(queue[position].getId());
            if (i < SIZE - 1) System.out.print(", ");
        }
        System.out.println("]");
    }
    
    public boolean remove(Participant p) {
        if(isEmpty()) return false;
        int removeIndex = -1;
        for(int i = 0; i < SIZE; i++) {
            int position = (front + i) % CAPACITY;
            if(queue[position].equals(p)) {
                removeIndex = position;
                break;
            }
        }
        if(removeIndex == -1) return false;
        for(int i = removeIndex; i != rear; i = (i + 1) % CAPACITY) {
            int nextPosition = (i + 1) % CAPACITY;
            queue[i] = queue[nextPosition];
        }
        queue[rear] = null;
        rear = (rear - 1 + CAPACITY) % CAPACITY;
        SIZE--;
        return true;
    }
    
    public boolean isEmpty() { return SIZE == 0; }
    public boolean isFull() { return SIZE == CAPACITY; }
}

public class Duliente_Nacario_Olea_Q1 {
    
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Queue queue = new Queue(10);
        Stack<Participant> recentlyAdded = new Stack<>();
        MENU option;
        do {
            System.out.println("""
                               === EVENT REGISTRATION SYSTEM ===
                               [1] Add Participant
                               [2] Sort Participants
                               [3] Manage Print Jobs
                               [4] Undo Last Participant (Stack)
                               [5] Display All
                               [6] Exit""");
            option = validateOption(scan, 1, 6, MENU::fromInt);
            
            switch(option) {
                case ADD_PARTICIPANT -> {
                    //  module 2: enqueue algorithm for user-inputed objects.
                    System.out.print("Enter Participant Name: ");
                    String name = scan.nextLine();
                    System.out.print("Enter Registration Fee Paid: ");
                    float registration_fee = scan.nextFloat();
                    Participant participant = new Participant(name, registration_fee);
                    queue.enQueue(participant);
                    //  module 3: stacking to track added objects.
                    recentlyAdded.push(participant);
                    System.out.println("Pushed to Stack:" + participant.getName());
                    System.out.print("Current Stack: [");
                    for(int i = 0; i < recentlyAdded.size(); i++) {
                        System.out.print(recentlyAdded.get(i).getName());
                        if(i < recentlyAdded.size() - 1) System.out.print(", ");
                    }
                    System.out.println("]\n");
                }
                case SORT_PARTICIPANTS -> {
                    //  module 1: user-dependent sorting options.
                    System.out.println("""
                                       === Sort by ===
                                       [1] Alphabetical
                                       [2] Registration Fee""");
                    SORT_TYPE sortType = validateOption(scan, 1, 2, SORT_TYPE::fromInt);
                    queue.sort(sortType);
                    System.out.println("");
                }
                case MANAGE_PRINT_JOB -> {
                    //  module 2: dequeue algorithm.
                    Participant managed = queue.deQueue();
                    if(managed != null) System.out.println("Processing: Print Job for " + managed.getId() + '\n');
                }
                case UNDO_LAST_PARTICIPANT -> {
                    //  module 3: stack undo feature and removes recently added object.
                    if(recentlyAdded.empty()) {
                        System.out.println("Nothing to undo. Stack is empty.");
                    } else {
                        Participant removed = recentlyAdded.pop();
                        boolean removedFromQueue = queue.remove(removed);
                        System.out.println("Undo Action: Removed " + removed.getName() +
                                (removedFromQueue ? " (also from queue)" : ""));
                    }
                    //  showing the current state of the stack.
                    System.out.print("Current Stack: [");
                    for(int i = 0; i < recentlyAdded.size(); i++) {
                        System.out.print(recentlyAdded.get(i).getName());
                        if(i < recentlyAdded.size() - 1) System.out.print(", ");
                    }
                    System.out.println("]\n");
                }
                case DISPLAY_ALL -> {
                    System.out.println("=== Displaying Current Lists ===");
                    //  displaying queue.
                    queue.display();
                    //  displaying stack.
                    System.out.print("Current Stack: [");
                    for(int i = 0; i < recentlyAdded.size(); i++) {
                        System.out.print(recentlyAdded.get(i).getName());
                        if(i < recentlyAdded.size() - 1) System.out.print(", ");
                    }
                    System.out.println("]\n");
                }
                case EXIT -> System.out.println("=== Exiting System... ===");
            }
        } while(option != MENU.EXIT);
    }
    
    public static <T extends Enum<T>> T validateOption(
        Scanner scan, int MIN, int MAX, java.util.function.Function<Integer, T> mapper) {
    
        T option = null;
        do {
            System.out.print("Choose action (" + MIN + "-" + MAX + "): ");
            int action = scan.nextInt();
            scan.nextLine();
            System.out.println("");
            
            if(action < MIN || action > MAX) System.out.println("Invalid option! Try again.\n");
            else option = mapper.apply(action);
            
        } while(option == null);

        return option;
    }
}

enum MENU {
    ADD_PARTICIPANT(1),
    SORT_PARTICIPANTS(2),
    MANAGE_PRINT_JOB(3),
    UNDO_LAST_PARTICIPANT(4),
    DISPLAY_ALL(5),
    EXIT(6);
    
    private final int value;
    
    MENU(int value) { this.value = value; }
    
    public int getValue() { return value; }
    
    public static MENU fromInt(int value) {
        for(MENU option : MENU.values()) {
            if(option.getValue() == value) return option;
        }
        return null;
    }
}

enum SORT_TYPE {
    ALPHABETICAL(1),
    NUMERICAL(2);

    private final int value;

    SORT_TYPE(int value) { this.value = value; }
    public int getValue() { return value; }

    public static SORT_TYPE fromInt(int value) {
        for (SORT_TYPE type : SORT_TYPE.values()) {
            if (type.getValue() == value) return type;
        }
        return null;
    }
}