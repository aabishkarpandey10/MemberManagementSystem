// Update member details by ID
package mms;

import java.io.*;
import java.util.*;

public class MemberManager {
    private List<Member> members;
    private final String fileName = "members.dat";

    public MemberManager() {
        members = new ArrayList<>();
        loadMembers();
    }

    public void addMember(Member m) {
        members.add(m);
        saveMembers();
    }

    public boolean deleteMember(String id) {
        Iterator<Member> it = members.iterator();
        while (it.hasNext()) {
            if (it.next().getId().equals(id)) {
                it.remove();
                saveMembers();
                return true;
            }
        }
        return false;
    }

    public Member searchById(String id) {
        for (Member m : members) {
            if (m.getId().equals(id))
                return m;
        }
        return null;
    }

    public List<Member> searchByName(String name) {
        List<Member> result = new ArrayList<>();
        for (Member m : members) {
            if (m.getName().toLowerCase().contains(name.toLowerCase())) {
                result.add(m);
            }
        }
        return result;
    }

    public List<Member> getMembers() {
        return members;
    }

    public void sortByName() {
        members.sort(Comparator.comparing(Member::getName));
    }

    public void sortById() {
        members.sort(Comparator.comparing(Member::getId));
    }

    public void sortByFee() {
        members.sort(Comparator.comparingDouble(Member::getMonthlyFee));
    }

    public void saveMembers() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(members);
        } catch (IOException e) {
            System.err.println("Error saving members: " + e.getMessage());
        }
    }

    public void loadMembers() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
            members = (List<Member>) ois.readObject();
        } catch (Exception e) {
            members = new ArrayList<>();
        }
    }

    // Update member details by ID
    public boolean updateMember(String id, Member updated) {
        for (int i = 0; i < members.size(); i++) {
            if (members.get(i).getId().equals(id)) {
                members.set(i, updated);
                saveMembers();
                return true;
            }
        }
        return false;
    }
}
