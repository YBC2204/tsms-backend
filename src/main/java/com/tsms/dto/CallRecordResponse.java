package com.tsms.dto;

import com.tsms.enums.CallStatus;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class CallRecordResponse {

    private Long callId;

    private Long customerId;
    private String customerName;

    private String contactPerson;
    private String contactNumber;

    private Long complaintId;
    private String complaint;

    private LocalDateTime callDateTime;

    private Long callLoggedById;
    private String callLoggedBy;

    private Long assigneeId;
    private String assignee;

    private LocalDate assignedDate;

    private CallStatus status;

    private String reason;

    private String modifiedBy;
    private LocalDateTime modifiedAt;
}