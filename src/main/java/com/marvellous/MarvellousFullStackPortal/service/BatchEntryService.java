package com.marvellous.MarvellousFullStackPortal.service;

import com.marvellous.MarvellousFullStackPortal.Entity.BatchEntry;
import com.marvellous.MarvellousFullStackPortal.Repository.BatchEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class BatchEntryService {
	@Autowired
	private BatchEntryRepository batchEntryRepository;

	//CREATE -> POST
    //UPDATE -> PUT
	public void saveEntry(BatchEntry batchEntry) {
		batchEntryRepository.save(batchEntry);
	}

    //READ ->GET
    public List<BatchEntry> getAll()
    {
        return batchEntryRepository.findAll();
    }

    //optional means Entry milale tr return nahi bhetle tr kahich nahi return
    //READ ->GET
    public Optional<BatchEntry> findById(ObjectId id)
    {
        return batchEntryRepository.findById(id);
    }

    //DELETE -> DELETE in POSTMAN
    public void deleteById(ObjectId id)
    {
        batchEntryRepository.deleteById(id);
    }


}
