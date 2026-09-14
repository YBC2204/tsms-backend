package com.tsms.entity;

import com.tsms.enums.CallStatus;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;


@Entity
@Table(name = "callrecords")
@Data
public class CallRecords {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "call_id")
    private Long callId;

    @ManyToOne
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @Column(name = "contact_person")
    private String contactPerson;

    @Column(name = "contact_number")
    private String contactNumber;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "complaint_id", nullable = false)
    private LookupCategory complaint;

    @Column(name = "call_date_time", nullable = false, updatable = false)
    private LocalDateTime callDateTime;

    @ManyToOne
    @JoinColumn(name = "call_logged_by_id", nullable = false)
    private Employee callLoggedBy;

    @ManyToOne
    @JoinColumn(name = "assignee_id")
    private Employee assignee;

    @Column(name = "assigned_date")
    private LocalDate assignedDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CallStatus status;

    private String reason;

    @Column(name = "modified_by")
    private String modifiedBy;

    @Column(name = "modified_at")
    private LocalDateTime modifiedAt;
}
