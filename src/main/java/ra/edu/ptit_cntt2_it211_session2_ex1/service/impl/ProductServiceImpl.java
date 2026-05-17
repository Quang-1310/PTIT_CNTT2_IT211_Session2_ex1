package ra.edu.ptit_cntt2_it211_session2_ex1.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ra.edu.ptit_cntt2_it211_session2_ex1.model.entity.Product;
import ra.edu.ptit_cntt2_it211_session2_ex1.repository.ProductRepository;
import ra.edu.ptit_cntt2_it211_session2_ex1.service.ProductService;


import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;

    @Override
    public List<Product> getAllProduct() {
        return productRepository.findAll();
    }
}
