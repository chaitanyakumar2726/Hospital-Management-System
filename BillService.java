package com.hms.service;

import com.hms.model.Bill;
import com.hms.repository.BillRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BillService {
    private final BillRepository repo;

    public BillService(BillRepository repo) {
        this.repo = repo;
    }

    public Bill createBill(Bill bill) {
        return repo.save(bill);
    }

    public List<Bill> getAllBills() {
        return repo.findAll();
    }

    public Optional<Bill> getBillById(Long id) {
        return repo.findById(id);
    }

    public void deleteBill(Long id) {
        repo.deleteById(id);
    }
}
