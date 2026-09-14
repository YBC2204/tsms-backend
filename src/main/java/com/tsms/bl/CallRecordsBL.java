package com.tsms.bl;

import com.tsms.dto.CallRecordRequest;
import com.tsms.dto.CallRecordResponse;
import com.tsms.entity.CallRecords;
import com.tsms.entity.Customer;
import com.tsms.entity.Employee;
import com.tsms.entity.LookupCategory;
import com.tsms.enums.CallStatus;
import com.tsms.service.CallRecordService;
import com.tsms.service.CustomerService;
import com.tsms.service.EmployeeService;
import com.tsms.service.LookupCategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
public class CallRecordsBL {

    private final CallRecordService callRecordService;
    private final CustomerService customerService;
    private final EmployeeService employeeService;
    private final LookupCategoryService lookupCategoryService;

    public CallRecordResponse createCallRecord(CallRecordRequest request){

        Customer customer = customerService.getById(request.getCustomerId());
        Employee callLoggedBy = employeeService.getById(request.getCallLoggedById());
        LookupCategory complaint = lookupCategoryService.getById(request.getComplaintId());

        CallRecords callRecord = new CallRecords();

        callRecord.setCustomer(customer);
        callRecord.setContactPerson(request.getContactPerson());
        callRecord.setContactNumber(request.getContactNumber());
        callRecord.setComplaint(complaint);
        callRecord.setCallLoggedBy(callLoggedBy);

        callRecord.setStatus(CallStatus.PENDING);
        callRecord.setCallDateTime(LocalDateTime.now());
        callRecord.setModifiedAt(LocalDateTime.now());

        return toResponse(callRecordService.create(callRecord));
    }

    public CallRecordResponse updateCallRecord(Long callId, CallRecordRequest request) {

        CallRecords existing = callRecordService.getById(callId);
        CallStatus currentStatus = getCallStatus(existing);

        /*
         * Update normal editable fields.
         */
        if (request.getCustomerId() != null) {
            existing.setCustomer(customerService.getById(request.getCustomerId()));
        }

        existing.setContactPerson(request.getContactPerson());
        existing.setContactNumber(request.getContactNumber());

        if (request.getComplaintId() != null) {
            existing.setComplaint(lookupCategoryService.getById(request.getComplaintId()));
        }

        if (request.getCallLoggedById() != null) {
            existing.setCallLoggedBy(employeeService.getById(request.getCallLoggedById()));
        }

        /*
         * Assignee handling.
         */
        if (request.getAssigneeId() != null) {

            Employee assignee = employeeService.getById(request.getAssigneeId());
            existing.setAssignee(assignee);

            if (request.getAssignedDate() == null) {
                throw new RuntimeException("Assigned date is required when an assignee is selected.");
            }

            existing.setAssignedDate(request.getAssignedDate());
        }

        /*
         * PENDING -> UNDER_PROCESS
         *
         * This is system controlled.
         */
        if (currentStatus == CallStatus.PENDING) {
            if (request.getAssigneeId() != null) {
                existing.setStatus(CallStatus.UNDER_PROCESS);
            }
        }

        /*
         * UNDER_PROCESS -> COMPLETED / ATTENDED_NOT_COMPLETED
         */
        else if (currentStatus == CallStatus.UNDER_PROCESS) {

            if (request.getStatus() != CallStatus.COMPLETED
                    && request.getStatus() != CallStatus.ATTENDED_NOT_COMPLETED
                    && request.getStatus() != CallStatus.UNDER_PROCESS) {
                throw new RuntimeException("Call transitioned to an invalid status.");
            }
            existing.setStatus(request.getStatus());
        }

        /*
         * Reason handling.
         */
        if (existing.getStatus() == CallStatus.ATTENDED_NOT_COMPLETED) {
            if (!StringUtils.hasText(request.getReason())) {
                throw new RuntimeException("Reason is required for Attended Not Completed status.");
            }
            existing.setReason(request.getReason());
        }

        existing.setModifiedAt(LocalDateTime.now());

        return toResponse(callRecordService.update(existing));
    }

    private static CallStatus getCallStatus(CallRecords existing) {
        CallStatus currentStatus = existing.getStatus();

        /*
         * A completed or attended-not-completed call
         * cannot be modified.
         */
        if (currentStatus == CallStatus.COMPLETED) {
            throw new RuntimeException(
                    "A completed call cannot be modified."
            );
        }
        return currentStatus;
    }

    public List<CallRecordResponse> getAllRecords() {
        return callRecordService.getAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private CallRecordResponse toResponse(CallRecords callRecord) {

        CallRecordResponse response = new CallRecordResponse();

        response.setCallId(callRecord.getCallId());

        response.setCustomerId(callRecord.getCustomer().getCustomerId());
        response.setCustomerName(callRecord.getCustomer().getCustomerName());

        response.setContactPerson(callRecord.getContactPerson());
        response.setContactNumber(callRecord.getContactNumber());

        response.setComplaintId(callRecord.getComplaint().getId());
        response.setComplaint(callRecord.getComplaint().getName());

        response.setCallDateTime(callRecord.getCallDateTime());

        response.setCallLoggedById(callRecord.getCallLoggedBy().getEmpNo());
        response.setCallLoggedBy(callRecord.getCallLoggedBy().getEmpName());

        if (callRecord.getAssignee() != null) {
            response.setAssigneeId(callRecord.getAssignee().getEmpNo());
            response.setAssignee(callRecord.getAssignee().getEmpName());
        }

        response.setAssignedDate(callRecord.getAssignedDate());
        response.setStatus(callRecord.getStatus());
        response.setReason(callRecord.getReason());
        response.setModifiedBy(callRecord.getModifiedBy());
        response.setModifiedAt(callRecord.getModifiedAt());

        return response;
    }

    public CallRecordResponse getCallRecord(Long callId) {
        return toResponse(callRecordService.getById(callId));
    }
}
