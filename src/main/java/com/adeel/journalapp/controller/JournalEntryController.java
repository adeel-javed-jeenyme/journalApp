package com.adeel.journalapp.controller;

import com.adeel.journalapp.entity.JournalEntry;
import com.adeel.journalapp.services.JournalEntryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/journal")
public class JournalEntryController {

    @Autowired
    private JournalEntryService journalEntryService;

    @GetMapping
    public List<JournalEntry> getAll() {
        return new ArrayList<>(journalEntryService.getAll());
    }

    @PostMapping
    public boolean createEntry(@RequestBody JournalEntry request){
        request.setDate(LocalDateTime.now());
        journalEntryService.saveEntry(request);
        return true;
    }

    @GetMapping("id/{id}")
    public JournalEntry getById(@PathVariable String id){
        return journalEntryService.getById(id).orElse(null);
    }

    @DeleteMapping("id/{id}")
    public boolean deleteById(@PathVariable String id){
        journalEntryService.deleteById(id);
        return true;
    }

    @PutMapping("id/{myid}")
    public JournalEntry updateJournal(@PathVariable String myid,@RequestBody JournalEntry newEntry){
        JournalEntry old = getById(myid);
        if(old !=null){
            old.setContent(newEntry.getContent()!=null && !newEntry.getContent().equals("") ? newEntry.getContent() : old.getContent());
            old.setTitle(newEntry.getTitle()!=null && !newEntry.getTitle().equals("") ? newEntry.getTitle() : old.getTitle());
        }
        journalEntryService.saveEntry(old);
        return old;
    }

}
