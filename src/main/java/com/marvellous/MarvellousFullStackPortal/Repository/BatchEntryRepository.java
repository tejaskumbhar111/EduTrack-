package com.marvellous.MarvellousFullStackPortal.Repository;

import com.marvellous.MarvellousFullStackPortal.Entity.BatchEntry;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

//MongoRepository is inbuilt
public interface BatchEntryRepository extends MongoRepository<BatchEntry, ObjectId>
{
    //Nothing
}
