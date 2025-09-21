package duliente_nacario_olea_lab5b;

import java.util.Scanner;

class Customer {
    private String name;
    private CUSTOMER_TYPE status;
    private String ticket_number;
    
    public Customer(String name, CUSTOMER_TYPE status, int ticket_number) {
        this.name = name;
        this.status = status;
        this.ticket_number = (status == CUSTOMER_TYPE.VIP ? "VIP-" : "T-") + ticket_number;
    }
    
    public CUSTOMER_TYPE getStatus() { return status; }
    
    @Override
    public String toString() {
        return ticket_number + " - " + name;
    }
}

class Queue {
    private Customer[] queue;
    private int front, rear, SIZE, CAPACITY;
    
    public Queue(int capacity) {
        this.CAPACITY = capacity;
        queue = new Customer[capacity];
        front = -1;
        rear  = -1; 
        SIZE  = 0;
    }
    
    public int getCapacity() { return CAPACITY; }
    
    public void enQueue(Customer customer) {
        if(isFull()) return;
        
        int position = -1;
        if(customer.getStatus() == CUSTOMER_TYPE.VIP) {
            System.out.println("Added to FRONT.\n");
            if(isEmpty()) position = front = rear = 0;
            else position = front = (front - 1 + CAPACITY) % CAPACITY;
        } else if(customer.getStatus() == CUSTOMER_TYPE.NON_VIP) {
            System.out.println("Added to REAR.\n");
            if(isEmpty()) position = front = rear = 0;
            else position = rear = (rear + 1) % CAPACITY;
        }
        queue[position] = customer;
        SIZE++;
    }
    
    public Customer deQueue(CUSTOMER_TYPE type) {
        if(isEmpty()) return null;
        Customer resolved = null;
        
        if(front == rear) {
            resolved = queue[front];
            front = rear = -1;
            SIZE = 0;
            return resolved;
        }
        
        if(type == CUSTOMER_TYPE.VIP) {
            resolved = queue[front];
            front = (front + 1) % CAPACITY;
        } else if(type == CUSTOMER_TYPE.NON_VIP) {
            resolved = queue[rear];
            rear = (rear - 1 + CAPACITY) % CAPACITY;
        }
        SIZE--;
        return resolved;
    }
    
    public void display() {
        if(isEmpty()) return;
        for(int i = 0; i < SIZE; i++) {
            int position = (front + i) % CAPACITY;
            System.out.print("[" + queue[position] + "] ");
        }
        System.out.println('\n');
    }
    
    public boolean isEmpty() { return SIZE == 0; }
    public boolean isFull() { return SIZE == CAPACITY; }
}

public class Duliente_Nacario_Olea_Lab5b {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Queue queue = new Queue(5);
        String name;
        int ticket_number = 1001;
        int vip_ticket_number = 101;
        
        int action;
        do {
            System.out.println("""
                               ===TICKETING SYSTEM===
                               Enter max queue size: """ + queue.getCapacity()
                               + "\n\n[1] Add Rear\n"
                               + "[2] Add Front(VIP)\n"
                               + "[3] Remove Front\n"
                               + "[4] Remove Rear\n"
                               + "[5] Display\n"
                               + "[6] Exit\n");
            System.out.print("Choose: ");
            action = scan.nextInt();
            scan.nextLine();
            
            switch(action) {
                case 1 -> {
                    System.out.print("T-" + ticket_number + " | Customer: ");
                    name = scan.nextLine();
                    queue.enQueue(new Customer(name, CUSTOMER_TYPE.NON_VIP, ticket_number));
                    ticket_number++;
                }
                case 2 -> {
                    System.out.print("VIP-" + vip_ticket_number + " | Customer: ");
                    name = scan.nextLine();
                    queue.enQueue(new Customer(name, CUSTOMER_TYPE.VIP, vip_ticket_number));
                    vip_ticket_number++;
                }
                case 3 -> {
                    Customer vip_resolved = queue.deQueue(CUSTOMER_TYPE.VIP);
                    if(vip_resolved != null) System.out.println("Resolved FRONT: " + vip_resolved + '\n');
                }
                case 4 -> {
                    Customer resolved = queue.deQueue(CUSTOMER_TYPE.NON_VIP);
                    if(resolved != null)System.out.println("Resolved REAR: " + resolved + '\n');
                }
                case 5 -> queue.display();
                case 6 -> System.out.println("Exiting system");
                default -> System.out.println("Invalid option! Try again.\n");
            }
        } while(action != 6);
    }
    
}

enum CUSTOMER_TYPE {
    NON_VIP(1),
    VIP(2);

    private final int value;

    CUSTOMER_TYPE(int value) { this.value = value; }
    public int getValue() { return value; }

    public static CUSTOMER_TYPE fromInt(int value) {
        for (CUSTOMER_TYPE type : CUSTOMER_TYPE.values()) {
            if (type.getValue() == value) return type;
        }
        return null;
    }
}
