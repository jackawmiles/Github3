import java.util.Scanner;

public class PhonebookMain {
    public static void main(String[] args) {
        PhonebookManager phonebook = new PhonebookManager();
        Scanner sc = new Scanner(System.in);
        
        while (true) {
            System.out.println("\n--- Phonebook Menu ---");
            System.out.println("1. Add entry to beginning");
            System.out.println("2. Add entry to end");
            System.out.println("3. Add entry to middle");
            System.out.println("4. Modify entry");
            System.out.println("5. Delete entry");
            System.out.println("6. Search by index");
            System.out.println("7. Search by field");
            System.out.println("8. Print phonebook");
            System.out.println("9. Exit");
            System.out.print("Choose option: ");
            
            // Output can be hard to see, must scroll up in terminal.

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline
            
            switch (choice) {
                case 1:
                case 2:
                case 3:
                    System.out.print("First name: ");
                    String fn = sc.nextLine();
                    System.out.print("Last name: ");
                    String ln = sc.nextLine();
                    System.out.print("Street address: ");
                    String addr = sc.nextLine();
                    System.out.print("City: ");
                    String city = sc.nextLine();
                    System.out.print("Zip code: ");
                    String zip = sc.nextLine();
                    System.out.print("Phone number: ");
                    String phone = sc.nextLine();
                    
                    if (choice == 1) {
                        phonebook.addToBeginning(fn, ln, addr, city, zip, phone);
                    } else if (choice == 2) {
                        phonebook.addToEnd(fn, ln, addr, city, zip, phone);
                    } else {
                        System.out.print("Index position: ");
                        int idx = sc.nextInt();
                        phonebook.addToMiddle(fn, ln, addr, city, zip, phone, idx);
                    }
                    System.out.println("Entry added successfully.");
                    break;
                    
                case 4:
                    System.out.print("Index to modify: ");
                    int modIdx = sc.nextInt();
                    sc.nextLine();
                    System.out.print("First name: ");
                    fn = sc.nextLine();
                    System.out.print("Last name: ");
                    ln = sc.nextLine();
                    System.out.print("Street address: ");
                    addr = sc.nextLine();
                    System.out.print("City: ");
                    city = sc.nextLine();
                    System.out.print("Zip code: ");
                    zip = sc.nextLine();
                    System.out.print("Phone number: ");
                    phone = sc.nextLine();
                    phonebook.modify(modIdx, fn, ln, addr, city, zip, phone);
                    break;
                    
                case 5:
                    System.out.print("Index to delete: ");
                    int delIdx = sc.nextInt();
                    phonebook.delete(delIdx);
                    break;
                    
                case 6:
                    System.out.print("Index to search: ");
                    int searchIdx = sc.nextInt();
                    phonebook.searchByIndex(searchIdx);
                    break;
                    
                case 7:
                    System.out.print("Field (firstName/lastName/city/zipCode/phoneNumber): ");
                    String field = sc.nextLine();
                    System.out.print("Value: ");
                    String value = sc.nextLine();
                    phonebook.searchByField(field, value);
                    break;
                    
                case 8:
                    phonebook.printList();
                    break;
                    
                case 9:
                    System.out.println("Goodbye!");
                    sc.close();
                    return;
                    
                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}