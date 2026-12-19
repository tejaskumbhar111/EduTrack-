package com.marvellous.MarvellousFullStackPortal.controller;

import com.marvellous.MarvellousFullStackPortal.Entity.BatchEntry;
import com.marvellous.MarvellousFullStackPortal.service.BatchEntryService;
import java.util.List;
import java.util.Optional;
import org.apache.coyote.Response;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/batches")
public class BatchEntryController {

	// BatchEntryService is a class
	//Autowired is DI
	@Autowired
	private BatchEntryService batchEntryService;

	//Read....GET in POSTMAN
	//http:/localhost:8080/batches
	@GetMapping
	public ResponseEntity<?> getAll() {
		List<BatchEntry> alldata = batchEntryService.getAll();
		if ((alldata != null) && (!alldata.isEmpty())) {
			return new ResponseEntity<>(alldata, HttpStatus.OK);
		} else {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
	}

	//Read....GET in POSTMAN
	//http:/localhost:8080/batches/id/11
	@GetMapping("/id/{myid}")
	public ResponseEntity<BatchEntry> getBatchEntryById(@PathVariable ObjectId myid) {
		Optional<BatchEntry> batchEntry = batchEntryService.findById(myid);

		if (batchEntry.isPresent()) {

			return new ResponseEntity<BatchEntry>(batchEntry.get(), HttpStatus.OK);
		}
		else
		{
			return new ResponseEntity<BatchEntry>(HttpStatus.NOT_FOUND);//404 NOT FOUND
		}
	}

	// CREATE ->  POST

	//http:/localhost:8080/batches
	@PostMapping
	public ResponseEntity<BatchEntry> createEntry(@RequestBody BatchEntry myentry)
	{
		try {
			batchEntryService.saveEntry(myentry);
			return new ResponseEntity<BatchEntry>(myentry,HttpStatus.CREATED);//201 CREATED

		}
		catch (Exception eobj)
		{
			return new ResponseEntity<BatchEntry>(HttpStatus.BAD_REQUEST);// 400 BAD REQUEST
		}

	}

	//Update -> PUT
	@PutMapping("/id/{myid}")
	public ResponseEntity<?> updateEntryById(@PathVariable ObjectId myid, @RequestBody BatchEntry myentry) {
		BatchEntry old =batchEntryService.findById(myid).orElse(null);
		if (old!=null)
		{
			old.setName(myentry.getName());
			old.setFees(myentry.getFees());
			batchEntryService.saveEntry(old);

			return new ResponseEntity<>(old,HttpStatus.OK);
		}
		else {
				return new ResponseEntity<>(HttpStatus.NOT_FOUND);// NOT FOUND
		}
	}

	//DELETE
	@DeleteMapping("/id/{myid}")
	public ResponseEntity<?> deleteEntryById(@PathVariable ObjectId myid) {
		batchEntryService.deleteById(myid);
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);// NO CONTENT

	}
}
