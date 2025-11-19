class PhonebookManager {
    private ListNode head;
    private int size;
    
    public PhonebookManager() {
        head = null;
        size = 0;
    }
    
    public void addToBeginning(String firstName, String lastName, String streetAddress,
                               String city, String zipCode, String phoneNumber) {
        ListNode newNode = new ListNode(firstName, lastName, streetAddress, city, zipCode, phoneNumber);
        newNode.next = head;
        head = newNode;
        size++;
    }
    
    public void addToEnd(String firstName, String lastName, String streetAddress,
                         String city, String zipCode, String phoneNumber) {
        ListNode newNode = new ListNode(firstName, lastName, streetAddress, city, zipCode, phoneNumber);
        if (head == null) {
            head = newNode;
        } else {
            ListNode current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
    }
    
    public void addToMiddle(String firstName, String lastName, String streetAddress,
                            String city, String zipCode, String phoneNumber, int index) {
        if (index <= 0) {
            addToBeginning(firstName, lastName, streetAddress, city, zipCode, phoneNumber);
            return;
        }
        if (index >= size) {
            addToEnd(firstName, lastName, streetAddress, city, zipCode, phoneNumber);
            return;
        }
        
        ListNode newNode = new ListNode(firstName, lastName, streetAddress, city, zipCode, phoneNumber);
        ListNode current = head;
        for (int i = 0; i < index - 1; i++) {
            current = current.next;
        }
        newNode.next = current.next;
        current.next = newNode;
        size++;
    }
    
    public void modify(int index, String firstName, String lastName, String streetAddress,
                       String city, String zipCode, String phoneNumber) {
        ListNode node = getNodeAtIndex(index);
        if (node != null) {
            node.firstName = firstName;
            node.lastName = lastName;
            node.streetAddress = streetAddress;
            node.city = city;
            node.zipCode = zipCode;
            node.phoneNumber = phoneNumber;
            System.out.println("Entry modified successfully.");
        } else {
            System.out.println("Invalid index.");
        }
    }
    
    public void delete(int index) {
        if (head == null || index < 0 || index >= size) {
            System.out.println("Invalid index.");
            return;
        }
        
        if (index == 0) {
            head = head.next;
        } else {
            ListNode current = head;
            for (int i = 0; i < index - 1; i++) {
                current = current.next;
            }
            current.next = current.next.next;
        }
        size--;
        System.out.println("Entry deleted successfully.");
    }
    
    public void searchByIndex(int index) {
        ListNode node = getNodeAtIndex(index);
        if (node != null) {
            System.out.println("Entry at index " + index + ": " + node);
        } else {
            System.out.println("Invalid index.");
        }
    }
    
    public void searchByField(String field, String value) {
        ListNode current = head;
        int index = 0;
        boolean found = false;
        
        while (current != null) {
            boolean match = false;
            switch (field.toLowerCase()) {
                case "firstname": match = current.firstName.equalsIgnoreCase(value); break;
                case "lastname": match = current.lastName.equalsIgnoreCase(value); break;
                case "city": match = current.city.equalsIgnoreCase(value); break;
                case "zipcode": match = current.zipCode.equalsIgnoreCase(value); break;
                case "phonenumber": match = current.phoneNumber.equalsIgnoreCase(value); break;
            }
            
            if (match) {
                System.out.println("Index " + index + ": " + current);
                found = true;
            }
            current = current.next;
            index++;
        }
        
        if (!found) {
            System.out.println("No entries found matching " + field + " = " + value);
        }
    }
    
    public void printList() {
        if (head == null) {
            System.out.println("Phonebook is empty.");
            return;
        }
        
        System.out.println("\n========== PHONEBOOK ==========");
        ListNode current = head;
        int index = 0;
        while (current != null) {
            System.out.println(index + ". " + current);
            current = current.next;
            index++;
        }
        System.out.println("================================\n");
    }
    
    private ListNode getNodeAtIndex(int index) {
        if (index < 0 || index >= size) {
            return null;
        }
        ListNode current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current;
    }
}
