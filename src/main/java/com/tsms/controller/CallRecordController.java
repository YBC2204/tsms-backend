package com.tsms.controller;

import com.tsms.bl.CallRecordsBL;
import com.tsms.dto.CallRecordRequest;
import com.tsms.dto.CallRecordResponse;
import com.tsms.entity.CallRecords;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/callrecords")
@RequiredArgsConstructor
public class CallRecordController {

    private final CallRecordsBL callRecordsBL;

    @PostMapping
    public ResponseEntity<CallRecordResponse> create(
            @RequestBody CallRecordRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(callRecordsBL.createCallRecord(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CallRecordResponse> update(
            @PathVariable Long id,
            @RequestBody CallRecordRequest request) {

        return ResponseEntity.ok(
                callRecordsBL.updateCallRecord(id, request)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<CallRecordResponse> getById(
            @PathVariable Long id) {

        // We'll add this method to BL next.
        return ResponseEntity.ok(
                callRecordsBL.getCallRecord(id)
        );
    }

    @GetMapping
    public List<CallRecordResponse> findAll(){
        return callRecordsBL.getAllRecords();
    }
}
