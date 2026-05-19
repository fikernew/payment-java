
import java.util.Scanner;

public class PayrollSystem {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        
        Manager man = new Manager("Abebe Balcha", 101, 8000.0, "Sales", 1500.0);
        Manager man2 = new Manager("Mulugeta Tadesse", 104, 7500.0, "HR", 1200.0);
        Developer dev1 = new Developer("Sara Kebede", 102, 6000.0, 1200.0);
        Developer dev2 = new Developer("Dawit Isaac", 103, 5500.0, 900.0);

        System.out.println("---Corporate Payroll Search System---");
        System.out.println("1.Manager");
        System.out.println("2.Developer");
        System.out.print("Enter Employee ID to fetch details: ");
        int searchId = input.nextInt();
        if(searchId == 1){
            System.out.println();
            System.out.println("...Manager names...");
        
            System.out.println("1. Ababe Balcha");
            System.out.println("2. Mulugeta Tadesse");
            System.out.print("Enter your choice:");
            int name = input.nextInt();
            if(name == 1){
                System.out.println();
                System.out.println("== Employee details for Ababe Balcha ==");
            System.out.print("enter employee id:");
            int id = input.nextInt();
            if(id == 101){
                System.out.println();
                man.displayID();
            }else{
                System.out.println("Invalid Employee ID for Ababe Balcha");
            }
        }else if(name == 2){
            System.out.println();
            System.out.println("== Employee details for Mulugeta Tadesse ==");
            System.out.println();
            System.out.print("enter employee id:");
            int id2 = input.nextInt();
            if(id2 == 104){
                System.out.println();
                man2.displayID();
                }else{
                    System.out.println("Invalid Employee ID for Mulugeta Tadesse");
                }

        }

    }else if(searchId == 2){
        System.out.println();
        System.out.println("Developer names");
        System.out.println("1. Sara Kebede");
        System.out.println("2. Dawit Isaac");
        System.out.print("Enter your choice:");
        int name = input.nextInt();
        if(name == 1){
            System.out.println();
            System.out.println("== Employee details for Sara Kebede ==");
            System.out.println();
            System.out.print("enter employee id:");
            int id = input.nextInt();
            if(id == 102){
                System.out.println();
                dev1.displayID();
            }else{
                System.out.println("Invalid Employee ID for Sara Kebede");
        } 
    } else if(name == 2){
        System.out.println();
    System.out.println("== Employee details for Dawit Isaac ==");
    System.out.println();
    System.out.print("enter employee id:");
    int id2 = input.nextInt();
    if(id2 == 103){
        System.out.println();
        dev2.displayID();
        }else{
            System.out.println("Invalid Employee ID for Dawit Isaac");
        }
}
    }else{
    System.out.println("Invalid choice. Please select a valid employee type.");
}
        input.close();
    }
}

