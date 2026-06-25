# Run
 1 eureka-service
    Dependencies:
        Eureka Server et Spring Boot DevTools
 2 micro-service-depot
    Au début: spring.cloud.discovery.enabled=false
     Dependencies
        Spring Data JPA, MySQL Driver, Lombok, Spring Web,
        Spring Boot DevTools et Eureka Discovery Client,Spring Cloud OpenFeign
 3 micro-service-article(micro-service-article appelle micro-service-depot)
    Dependencies 
        Spring Data JPA, MySQL Driver, Lombok, Spring Web,
        Spring Boot DevTools et Eureka Discovery Client