// File: src/main/java/edu/thanglong/usecase/CreateXeMayUseCase.java

package edu.thanglong.usecase;

import edu.thanglong.domain.model.XeMay;
import edu.thanglong.domain.repository.XeMayRepository;

public class CreateXeMayUseCase {

    private final XeMayRepository xeMayRepository;

    public CreateXeMayUseCase(XeMayRepository xeMayRepository) {
        this.xeMayRepository = xeMayRepository;
    }

    public XeMay execute(XeMay xeMay) {
        return xeMayRepository.save(xeMay);
    }
}