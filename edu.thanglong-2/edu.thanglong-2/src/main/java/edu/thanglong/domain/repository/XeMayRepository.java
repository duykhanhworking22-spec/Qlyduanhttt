package edu.thanglong.domain.repository;

import edu.thanglong.domain.model.XeMay;

import java.util.List;
import java.util.Optional;

public interface XeMayRepository {
    Optional<XeMay> findById(String bks);
    List<XeMay> findAll();
    XeMay save(XeMay xeMay);
    void deleteById(String bks);
}
