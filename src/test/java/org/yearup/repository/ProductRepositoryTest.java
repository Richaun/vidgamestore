package org.yearup.service;

import org.junit.jupiter.api.Test;
import org.yearup.models.Product;
import org.yearup.repository.ProductRepository;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class ProductServiceTest
{
    @Test
    void search_withNoFilters_returnsAllProducts()
    {
        // Arrange: a fake repository with two products
        ProductRepository repository = mock(ProductRepository.class);
        Product featured = new Product();
        featured.setFeatured(true);
        Product notFeatured = new Product();
        notFeatured.setFeatured(false);
        when(repository.findAll()).thenReturn(List.of(featured, notFeatured));

        ProductService service = new ProductService(repository);

        // Act
        List<Product> results = service.search(null, null, null, null);

        // Assert
        assertEquals(2, results.size());
    }
}