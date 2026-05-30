package cz.znakozrout.service;

import cz.znakozrout.entity.Counter;
import cz.znakozrout.repository.CounterRepository;
import org.springframework.stereotype.Service;

import java.math.BigInteger;

@Service
public class CounterService {

    private final CounterRepository repo;

    public CounterService(CounterRepository repo) {
        this.repo = repo;
    }

    public BigInteger getValue() {
        return repo.findById(1)
                .orElseGet(() -> repo.save(new Counter()))
                .getValue();
    }

    public BigInteger add(BigInteger pricteni) {
        Counter c = repo.findById(1)
                .orElseGet(() -> repo.save(new Counter()));

        BigInteger nova = c.getValue().add(pricteni);
        c.setValue(nova);
        repo.save(c);

        return nova;
    }
}