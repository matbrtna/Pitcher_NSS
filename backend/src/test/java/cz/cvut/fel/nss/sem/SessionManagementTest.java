//package cz.cvut.fel.nss.sem;
//
//import com.hazelcast.core.HazelcastInstance;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.security.test.context.support.WithMockUser;
//import org.springframework.session.hazelcast.HazelcastIndexedSessionRepository;
//import org.springframework.test.web.servlet.MockMvc;
//import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
//import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
//
//import static org.assertj.core.api.Assertions.assertThat;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
//
//@SpringBootTest
//public class SessionManagementTest {
//
//    @Autowired
//    private MockMvc mockMvc;  // Ensure MockMvc is available here
//
//    @Autowired
//    private HazelcastInstance hazelcastInstance;
//
//    @Autowired
//    private HazelcastIndexedSessionRepository hazelcastSessionRepository;
//
//    @BeforeEach
//    public void setUp() {
//        hazelcastInstance.getMap("spring-session").clear(); // Clear all session data
//    }
//
//    @Test
//    @WithMockUser(username = "user", roles = "USER")
//    public void testSessionManagement() throws Exception {
//        // Simulate a request that creates a new session
//        mockMvc.perform(MockMvcRequestBuilders.get("/api/sport-centers"))
//                .andExpect(status().isOk())
//                .andExpect(MockMvcResultMatchers.content().string("[]")); // Expected response
//
//        // Retrieve the session ID from the request
//        String sessionId = mockMvc.perform(MockMvcRequestBuilders.get("/api/sport-centers"))
//                .andReturn()
//                .getRequest()
//                .getSession()
//                .getId();
//
//        // Verify that the session ID is stored in Hazelcast
//        assertThat(hazelcastInstance.getMap("spring-session").containsKey(sessionId)).isTrue();
//    }
//}
