package edu3431.matiukhin.softwaresecurity1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers.springSecurity;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import static org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers.springSecurity;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

@SpringBootTest
@ExtendWith(SpringExtension.class)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class AccessTests {

    @Autowired
    private WebApplicationContext webApplicationContext;

    private MockMvc mockMvc;


    @BeforeEach
    void beforeAll() {
        this.mockMvc = MockMvcBuilders
                .webAppContextSetup(webApplicationContext)
                .apply(springSecurity())
                .build();
    }










    // ============================================================
    // 1) POST /create_prouduct (ADMIN, SUPERUSER)
    // ============================================================
    @Test
    @WithMockUser(username = "admin", password = "admin", roles = {"ADMIN"} )
    void createProduct_admin_ok() throws Exception {
        mockMvc.perform(post("/api/v1/products/create_prouduct")
                        .contentType("application/json")
                        .content("{\"name\":\"test\",\"price\":10}"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(username = "user", password = "user", roles = {"USER"})
    void createProduct_user_forbidden() throws Exception {
        mockMvc.perform(post("/api/v1/products/create_prouduct")
                        .contentType("application/json")
                        .content("{\"name\":\"test\",\"price\":10}"))
                .andExpect(status().isForbidden());
    }

    // ============================================================
    // 2) PUT /update_product (ADMIN, SUPERUSER)
    // ============================================================
    @Test
    @WithMockUser(username = "superuser", password = "superuser", roles = {"SUPERUSER"})
    void updateProduct_superuser_ok() throws Exception {
        mockMvc.perform(put("/api/v1/products/update_product")
                        .contentType("application/json")
                        .content("{\"id\":\"1\",\"name\":\"new\"}"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(username = "user", password = "user", roles = {"USER"})
    void updateProduct_user_forbidden() throws Exception {
        mockMvc.perform(put("/api/v1/products/update_product")
                        .contentType("application/json")
                        .content("{\"id\":\"1\",\"name\":\"new\"}"))
                .andExpect(status().isForbidden());
    }


    // 3) DELETE /delte_product/{id} (SUPERUSER)

    @Test
    @WithMockUser(username = "superuser", password = "superuser", roles = {"SUPERUSER"})
    void deleteProduct_superuser_ok() throws Exception {
        mockMvc.perform(delete("/api/v1/products/delte_product/1"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(username = "admin", password = "admin", roles = {"ADMIN"} )
    void deleteProduct_admin_forbidden() throws Exception {
        mockMvc.perform(delete("/api/v1/products/delte_product/1"))
                .andExpect(status().isForbidden());
    }


    // 4) GET /hello/user (USER)

    @Test
    @WithMockUser(username = "user", password = "user", roles = {"USER"})
    void helloUser_user_ok() throws Exception {
        mockMvc.perform(get("/api/v1/products/hello/user"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(username = "admin", password = "admin", roles = {"ADMIN"} )
    void helloUser_admin_forbidden() throws Exception {
        mockMvc.perform(get("/api/v1/products/hello/user"))
                .andExpect(status().isForbidden());
    }


    // 5) GET /hello/admin (ADMIN)
    @Test
    @WithMockUser(username = "admin", password = "admin", roles = {"ADMIN"} )
    void helloAdmin_admin_ok() throws Exception {
        mockMvc.perform(get("/api/v1/products/hello/admin"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(username = "user", password = "user", roles = {"USER"})
    void helloAdmin_user_forbidden() throws Exception {
        mockMvc.perform(get("/api/v1/products/hello/admin"))
                .andExpect(status().isForbidden());
    }


    // 6) GET /hello/superuser (SUPERUSER)
    @Test
    @WithMockUser(username = "superuser", password = "superuser", roles = {"SUPERUSER"})
    void helloSuperuser_ok() throws Exception {
        mockMvc.perform(get("/api/v1/products/hello/superuser"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(username = "admin", password = "admin", roles = {"ADMIN"} )
    void helloSuperuser_admin_forbidden() throws Exception {
        mockMvc.perform(get("/api/v1/products/hello/superuser"))
                .andExpect(status().isForbidden());
    }


    // 7) POST /users/{id}/role (ADMIN, SUPERUSER)
    @Test
    @WithMockUser(username = "admin", password = "admin", roles = {"ADMIN"} )
    void assignRole_admin_ok() throws Exception {
        mockMvc.perform(post("/api/v1/products/users/10/role")
                        .param("role", "USER"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(username = "user", password = "user", roles = {"USER"})
    void assignRole_user_forbidden() throws Exception {
        mockMvc.perform(post("/api/v1/products/users/10/role")
                        .param("role", "USER"))
                .andExpect(status().isForbidden());
    }


    // 8) PUT /superuser/users/{id}/block (SUPERUSER)
     @Test
    @WithMockUser(username = "superuser", password = "superuser", roles = {"SUPERUSER"})
    void blockUser_superuser_ok() throws Exception {
        mockMvc.perform(put("/api/v1/products/superuser/users/5/block"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(username = "admin", password = "admin", roles = {"ADMIN"} )
    void blockUser_admin_forbidden() throws Exception {
        mockMvc.perform(put("/api/v1/products/superuser/users/5/block"))
                .andExpect(status().isForbidden());
    }

    // ============================================================
    // 9) PUT /superuser/users/{id}/unblock (SUPERUSER)
    // ============================================================
    @Test
    @WithMockUser(username = "superuser", password = "superuser", roles = {"SUPERUSER"})
    void unblockUser_superuser_ok() throws Exception {
        mockMvc.perform(put("/api/v1/products/superuser/users/5/unblock"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(username = "admin", password = "admin", roles = {"ADMIN"} )
    void unblockUser_admin_forbidden() throws Exception {
        mockMvc.perform(put("/api/v1/products/superuser/users/5/unblock"))
                .andExpect(status().isForbidden());
    }


    // 10) POST /create (ADMIN, SUPERUSER)

    @Test
    @WithMockUser(username = "admin", password = "admin", roles = {"ADMIN"} )
    void createUser_admin_ok() throws Exception {
        mockMvc.perform(post("/api/v1/products/create")
                        .param("username", "john")
                        .param("password", "pass"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(username = "user", password = "user", roles = {"USER"})
    void createUser_user_forbidden() throws Exception {
        mockMvc.perform(post("/api/v1/products/create")
                        .param("username", "john")
                        .param("password", "pass"))
                .andExpect(status().isForbidden());
    }
}
