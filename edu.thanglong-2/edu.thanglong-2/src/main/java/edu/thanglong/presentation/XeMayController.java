// File: src/main/java/edu/thanglong/presentation/XeMayController.java
// ✅ ĐÃ SỬA: Bỏ @Autowired

package edu.thanglong.presentation;

import edu.thanglong.domain.model.XeMay;
import edu.thanglong.usecase.CreateXeMayUseCase;
import edu.thanglong.usecase.DeleteXeMayUseCase;
import edu.thanglong.usecase.GetXeMayUseCase;
import edu.thanglong.usecase.UpdateXeMayUseCase;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/xemay")
public class XeMayController {

    private final CreateXeMayUseCase createUseCase;
    private final GetXeMayUseCase getUseCase;
    private final UpdateXeMayUseCase updateUseCase;
    private final DeleteXeMayUseCase deleteUseCase;

    // ✅ Constructor injection - KHÔNG cần @Autowired
    public XeMayController(CreateXeMayUseCase createUseCase, GetXeMayUseCase getUseCase,
                           UpdateXeMayUseCase updateUseCase, DeleteXeMayUseCase deleteUseCase) {
        this.createUseCase = createUseCase;
        this.getUseCase = getUseCase;
        this.updateUseCase = updateUseCase;
        this.deleteUseCase = deleteUseCase;
    }

    @PostMapping
    public ResponseEntity<XeMay> create(@RequestBody XeMay xeMay) {
        XeMay created = createUseCase.execute(xeMay);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping("/{bks}")
    public ResponseEntity<XeMay> getById(@PathVariable String bks) {
        Optional<XeMay> xeMay = getUseCase.getById(bks);
        return xeMay.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<XeMay>> getAll() {
        List<XeMay> all = getUseCase.getAll();
        return ResponseEntity.ok(all);
    }

    @PutMapping("/{bks}")
    public ResponseEntity<XeMay> update(@PathVariable String bks, @RequestBody XeMay xeMay) {
        Optional<XeMay> updated = updateUseCase.execute(bks, xeMay);
        return updated.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{bks}")
    public ResponseEntity<Void> delete(@PathVariable String bks) {
        deleteUseCase.execute(bks);
        return ResponseEntity.noContent().build();
    }
}