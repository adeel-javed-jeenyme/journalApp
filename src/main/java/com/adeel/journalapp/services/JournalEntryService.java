package com.adeel.journalapp.services;

import com.adeel.journalapp.entity.JournalEntry;
import com.adeel.journalapp.repository.IJournalEntryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class JournalEntryService {

    @Autowired
    public IJournalEntryRepo journalEntryRepo;

    public void saveEntry(JournalEntry journalEntry){
        journalEntryRepo.save(journalEntry);
    }

    public List<JournalEntry> getAll(){
        return journalEntryRepo.findAll();
    }

    public Optional<JournalEntry> getById(String id){
        return journalEntryRepo.findById(id);
    }

    public void deleteById(String id){
        journalEntryRepo.deleteById(id);
    }
}
