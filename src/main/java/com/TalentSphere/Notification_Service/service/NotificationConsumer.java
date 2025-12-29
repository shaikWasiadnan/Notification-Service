package com.TalentSphere.Notification_Service.service;

import com.TalentSphere.Notification_Service.dto.JobMessageDTO;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationConsumer {

    @RabbitListener(queues = "jobQueue")
    public void consumeMessage(JobMessageDTO jobMessage){
        System.out.println("---------------------------------------");
        System.out.println("NEW MESSAGE RECEIVED FROM RABBITMQ");
        System.out.println("Job-Id: "+jobMessage.getJobId());
        System.out.println("Job-Title: "+jobMessage.getJobTitle());
        System.out.println("Job-Description: "+jobMessage.getJobDescription());
        System.out.println("Action:Sending email notification to candidate");
        System.out.println("---------------------------------------");
    }
}
