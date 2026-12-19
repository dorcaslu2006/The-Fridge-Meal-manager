package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

public class TestFamily {
    private Family family;
    private Member john;
    private Member anne;
    private List<Member> familyMembers;

    @BeforeEach
    void runBefore() {
        family = new Family();
        john = new Member("John");
        anne = new Member("Anne");
        familyMembers = family.getFamilyMembers();
    }

    @Test
    void testConstructor() {
        assertEquals(0, familyMembers.size());
    }

    @Test
    void testAddFamilyMembers() {
        family.addFamilyMembers(john);
        assertEquals(1, familyMembers.size());
        assertEquals(john, familyMembers.get(0));
        family.addFamilyMembers(anne);
        assertEquals(2, familyMembers.size());
        assertEquals(john, familyMembers.get(0));
        assertEquals(anne, familyMembers.get(1));
        family.addFamilyMembers(john);
        assertEquals(2, familyMembers.size());
        assertEquals(john, familyMembers.get(0));
        assertEquals(anne, familyMembers.get(1));
    }
}
