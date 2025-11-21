package cg.park.uploadserver.upload;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    @Bean
    public Queue ImageQueue() {
        return QueueBuilder.durable("imageQueue")
            .deadLetterExchange("")
            .deadLetterRoutingKey("imageQueue.DLQ")
            .build();
    }

    @Bean
    public Queue deadLetterQueue() {
        return new Queue("imageQueue.DLQ");
    }

    @Bean
    public Queue imageReplyQueue() {
        return QueueBuilder.durable("imageQueue.reply").build();
    }

    @Bean
    public Queue uploadResultQueue() {
        return QueueBuilder.durable("workerQueue").build();
    }

}
