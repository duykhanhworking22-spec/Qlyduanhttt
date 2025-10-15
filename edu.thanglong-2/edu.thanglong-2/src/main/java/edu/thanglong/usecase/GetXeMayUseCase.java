// File: src/main/java/edu/thanglong/usecase/GetXeMayUseCase.java

package edu.thanglong.usecase;

import edu.thanglong.domain.model.XeMay;
import edu.thanglong.domain.repository.XeMayRepository;

import java.util.List;
import java.util.Optional;

public class GetXeMayUseCase {

    private final XeMayRepository xeMayRepository;

    public GetXeMayUseCase(XeMayRepository xeMayRepository) {
        this.xeMayRepository = xeMayRepository;
    }

    public Optional<XeMay> getById(String bks) {
        return xeMayRepository.findById(bks);
    }

    public List<XeMay> getAll() {
        return xeMayRepository.findAll();
    }
}