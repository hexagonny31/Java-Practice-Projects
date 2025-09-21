package duliente_nacario_olea_lab4;
import java.util.Scanner;

class Customer {
    private String name;
    private String transactionType;
    private int ticketNumber;
    
    public Customer(String name, String transactionType, int ticketNumber) {
        this.name = name;
        this.transactionType = transactionType;
        this.ticketNumber = ticketNumber;
    }
    
    public String toString() {
        return "[" + ticketNumber + "] " + name + " - " + transactionType;
    }
}

class Queue {
    private Customer[] queue;
    private int front, rear, SIZE, capacity;
    
    public Queue(int capacity) {
        this.capacity = capacity;
        queue = new Customer[capacity];
        front = 0;
        rear  = -1;
        SIZE  = 0;
    }
    
    public boolean isEmpty() { return SIZE == 0; }
    
    public boolean isFull() { return SIZE == capacity; }
    
    public void enQueue(Customer customer) {
        if(isFull()) return;
        rear = (rear + 1) % capacity;
        queue[rear] = customer;
        SIZE++;
        System.out.println("Customer added successfully! Ticket Number: " + customer.toString().split("]")[0].replace("[", ""));
    }
    
    public Customer deQueue() {
        if(isEmpty()) return null;
        Customer served = queue[front];
        front = (front + 1) % capacity;
        SIZE--;
        return served;
    }
    
    public Customer peek() {
        if(isEmpty()) return null;
        return queue[front];
    }
    
    public void display() {
        if(isEmpty()) return;
        for(int i = 0; i < SIZE; i++) {
            int index = (front + i) % capacity;
            System.out.println(queue[index]);
        }
    }
}    

enum menuOption {
    ADD_CUSTOMER(1),
    SERVE_CUSTOMER(2),
    VIEW_NEXT_CUSTOMER(3),
    DISPLAY_QUEUE(4),
    EXIT(5);
    
    private final int value;
    
    menuOption(int value) { this.value = value; }
    
    public int getValue() { return value; }
    
    public static menuOption fromInt(int value) {
        for(menuOption option : menuOption.values()) {
            if(option.getValue() == value) return option;
        }
        return null;
    }
}

public class Duliente_Nacario_Olea_Lab4 {
    
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Queue queue = new Queue(5);
        int ticketNumber = 1;
        menuOption option;
        do {
            System.out.println("=== Queue Management System ===");
            System.out.println("1. Add Customer");
            System.out.println("2. Serve Customer");
            System.out.println("3. View Next Customer");
            System.out.println("4. Display Queue");
            System.out.print("Choose an option: ");
            int action = scan.nextInt();
            scan.nextLine();
            option = menuOption.fromInt(action);
            
            if(option == null) {
                System.out.println("Invalid option! Try again.\n");
                continue;
            }
            
            switch(option) {
                case ADD_CUSTOMER -> {
                    System.out.print("Enter Customer Name: ");
                    String name = scan.nextLine();
                    System.out.print("Enter Transaction Type: ");
                    String transaction = scan.nextLine();
                    Customer customer = new Customer(name, transaction, ticketNumber++);
                    queue.enQueue(customer);
                }
                case SERVE_CUSTOMER -> {
                    Customer served = queue.deQueue();
                    if(served != null) {
                        System.out.println("Serving: " + served);
                        System.out.println(served.toString().split("]")[1].trim().split(" - ")[0] + " has been removed from the queue.");
                    }
                }
                case VIEW_NEXT_CUSTOMER -> {
                    Customer next = queue.peek();
                    if(next != null) {
                        System.out.println("Next Customer: " + next);
                    }
                }
                case DISPLAY_QUEUE -> queue.display();
                case EXIT -> System.out.println("Exiting system.");
            }
            System.out.println("");
        } while (option != menuOption.EXIT);
        
        scan.close();
    }
}
