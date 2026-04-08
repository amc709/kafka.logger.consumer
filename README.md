# KAFKA LOGGER CONSUMER

#### Summary
This project is a sample implementation of consuming a Kafka topic message using Spring Boot. The LoggerConsumerService service serves as a KafkaListener to any messages published to the topic ("log-topic").  

This works with other projects/repositories:
- kafka.logger - Producer of the published message
- springboot-db-kafka - This repo calls the endpoint of kafka.logger to publish messages to the topic and is consumed by this consumer module.  It serves to test using the kafka.logger project as a possible consolidator of all logging from different projects. 

#### Tools used
- Docker
- Kafka - I got the latest image from Docker Hub.
- Java 21
- Eclipse


##### Spring Initializer Dependencies
- Spring for Apache Kafka
- Spring Web
- Spring Boot DevTools
- Lombok
