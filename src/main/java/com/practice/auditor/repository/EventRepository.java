package com.practice.auditor.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import com.practice.auditor.model.EventDto;

@Repository
public interface EventRepository extends MongoRepository<EventDto, String> {

}
