package org.yearup.service;

import org.junit.jupiter.api.Test;
import org.yearup.models.CartItem;
import org.yearup.models.Product;
import org.yearup.models.ShoppingCart;
import org.yearup.repository.ShoppingCartRepository;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class ShoppingCartServiceTest
{
    @Test
    void addProduct_alreadyInCart_increasesQuantity()
    {
        ShoppingCartRepository repository = mock(ShoppingCartRepository.class);
        ProductService productService = mock(ProductService.class);

        CartItem row = new CartItem();
        row.setUserId(3);
        row.setProductId(8);
        row.setQuantity(1);

        Product product = new Product();
        product.setProductId(8);
        product.setPrice(new BigDecimal("10.00"));

        when(repository.findByUserIdAndProductId(3, 8)).thenReturn(row);
        when(repository.findByUserId(3)).thenReturn(List.of(row));
        when(productService.getById(8)).thenReturn(product);

        ShoppingCartService service = new ShoppingCartService(repository, productService);
        ShoppingCart cart = service.addProduct(3, 8);

        assertEquals(2, cart.get(8).getQuantity());
    }
}