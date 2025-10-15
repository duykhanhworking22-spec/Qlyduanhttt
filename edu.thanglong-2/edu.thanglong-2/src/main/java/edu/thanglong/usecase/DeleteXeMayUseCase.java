// File: src/main/java/edu/thanglong/usecase/DeleteXeMayUseCase.java

package edu.thanglong.usecase;

import edu.thanglong.domain.repository.XeMayRepository;

public class DeleteXeMayUseCase {

    private final XeMayRepository xeMayRepository;

    public DeleteXeMayUseCase(XeMayRepository xeMayRepository) {
        this.xeMayRepository = xeMayRepository;
    }

    public void execute(String bks) {
        xeMayRepository.deleteById(bks);
    }
}