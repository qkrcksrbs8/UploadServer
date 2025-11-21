package cg.park.uploadserver.upload;


import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/upload")
public class UploadController {

    private final RabbitTemplate rabbitTemplate;

    public UploadController(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @PostMapping
    public ResponseEntity<String> upload(@RequestParam("filename") String filename) {
        System.out.println("1. 업로드 요청: "+filename);
        rabbitTemplate.convertAndSend("imageQueue", filename);
        return ResponseEntity.ok("업로드 요청이 접수되었습니다");
    }
}
