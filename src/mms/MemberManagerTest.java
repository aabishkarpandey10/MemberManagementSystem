package mms;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
//import java.util.*;

public class MemberManagerTest {
    private MemberManager manager;

    @BeforeEach
    public void setUp() {
        manager = new MemberManager();
        manager.getMembers().clear(); // Clear for test isolation
    }

    @Test
    public void testAddMember() {
        Member m = new Member("1", "Alice", "a@b.com", "123", "Lose Weight", true, 50.0);
        manager.addMember(m);
        assertEquals(1, manager.getMembers().size());
        assertEquals("Alice", manager.getMembers().get(0).getName());
    }

    @Test
    public void testDeleteMember() {
        Member m = new Member("2", "Bob", "b@b.com", "456", "Gain Muscle", false, 60.0);
        manager.addMember(m);
        assertTrue(manager.deleteMember("2"));
        assertEquals(0, manager.getMembers().size());
    }

    @Test
    public void testSearchById() {
        Member m = new Member("3", "Carol", "c@b.com", "789", "Stay Fit", true, 70.0);
        manager.addMember(m);
        assertNotNull(manager.searchById("3"));
        assertNull(manager.searchById("999"));
    }

    @Test
    public void testSortByName() {
        manager.addMember(new Member("4", "Zed", "z@b.com", "000", "Goal", false, 80.0));
        manager.addMember(new Member("5", "Ann", "a@b.com", "111", "Goal", true, 90.0));
        manager.sortByName();
        assertEquals("Ann", manager.getMembers().get(0).getName());
    }
}
