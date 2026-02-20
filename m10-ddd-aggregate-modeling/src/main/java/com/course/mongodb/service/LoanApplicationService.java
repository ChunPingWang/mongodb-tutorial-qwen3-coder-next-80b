package com.course.mongodb.service;

import com.course.mongodb.domain.LoanApplication;
import com.course.mongodb.repository.LoanApplicationRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class LoanApplicationService {
    
    private final LoanApplicationRepository loanRepository;
    
    public LoanApplicationService(LoanApplicationRepository loanRepository) {
        this.loanRepository = loanRepository;
    }
    
    public LoanApplication createApplication(String applicationNumber, String customerId, 
                                           java.math.BigDecimal amount, String purpose) {
        LoanApplication application = new LoanApplication(customerId, amount, 12, purpose);
        application.setApplicationNumber(applicationNumber);
        return loanRepository.save(application);
    }
    
    public Optional<LoanApplication> findByApplicationNumber(String applicationNumber) {
        return loanRepository.findByApplicationNumber(applicationNumber);
    }
    
    public List<LoanApplication> findByCustomerId(String customerId) {
        return loanRepository.findByCustomerId(customerId);
    }
    
    public List<LoanApplication> findAll() {
        return loanRepository.findAll();
    }
}
