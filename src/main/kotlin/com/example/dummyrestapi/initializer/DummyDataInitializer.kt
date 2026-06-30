package com.example.dummyrestapi.initializer

import com.example.dummyrestapi.dto.ProductResponse
import com.example.dummyrestapi.repository.ProductRepository
import org.slf4j.LoggerFactory
import org.springframework.boot.CommandLineRunner
import org.springframework.stereotype.Component
import org.springframework.web.client.RestTemplate

@Component
class DummyDataInitializer(private val productRepository: ProductRepository) : CommandLineRunner {

    private val log = LoggerFactory.getLogger(DummyDataInitializer::class.java)

    override fun run(vararg args: String?) {
        if (productRepository.count() == 0L) {
            log.info("Adatbázis üres. Termékek letöltése a dummyjson.com-ról...")
            
            val restTemplate = RestTemplate()
            val url = "https://dummyjson.com/products?limit=0" // limit=0 lekéri az összeset
            
            try {
                val response = restTemplate.getForObject(url, ProductResponse::class.java)
                
                response?.products?.let { products ->
                    productRepository.saveAll(products)
                    log.info("Sikeresen elmentve ${products.size} termék az adatbázisba.")
                } ?: run {
                    log.warn("A kapott válasz nem tartalmazott termékeket.")
                }
            } catch (e: Exception) {
                log.error("Hiba a termékek letöltése során: ${e.message}", e)
            }
        } else {
            log.info("Az adatbázis már tartalmaz adatokat, inicializálás kihagyva.")
        }
    }
}
