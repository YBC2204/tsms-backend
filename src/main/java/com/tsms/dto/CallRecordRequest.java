package com.tsms.dto;

import com.tsms.enums.CallStatus;
import lombok.Data;

import java.time.LocalDate;

@Data
public class CallRecordRequest {

    private Long customerId;

    private String contactPerson;

    private String contactNumber;

    private Long complaintId;

    private Long callLoggedById;

    private Long assigneeId;

    private LocalDate assignedDate;

    private CallStatus status;

    private String reason;
}