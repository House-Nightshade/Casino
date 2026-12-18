package com.nightshade.casino.banking.service.user;

import com.nightshade.casino.banking.model.user.User;
import com.nightshade.casino.banking.repository.user.UserRepository;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserServiceTests {
    @Test
    void savesNewUserAndReturnsRepositoryResult() {
        UserRepository repository = mock(UserRepository.class);
        User persisted = mock(User.class);
        when(repository.save(any(User.class))).thenReturn(persisted);

        User result = new UserService(repository).createUser("Ada", "Lovelace");

        ArgumentCaptor<User> captor = ArgumentCaptor.forClass(User.class);
        verify(repository).save(captor.capture());
        User submitted = captor.getValue();
        assertNull(submitted.getUserId());
        assertEquals("Ada", submitted.getFirstName());
        assertEquals("Lovelace", submitted.getLastName());
        assertSame(persisted, result);
    }
}
