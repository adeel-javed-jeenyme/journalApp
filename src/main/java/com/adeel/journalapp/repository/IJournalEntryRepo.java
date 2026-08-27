package com.adeel.journalapp.repository;

import com.adeel.journalapp.entity.JournalEntry;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface IJournalEntryRepo extends MongoRepository<JournalEntry, String> {

}
