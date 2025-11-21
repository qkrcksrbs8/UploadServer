package cg.park.uploadserver.upload;

import org.springframework.amqp.AmqpRejectAndDontRequeueException;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class ReceiveUpload {

    @RabbitListener(queues = "workerQueue")
    public void process(String filename) {
        try {
            System.out.println("4. Worker 처리 중: "+filename);
            System.out.println("5. Worker 처리 완료: "+filename);
        } catch (Exception e) {
            throw new AmqpRejectAndDontRequeueException(e);
        }
    }

    @RabbitListener(queues = "imageQueue.reply")
    public void receiveResult(String result) {
        System.out.println("Result received: " + result);
    }
}
