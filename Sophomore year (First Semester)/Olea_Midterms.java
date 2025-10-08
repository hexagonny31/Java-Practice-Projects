package olea_midterms;
import java.util.Scanner;
import java.util.Stack;

class Student {
    private String id;
    private String name;
    private float  grade;
    
    Student(String name, float grade, int id) {
        this.id    = "S-" + id;
        this.name  = name;
        this.grade = grade;
    }
    
    public float getGrade() { return grade; }
    public String getName() { return name; }
    public String getID()   { return id; }
    
    @Override
    public String toString() {
        return id + " | " + name + " | " + grade; 
    }
}

class Queue {
    private Student[] queue;
    private int front, rear, SIZE, CAPACITY;
    
    public Queue(int capacity) {
        this.CAPACITY = capacity;
        queue = new Student[capacity];
        front = 0;
        rear  = -1;
        SIZE  = 0;
    }
    
    public void enQueue(Student student) {
        if(isFull()) {
            System.out.println("The queue is full. Canceling enqueque.");
            return;
        }
        rear = (rear + 1) % CAPACITY;
        queue[rear] = student;
        SIZE++;
        System.out.println("Added to Queue: ID Verification - " + student.getID() + " (" + student.getName() + ")");
    }
    
    public Student deQueue() {
        if(isEmpty()) {
            System.out.println("The queue is empty. Returning null...");
            return null;
        }
        Student served = queue[front];
        front = (front + 1) % CAPACITY;
        SIZE--;
        return served;
    }
    
    public void display() {
        if(isEmpty()) {
            System.out.println("The queue is empty. Canceling operation...");
            return;
        }
        System.out.print("Current Queue: [");
        for(int i = 0; i < SIZE; i++) {
            int position = (front + i) % CAPACITY;
            System.out.print(queue[position].getID());
            if(i < SIZE - 1) System.out.print(", ");
        }
        System.out.println("]");
    }
    
    public boolean remove(Student student) {
        if(isEmpty()) {
            System.out.println("The queue is empty. Returning false...");
            return false;
        }
        int removeIndex = -1;
        for(int i = 0; i < SIZE; i++) {
            int position = (front + i) % CAPACITY;
            if(queue[position].equals(student)) {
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
    
    public void sort(SORT_TYPE type) {
        if(isEmpty()) {
            System.out.println("The queue is empty. Canceling operation...");
            return;
        }
        Student[] sortList = new Student[SIZE];
        for(int i = 0; i < SIZE; i++) {
            int position = (front + i) % CAPACITY;
            sortList[i] = queue[position];
        }

        int length = sortList.length;
        if(type == SORT_TYPE.NUMERICAL) { //  bubble
            for(int i = 0; i < length - 1; i++) {
                for(int j = 0; j < length - i - 1; ++j) {
                    if(sortList[j].getGrade() < sortList[j + 1].getGrade()) {
                        Student temp = sortList[j];
                        sortList[j] = sortList[j + 1];
                        sortList[j + 1] = temp;
                    }
                }
            }
        } else if(type == SORT_TYPE.ALPHABETICAL) { //  selection
            int minStringIndex;
            for(int i = 0; i < length - 1; i++) {
                minStringIndex = i;
                for(int j = i + 1; j < length; j++) {
                    if(sortList[j].getName().compareTo(sortList[minStringIndex].getName()) < 0) minStringIndex = j;
                }
                Student temp = sortList[i];
                sortList[i] = sortList[minStringIndex];
                sortList[minStringIndex] = temp;
            }
        }
        int count = 0;
        if(type == SORT_TYPE.NUMERICAL)         System.out.println("--- Sorted by Grade ---");
        else if(type == SORT_TYPE.ALPHABETICAL) System.out.println("--- Sorted by Name ---");
        while(count < length) System.out.println(sortList[count++]);
    }
    
    public boolean isEmpty() { return SIZE == 0; }
    public boolean isFull() { return SIZE == CAPACITY; }
}

public class Olea_Midterms {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Queue queue = new Queue(10);
        Stack<Student> recentlyAdded = new Stack<>();
        int currentID = 1000;
        MENU option;
        do {
            System.out.println("""
                               === STUDENT MANAGEMENT SYSTEM ===
                               [1] Register Student
                               [2] Sort Students
                               [3] ID Verification Queue
                               [4] Undo Registration (Stack)
                               [5] Display All Students
                               [6] Exit""");
            option = validateOption(scan, 1, 6, MENU::fromInt);
            
            switch(option) {
                case REGISTER_STUDENT -> {
                    System.out.print("Enter Student Name: ");
                    String name = scan.nextLine();
                    System.out.print("Enter Average Grade: ");
                    float grade = scan.nextFloat();
                    Student student = new Student(name, grade, currentID++);
                    queue.enQueue(student);
                    recentlyAdded.push(student);
                    System.out.println("Pushed: " + student.getName());
                    System.out.print("Current Stack: [");
                    for(int i = 0; i < recentlyAdded.size(); i++) {
                        System.out.print(recentlyAdded.get(i).getName());
                        if(i < recentlyAdded.size() - 1) System.out.print(", ");
                    }
                    System.out.println("]\n");
                }
                case SORT_STUDENTS -> {
                    System.out.println("""
                                       === Sort by ===
                                       [1] Name (A - Z)
                                       [2] Grade (Ascending)""");
                    SORT_TYPE sortType = validateOption(scan, 1 ,2, SORT_TYPE::fromInt);
                    queue.sort(sortType);
                    System.out.println("");
                }
                case VERIFY_STUDENT -> {
                    Student verified = queue.deQueue();
                    if(verified != null) System.out.println("Processing Verification: " + verified.getID() + " (" + verified.getName() + ")");
                }
                case UNDO_REGISTRATION -> {
                    if(recentlyAdded.empty()) {
                        System.out.println("Nothing to undo. Stack is empty.");
                    } else {
                        Student removed = recentlyAdded.pop();
                        boolean removedFromQueue = queue.remove(removed);
                        System.out.println("Undo Action: Removed " + removed.getName() +
                                (removedFromQueue ? " (also from queue)" : ""));
                    }
                    System.out.print("Current Stack: [");
                    for(int i = 0; i < recentlyAdded.size(); i++) {
                        System.out.print(recentlyAdded.get(i).getName());
                        if(i < recentlyAdded.size() - 1) System.out.print(", ");
                    }
                    System.out.println("]\n");
                }
                case DISPLAY_ALL -> {
                    System.out.println("=== Displaying All Students ===");
                    // queue
                    queue.display();
                    // stack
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
    REGISTER_STUDENT(1),
    SORT_STUDENTS(2),
    VERIFY_STUDENT(3),
    UNDO_REGISTRATION(4),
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