package com.TalentSphere.Notification_Service.dto;

import lombok.Data;

@Data
public class JobMessageDTO {
    private Long jobId;
    private String jobTitle;
    private String jobDescription;
}
