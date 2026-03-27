package model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class ModelMappingSmokeTest {

    @Test
    void teacherHoldsAddressReference() {
        Address address = new Address("27th street", "NYC", "NY", 11103);
        Teacher teacher = new Teacher("1000", "MHaseeb");

        teacher.setAddress(address);

        assertSame(address, teacher.getAddress());
        assertEquals("MHaseeb", teacher.getTeacherName());
    }
}

