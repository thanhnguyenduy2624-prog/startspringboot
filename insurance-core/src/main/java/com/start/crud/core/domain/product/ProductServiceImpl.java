package com.start.crud.core.domain.product;

import com.start.crud.app.dto.products.ProductRequest;
import com.start.crud.app.dto.products.RiderRequest;
import com.start.crud.infra.persistence.products.ProductMapper;
import com.start.crud.infra.persistence.products.RiderMapper;
import com.start.crud.infra.persistence.products.VehicleMapper;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

@Service
public class ProductServiceImpl implements ProductService {
    private final ProductMapper productMapper;
    private final RiderMapper riderMapper;
    private final VehicleMapper vehicleMapper;

    public ProductServiceImpl(ProductMapper productMapper,
                              RiderMapper riderMapper,
                              VehicleMapper vehicleMapper) {
        this.productMapper = productMapper;
        this.riderMapper = riderMapper;
        this.vehicleMapper = vehicleMapper;
    }
    @Override
    public Mono<Void> create(ProductRequest req) {
        return Mono.fromCallable(() -> {
            productMapper.insert(req);
            Long productId = req.getGeneratedId();
            if (req.getRiders() != null && !req.getRiders().isEmpty()) {
                for (RiderRequest r : req.getRiders()) {
                    riderMapper.insert(productId, r);
                }
            }
            if (isVehicle(req)) {
                vehicleMapper.insert(productId, req);
            }
            return productId;
        }).subscribeOn(Schedulers.boundedElastic()).then();
    }

    private boolean isVehicle(ProductRequest req) {
        return "VEHICLE".equalsIgnoreCase(req.getType())
                && req.getVehicleType() != null
                && req.getEngineCapacity() != null;
    }

}
