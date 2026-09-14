package com.tsms.repository;

import com.tsms.entity.CallRecords;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CallRecordRepository extends JpaRepository<CallRecords, Long> {

}
