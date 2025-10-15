// File: src/main/java/edu/thanglong/usecase/UpdateXeMayUseCase.java

package edu.thanglong.usecase;

import edu.thanglong.domain.model.XeMay;
import edu.thanglong.domain.repository.XeMayRepository;

import java.util.Optional;

public class UpdateXeMayUseCase {

    private final XeMayRepository xeMayRepository;

    public UpdateXeMayUseCase(XeMayRepository xeMayRepository) {
        this.xeMayRepository = xeMayRepository;
    }

    public Optional<XeMay> execute(String bks, XeMay updatedXeMay) {
        return xeMayRepository.findById(bks).map(existing -> {
            existing.setMauXe(updatedXeMay.getMauXe());
            existing.setChuPhuongTien(updatedXeMay.getChuPhuongTien());
            return xeMayRepository.save(existing);
        });
    }
}