package cz.cvut.fel.nss.sem.configs;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.session.hazelcast.HazelcastIndexedSessionRepository;
import org.springframework.session.web.http.HttpSessionIdResolver;
import org.springframework.session.web.http.HttpSessionIdResolver.CookieHttpSessionIdResolver;

@Configuration
public class HttpSessionConfig {

    @Bean
    public HazelcastSessionRepository hazelcastSessionRepository(HazelcastInstance hazelcastInstance) {
        return new HazelcastSessionRepository(hazelcastInstance);
    }

    @Bean
    public HttpSessionIdResolver httpSessionIdResolver() {
        return new CookieHttpSessionIdResolver();
    }
}