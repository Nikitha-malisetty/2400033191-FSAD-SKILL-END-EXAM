package com.klef.fsad.exam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.klef.fsad.exam.model.Delivery;
import com.klef.fsad.exam.repository.DeliveryRepository;

@Service
public class DeliveryService {

    @Autowired
    private DeliveryRepository repo;

    public Delivery add(Delivery d) {
        return repo.save(d);
    }

    public String delete(Long id) {
        repo.deleteById(id);
        return "Deleted Successfully";
    }
}