package com.example.demo.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PartTest {

    Part partIn;
    Part partOut;

    @BeforeEach
    void setUp() {
        partIn = new InhousePart();
        partOut = new OutsourcedPart();
    }

    @Test
    void getId() {
        Long idValue = 4L;
        partIn.setId(idValue);
        assertEquals(partIn.getId(), idValue);

        partOut.setId(idValue);
        assertEquals(partOut.getId(), idValue);
    }

    @Test
    void setId() {
        Long idValue = 4L;
        partIn.setId(idValue);
        assertEquals(partIn.getId(), idValue);

        partOut.setId(idValue);
        assertEquals(partOut.getId(), idValue);
    }

    @Test
    void getName() {
        String name = "test inhouse part";
        partIn.setName(name);
        assertEquals(name, partIn.getName());

        name = "test outsourced part";
        partOut.setName(name);
        assertEquals(name, partOut.getName());
    }

    @Test
    void setName() {
        String name = "test inhouse part";
        partIn.setName(name);
        assertEquals(name, partIn.getName());

        name = "test outsourced part";
        partOut.setName(name);
        assertEquals(name, partOut.getName());
    }

    @Test
    void getPrice() {
        double price = 1.0;
        partIn.setPrice(price);
        assertEquals(price, partIn.getPrice());

        partOut.setPrice(price);
        assertEquals(price, partOut.getPrice());
    }

    @Test
    void setPrice() {
        double price = 1.0;
        partIn.setPrice(price);
        assertEquals(price, partIn.getPrice());

        partOut.setPrice(price);
        assertEquals(price, partOut.getPrice());
    }

    @Test
    void getInv() {
        int inv = 5;
        partIn.setInv(inv);
        assertEquals(inv, partIn.getInv());

        partOut.setInv(inv);
        assertEquals(inv, partOut.getInv());
    }

    @Test
    void setInv() {
        int inv = 5;
        partIn.setInv(inv);
        assertEquals(inv, partIn.getInv());

        partOut.setInv(inv);
        assertEquals(inv, partOut.getInv());
    }

    // ✅ NEW TEST #1 (Rubric I): Minimum Inventory field
    @Test
    void getMinInvAndSetMinInv() {
        int minValue = 2;

        partIn.setMinInv(minValue);
        assertEquals(minValue, partIn.getMinInv());

        partOut.setMinInv(minValue);
        assertEquals(minValue, partOut.getMinInv());
    }

    // ✅ NEW TEST #2 (Rubric I): Maximum Inventory field
    @Test
    void getMaxInvAndSetMaxInv() {
        int maxValue = 25;

        partIn.setMaxInv(maxValue);
        assertEquals(maxValue, partIn.getMaxInv());

        partOut.setMaxInv(maxValue);
        assertEquals(maxValue, partOut.getMaxInv());
    }

    @Test
    void getProducts() {
        Product product1 = new Product();
        Product product2 = new Product();

        Set<Product> myProducts = new HashSet<>();
        myProducts.add(product1);
        myProducts.add(product2);

        partIn.setProducts(myProducts);
        assertEquals(myProducts, partIn.getProducts());

        partOut.setProducts(myProducts);
        assertEquals(myProducts, partOut.getProducts());
    }

    @Test
    void setProducts() {
        Product product1 = new Product();
        Product product2 = new Product();

        Set<Product> myProducts = new HashSet<>();
        myProducts.add(product1);
        myProducts.add(product2);

        partIn.setProducts(myProducts);
        assertEquals(myProducts, partIn.getProducts());

        partOut.setProducts(myProducts);
        assertEquals(myProducts, partOut.getProducts());
    }

    @Test
    void testToString() {
        String name = "test inhouse part";
        partIn.setName(name);
        assertEquals(name, partIn.toString());

        name = "test outsourced part";
        partOut.setName(name);
        assertEquals(name, partOut.toString());
    }

    @Test
    void testEquals() {
        partIn.setId(1L);
        Part newPartIn = new InhousePart();
        newPartIn.setId(1L);
        assertEquals(partIn, newPartIn);

        partOut.setId(1L);
        Part newPartOut = new OutsourcedPart();
        newPartOut.setId(1L);
        assertEquals(partOut, newPartOut);
    }

    @Test
    void testHashCode() {
        partIn.setId(1L);
        partOut.setId(1L);
        assertEquals(partIn.hashCode(), partOut.hashCode());
    }
}
