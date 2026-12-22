package com.nightshade.casino.banking.model.user;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class UserTests {
    @Test
    void createsUserWithValidNames() {
        User user = new User("Ada", "Lovelace");

        assertNull(user.getUserId());
        assertEquals("Ada", user.getFirstName());
        assertEquals("Lovelace", user.getLastName());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "\t\n"})
    void rejectsInvalidFirstName(String firstName) {
        assertThrows(IllegalArgumentException.class, () -> new User(firstName, "Lovelace"));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "\t\n"})
    void rejectsInvalidLastName(String lastName) {
        assertThrows(IllegalArgumentException.class, () -> new User("Ada", lastName));
    }
}
