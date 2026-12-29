package org.yearup.service;

import org.junit.jupiter.api.Test;
import org.yearup.models.Product;
import org.yearup.repository.ProductRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class ProductRepositoryTest
{
    @Test
    void search_withNoFilters_returnsAllProducts()
    {
        ProductRepository repository = mock(ProductRepository.class);
        Product featured = new Product();
        featured.setFeatured(true);
        Product notFeatured = new Product();
        notFeatured.setFeatured(false);
        when(repository.findAll()).thenReturn(List.of(featured, notFeatured));

        ProductService service = new ProductService(repository);
        List<Product> results = service.search(null, null, null, null);

        assertEquals(2, results.size());
    }

    @Test
    void update_savesNewStock()
    {
        ProductRepository repository = mock(ProductRepository.class);
        Product existing = new Product();
        existing.setStock(10);
        Product changes = new Product();
        changes.setStock(25);
        when(repository.findById(1)).thenReturn(Optional.of(existing));

        ProductService service = new ProductService(repository);
        service.update(1, changes);

        assertEquals(25, existing.getStock());
    }
}