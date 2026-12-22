package com.nightshade.casino.banking.controller.user;

import com.nightshade.casino.banking.model.user.User;
import com.nightshade.casino.banking.service.user.IUserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class UserControllerTests {
    private static final String PATH = "/casino/bank/api/user";
    private final IUserService service = mock(IUserService.class);
    private final MockMvc mvc = MockMvcBuilders.standaloneSetup(new UserController(service)).build();

    @Test
    void createsUserAndReturnsGeneratedId() throws Exception {
        User saved = mock(User.class);
        when(saved.getUserId()).thenReturn(42L);
        when(saved.getFirstName()).thenReturn("Ada");
        when(saved.getLastName()).thenReturn("Lovelace");
        when(service.createUser("Ada", "Lovelace")).thenReturn(saved);

        mvc.perform(post(PATH).contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"firstName":"Ada","lastName":"Lovelace"}
                        """))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.userId").value(42))
            .andExpect(jsonPath("$.firstName").value("Ada"))
            .andExpect(jsonPath("$.lastName").value("Lovelace"));
    }

    @ParameterizedTest
    @ValueSource(strings = {
        "", "{", "{}", "{\"lastName\":\"Lovelace\"}", "{\"firstName\":\"Ada\"}",
        "{\"firstName\":\"   \",\"lastName\":\"Lovelace\"}",
        "{\"firstName\":\"Ada\",\"lastName\":\"\"}",
        "{\"firstName\":\"Ada\",\"lastName\":null}"
    })
    void rejectsInvalidBodyBeforeCallingService(String body) throws Exception {
        mvc.perform(post(PATH).contentType(MediaType.APPLICATION_JSON).content(body))
            .andExpect(status().isBadRequest());

        verifyNoInteractions(service);
    }
}
