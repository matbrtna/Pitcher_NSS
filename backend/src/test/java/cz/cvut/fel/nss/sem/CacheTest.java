package cz.cvut.fel.nss.sem;

import cz.cvut.fel.nss.sem.entities.Address;
import cz.cvut.fel.nss.sem.entities.Fields.SportCenter;
import cz.cvut.fel.nss.sem.repository.SportCenterRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@SpringBootTest
@EnableCaching
public class CacheTest {

    @Autowired
    private CacheManager cacheManager;

    @Autowired
    private SportCenterRepository sportCenterRepository;

    @BeforeEach
    public void setUp() {
        // Vymazání všech cache před testováním
        cacheManager.getCacheNames().forEach(name -> cacheManager.getCache(name).clear());
    }

    @Test
    public void testCaching() {
        // Vytvoření mock sportovního centra
        SportCenter mockSportCenter = SportCenter.builder()
                .sport_center_id(1L)
                .address(new Address("Main Street", "123", "New York", "10001"))
                .build();

        // Mockování repository
        SportCenterRepository mockRepository = Mockito.mock(SportCenterRepository.class);
        when(mockRepository.findById(1L)).thenReturn(Optional.of(mockSportCenter));

        // Testování cachování
        Optional<SportCenter> cachedSportCenter = mockRepository.findById(1L);

        // Ověření, že sportovní centrum je v cache
        Cache cache = cacheManager.getCache("sportCenters");
        assertThat(cache).isNotNull();

        Cache.ValueWrapper cachedValue = cache.get(1L);
        assertThat(cachedValue).isNotNull();
        assertThat(cachedValue.get()).isEqualTo(mockSportCenter);
    }
}
