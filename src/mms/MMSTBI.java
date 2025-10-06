package mms;

import java.util.List;
import java.util.Scanner;

public class MMSTBI {
    private MemberManager manager;
    private Scanner scanner;

    public MMSTBI() {
        manager = new MemberManager();
        scanner = new Scanner(System.in);
    }

    public void run() {
        while (true) {
            System.out.println("\n--- Member Management System (TBI) ---");
            System.out.println("1. Add Member");
            System.out.println("2. Delete Member");
            System.out.println("3. Search Member by ID");
            System.out.println("4. Search Member by Name");
            System.out.println("5. List All Members");
            System.out.println("6. Sort Members by Name");
            System.out.println("7. Sort Members by ID");
            System.out.println("8. Sort Members by Fee");
            System.out.println("9. Exit");
            System.out.print("Choose option: ");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1: addMember(); break;
                case 2: deleteMember(); break;
                case 3: searchById(); break;
                case 4: searchByName(); break;
                case 5: listMembers(); break;
                case 6: manager.sortByName(); listMembers(); break;
                case 7: manager.sortById(); listMembers(); break;
                case 8: manager.sortByFee(); listMembers(); break;
                case 9: System.out.println("Exiting..."); return;
                default: System.out.println("Invalid option.");
            }
        }
    }

    private void addMember() {
        System.out.print("ID: "); String id = scanner.nextLine();
        System.out.print("Name: "); String name = scanner.nextLine();
        System.out.print("Email: "); String email = scanner.nextLine();
        System.out.print("Phone: "); String phone = scanner.nextLine();
        System.out.print("Fitness Goal: "); String goal = scanner.nextLine();
        System.out.print("Achieved Goal (true/false): "); boolean achieved = Boolean.parseBoolean(scanner.nextLine());
        System.out.print("Monthly Fee: "); double fee = Double.parseDouble(scanner.nextLine());
        manager.addMember(new Member(id, name, email, phone, goal, achieved, fee));
        System.out.println("Member added.");
    }

    private void deleteMember() {
        System.out.print("Enter ID to delete: ");
        String id = scanner.nextLine();
        if (manager.deleteMember(id)) {
            System.out.println("Member deleted.");
        } else {
            System.out.println("Member not found.");
        }
    }

    private void searchById() {
        System.out.print("Enter ID to search: ");
        String id = scanner.nextLine();
        Member m = manager.searchById(id);
        if (m != null) System.out.println(m);
        else System.out.println("Member not found.");
    }

    private void searchByName() {
        System.out.print("Enter name to search: ");
        String name = scanner.nextLine();
        List<Member> found = manager.searchByName(name);
        if (found.isEmpty()) System.out.println("No members found.");
        else found.forEach(System.out::println);
    }

    private void listMembers() {
        List<Member> all = manager.getMembers();
        if (all.isEmpty()) System.out.println("No members.");
        else all.forEach(System.out::println);
    }
}
