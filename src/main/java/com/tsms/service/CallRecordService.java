package com.tsms.service;

import com.tsms.entity.CallRecords;
import com.tsms.repository.CallRecordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CallRecordService {

    private final CallRecordRepository repository;

    public CallRecords create(CallRecords callRecords){
        return repository.save(callRecords);
    }

    public CallRecords update(CallRecords callRecords){
        return repository.save(callRecords);
    }

    public CallRecords getById(long id){
        return repository.findById(id).orElseThrow(()-> new RuntimeException("Record not found with id: "+ id));
    }

    public List<CallRecords> getAll(){ return repository.findAll(); }
}
