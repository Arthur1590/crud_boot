package web;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import web.model.User;
import web.repository.UserRepository;

import static org.hamcrest.Matchers.containsString;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class CrudApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @BeforeEach
    void clearUsers() {
        userRepository.deleteAll();
    }

    @Test
    void showsUsers() throws Exception {
        userRepository.save(new User("Иван", "Петров", "ivan@example.com"));

        mockMvc.perform(get("/users"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Петров")));
    }

    @Test
    void createsUser() throws Exception {
        mockMvc.perform(post("/users/save")
                        .param("id", "")
                        .param("name", "Иван")
                        .param("lastName", "Петров")
                        .param("email", "ivan@example.com"))
                .andExpect(redirectedUrl("/users"));

        assertEquals("Иван", userRepository.findAll().get(0).getName());
    }

    @Test
    void rejectsInvalidUser() throws Exception {
        mockMvc.perform(post("/users/save")
                        .param("name", "")
                        .param("lastName", "Петров")
                        .param("email", "not-an-email"))
                .andExpect(status().isOk())
                .andExpect(model().attributeHasFieldErrors("user", "name", "email"));

        assertEquals(0, userRepository.count());
    }

    @Test
    void updatesUser() throws Exception {
        Long id = userRepository.save(new User("Иван", "Петров", "ivan@example.com")).getId();

        mockMvc.perform(get("/users/edit").param("id", id.toString()))
                .andExpect(content().string(containsString("Изменить пользователя")));
        mockMvc.perform(post("/users/save")
                        .param("id", id.toString())
                        .param("name", "Пётр")
                        .param("lastName", "Петров")
                        .param("email", "petr@example.com"))
                .andExpect(redirectedUrl("/users"));

        assertEquals(1, userRepository.count());
        assertEquals("Пётр", userRepository.findById(id).orElseThrow().getName());
    }

    @Test
    void deletesUser() throws Exception {
        Long id = userRepository.save(new User("Иван", "Петров", "ivan@example.com")).getId();

        mockMvc.perform(post("/users/delete").param("id", id.toString()))
                .andExpect(redirectedUrl("/users"));

        assertEquals(0, userRepository.count());
    }

    @Test
    void ignoresMissingUser() throws Exception {
        mockMvc.perform(get("/users/edit").param("id", "999999"))
                .andExpect(redirectedUrl("/users"));
        mockMvc.perform(post("/users/delete").param("id", "999999"))
                .andExpect(redirectedUrl("/users"));
        mockMvc.perform(post("/users/save")
                        .param("id", "999999")
                        .param("name", "Иван")
                        .param("lastName", "Петров")
                        .param("email", "ivan@example.com"))
                .andExpect(redirectedUrl("/users"));

        assertEquals(0, userRepository.count());
    }
}
