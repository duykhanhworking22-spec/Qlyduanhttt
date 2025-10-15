// File: src/main/java/edu/thanglong/infrastructure/config/BeanConfig.java
// (Giả định bạn cần config beans cho use cases, thêm vào file config nếu chưa có)

package edu.thanglong.infrastructure.config;

import edu.thanglong.domain.repository.XeMayRepository;
import edu.thanglong.usecase.CreateXeMayUseCase;
import edu.thanglong.usecase.DeleteXeMayUseCase;
import edu.thanglong.usecase.GetXeMayUseCase;
import edu.thanglong.usecase.UpdateXeMayUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {

    @Bean
    public CreateXeMayUseCase createXeMayUseCase(XeMayRepository repository) {
        return new CreateXeMayUseCase(repository);
    }

    @Bean
    public GetXeMayUseCase getXeMayUseCase(XeMayRepository repository) {
        return new GetXeMayUseCase(repository);
    }

    @Bean
    public UpdateXeMayUseCase updateXeMayUseCase(XeMayRepository repository) {
        return new UpdateXeMayUseCase(repository);
    }

    @Bean
    public DeleteXeMayUseCase deleteXeMayUseCase(XeMayRepository repository) {
        return new DeleteXeMayUseCase(repository);
    }
}