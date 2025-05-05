package com.example.demo;

import com.example.demo.dao.CustomerRepository;
import com.example.demo.dao.DivisionRepository;
import com.example.demo.entities.Customer;
import com.example.demo.entities.Division;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class Bootstrap implements CommandLineRunner {
    private final CustomerRepository customerRepository;
    private final DivisionRepository divisionRepository;

    public Bootstrap(CustomerRepository customerRepository, DivisionRepository divisionRepository) {
        this.customerRepository = customerRepository;
        this.divisionRepository = divisionRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        //Inserts sample customers into the database.
        Division joeDiv     = divisionRepository.findById(Long.valueOf(4)).orElse(null);
        Division andyDiv    = divisionRepository.findById(Long.valueOf(38)).orElse(null);
        Division peteDiv    = divisionRepository.findById(Long.valueOf(101)).orElse(null);
        Division israelDiv  = divisionRepository.findById(Long.valueOf(46)).orElse(null);
        Division brunoDiv   = divisionRepository.findById(Long.valueOf(101)).orElse(null);

        Customer joe    = new Customer(Long.valueOf(2), "Joe", "Cook", "88 Sunshine Dr", "01752", "(123)456-7890", null, null, joeDiv);
        Customer andy   = new Customer(Long.valueOf(3), "Andrew", "Almstrom", "83 Lackey Dam Rd", "01590", "(123)456-7890", null, null, andyDiv);
        Customer pete   = new Customer(Long.valueOf(4), "Peter", "Hennessy", "42 Londonderry Way", "01569", "(123)456-7890", null, null, peteDiv);
        Customer israel = new Customer(Long.valueOf(5), "Israel", "Araujo", "25 Felton St", "01749", "(123)456-7890", null, null, israelDiv);
        Customer bruno  = new Customer(Long.valueOf(6), "Bruno", "Reis", "26 Bailey Rd", "01520", "(123)456-7890", null, null, brunoDiv);

        customerRepository.save(joe);
        customerRepository.save(andy);
        customerRepository.save(pete);
        customerRepository.save(israel);
        customerRepository.save(bruno);

    }
}