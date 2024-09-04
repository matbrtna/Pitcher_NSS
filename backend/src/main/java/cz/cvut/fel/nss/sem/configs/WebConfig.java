package cz.cvut.fel.nss.sem.configs;

import com.hazelcast.map.impl.InterceptorRegistry;
//import cz.cvut.fel.nss.sem.utilities.LoggingInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

//    @Autowired
//    private LoggingInterceptor loggingInterceptor;
//
//    @Override
//    public void addInterceptors(InterceptorRegistry registry) {
//        // Registrace interceptoru pro všechny URL cesty
//        registry.addInterceptor(loggingInterceptor).addPathPatterns("/**");
//    }
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**").allowedOrigins("http://localhost:8080")
                .allowedMethods("GET", "POST", "PUT", "DELETE")
                .allowedHeaders("*")
                .allowCredentials(true)
                .maxAge(3600);
    }
}
