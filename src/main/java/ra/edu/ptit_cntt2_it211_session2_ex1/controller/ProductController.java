package ra.edu.ptit_cntt2_it211_session2_ex1.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ra.edu.ptit_cntt2_it211_session2_ex1.model.dto.response.ApiDataResponse;
import ra.edu.ptit_cntt2_it211_session2_ex1.model.entity.Product;
import ra.edu.ptit_cntt2_it211_session2_ex1.service.ProductService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @GetMapping("/host-products")
    public ResponseEntity<ApiDataResponse<List<Product>>> getAllProduct(){
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Lấy thông tin sản phẩm thành công",
                productService.getAllProduct(),
                HttpStatus.OK
        ), HttpStatus.OK);
    }
}
