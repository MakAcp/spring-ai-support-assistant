package com.example.spring_ai_support_assistant.config;

import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;
import java.util.Map;

@Configuration
public class RunbookLoader {

    @Bean
    CommandLineRunner loadRunbooks(VectorStore vectorStore) {
        return args -> {
            List<Document> documents = List.of(
                    new Document("""
                            Kafka consumer lag usually means consumers are not processing messages fast enough.
                            Common causes include slow database calls, external API latency, high message volume,
                            insufficient partitions, consumer rebalancing, or errors causing retries.
                            Troubleshooting steps:
                            1. Check consumer lag by topic and partition.
                            2. Check application logs for processing errors.
                            3. Check database/API latency.
                            4. Verify max.poll.interval.ms and session.timeout.ms.
                            5. Scale consumers only if partitions allow parallelism.
                            """,
                            Map.of("type", "kafka", "source", "consumer-lag-runbook")),

                    new Document("""
                            If a Spring Boot REST API becomes slow, check downstream dependencies first.
                            Common causes include database slowness, thread pool exhaustion, slow external APIs,
                            connection pool starvation, and blocking calls.
                            Troubleshooting steps:
                            1. Check New Relic response time and throughput.
                            2. Check Hikari connection pool metrics.
                            3. Review thread dumps if requests are stuck.
                            4. Add timeouts and circuit breakers for downstream calls.
                            5. Check logs for repeated exceptions.
                            """,
                            Map.of("type", "spring-boot", "source", "api-latency-runbook")),

                    new Document("""
                            For POS transaction processing issues, verify that events are emitted from the POS system,
                            received by Kafka/Event Hub, consumed by downstream services, and stored in the database.
                            Troubleshooting steps:
                            1. Check store identifier and POS type.
                            2. Verify transaction event count.
                            3. Check Kafka topic or Event Hub metrics.
                            4. Check consumer logs for deserialization or validation failures.
                            5. Confirm the downstream pricing workflow received the event.
                            """,
                            Map.of("type", "pos", "source", "pos-transaction-runbook"))
            );

            vectorStore.add(documents);

            System.out.println("Loaded runbook documents into in-memory vector store.");
        };
    }
}