package dev.sivalabs.demo;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

@SpringBootTest
@AutoConfigureMockMvc
@Testcontainers
@TestPropertySource(properties = "spring.docker.compose.enabled=false")
class ApplicationTests {

    @Container
    @ServiceConnection
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:17-alpine");

    private final MockMvc mockMvc;

    ApplicationTests(@Autowired MockMvc mockMvc) {
        this.mockMvc = mockMvc;
    }

    @Test
    @Sql("/test-data.sql")
    void shouldReturnPageOfPostsWithAssociatedComments() throws Exception {
        mockMvc.perform(get("/api/posts").param("page", "1").param("size", "2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.page").value(0))
                .andExpect(jsonPath("$.size").value(2))
                .andExpect(jsonPath("$.totalElements").value(15))
                .andExpect(jsonPath("$.totalPages").value(8))
                .andExpect(jsonPath("$.first").value(true))
                .andExpect(jsonPath("$.last").value(false))
                .andExpect(jsonPath("$.content.length()").value(2))
                .andExpect(jsonPath("$.content[0].title").value("Post 1"))
                .andExpect(jsonPath("$.content[0].comments.length()").value(3))
                .andExpect(jsonPath("$.content[0].comments[0].content").value("Comment 1 for post 1"))
                .andExpect(jsonPath("$.content[0].comments[1].content").value("Comment 2 for post 1"))
                .andExpect(jsonPath("$.content[0].comments[2].content").value("Comment 3 for post 1"))
                .andExpect(jsonPath("$.content[1].title").value("Post 2"))
                .andExpect(jsonPath("$.content[1].comments.length()").value(2))
                .andExpect(jsonPath("$.content[1].comments[0].content").value("Comment 1 for post 2"))
                .andExpect(jsonPath("$.content[1].comments[1].content").value("Comment 2 for post 2"));
    }

}