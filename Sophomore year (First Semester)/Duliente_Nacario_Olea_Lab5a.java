package duliente_nacario_olea_lab5a;

import java.util.Scanner;

class Customer {
    private String job_id;
    private String name;
    
    Customer(String name, String id) {
        this.job_id = id;
        this.name = name;
    }
    
    public String getJobID() { return job_id; }
    public String getName() { return name; }
}

class Queue {
    private Customer[] queue;
    private int front, rear, SIZE, CAPACITY;
    
    public Queue(int capacity) {
        this.CAPACITY = capacity;
        queue = new Customer[capacity];
        front = 0;
        rear  = -1;
        SIZE  = 0;
    }
    
    public int getCapacity() { return CAPACITY; }
    
    public void enQueue(Customer customer) {
        if(isFull()) return;
        rear = (rear + 1) % CAPACITY;
        queue[rear] = customer;
        SIZE++;
        System.out.println("Job added.");
    }
    
    public Customer deQueue() {
        if(isEmpty()) return null;
        Customer served = queue[front];
        front = (front + 1) % CAPACITY;
        SIZE--;
        return served;
    }
    
    public void display() {
        if(isEmpty()) return;
        System.out.print("Queue now: ");
        for(int i = 0; i < SIZE; i++) {
            int position = (front + i) % CAPACITY;
            System.out.print("[" + queue[position].getJobID() + " - " + queue[position].getName() + "] ");
        }
        System.out.println('\n');
    }
    
    public boolean isEmpty() { return SIZE == 0; }
    public boolean isFull() { return SIZE == CAPACITY; }
}

public class Duliente_Nacario_Olea_Lab5a {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Queue queue = new Queue(5);
        int action;
        
        do {
            System.out.println("""
                               === PRINT JOB QUEUE ===
                               Enter max queue size: """ + queue.getCapacity()
                               + "\n\n[1]Add Print Job [2]Process Job [3]Display [4]Exit");
            System.out.print("Choose: ");
            action = scan.nextInt();
            scan.nextLine();
            System.out.println("");
            
            switch(action) {
                case 1 -> {
                    System.out.print("Document: ");
                    String id = scan.nextLine();
                    System.out.print("Owner: ");
                    String name = scan.nextLine();
                    Customer customer = new Customer(name, id);
                    queue.enQueue(customer);
                    System.out.println("");
                }
                case 2 -> {
                    Customer processing = queue.deQueue();
                    if(processing != null) System.out.println("Processing: " + processing + "\n");
                }
                case 3 -> queue.display();
                case 4 -> System.out.println("Exiting system.");
                default -> System.out.println("Invalid option! Try again.\n");
            }
        } while(action != 4);
    }
}
