package com.example.demo.bootstrap;

import com.example.demo.domain.OutsourcedPart;
import com.example.demo.domain.Product;
import com.example.demo.repositories.OutsourcedPartRepository;
import com.example.demo.repositories.PartRepository;
import com.example.demo.repositories.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class BootStrapData implements CommandLineRunner {

    private final PartRepository partRepository;
    private final ProductRepository productRepository;
    private final OutsourcedPartRepository outsourcedPartRepository;

    public BootStrapData(
            PartRepository partRepository,
            ProductRepository productRepository,
            OutsourcedPartRepository outsourcedPartRepository
    ) {
        this.partRepository = partRepository;
        this.productRepository = productRepository;
        this.outsourcedPartRepository = outsourcedPartRepository;
    }

    @Override
    public void run(String... args) {

        // Requirement E: Only seed sample inventory if BOTH lists are empty (prevents overwriting/duplicates)
        if (partRepository.count() > 0 || productRepository.count() > 0) {
            return;
        }

        // ---------------------------
        // 5 PARTS (JHS Components)
        // ---------------------------
        OutsourcedPart pedalSwitch = new OutsourcedPart();
        pedalSwitch.setName("Pedal Switch");
        pedalSwitch.setCompanyName("JHS Pedals");
        pedalSwitch.setInv(25);
        pedalSwitch.setPrice(4.99);

        OutsourcedPart pedalBoxes = new OutsourcedPart();
        pedalBoxes.setName("Pedal Boxes");
        pedalBoxes.setCompanyName("JHS Pedals");
        pedalBoxes.setInv(20);
        pedalBoxes.setPrice(6.49);

        OutsourcedPart enclosure = new OutsourcedPart();
        enclosure.setName("Enclosure");
        enclosure.setCompanyName("JHS Pedals");
        enclosure.setInv(15);
        enclosure.setPrice(12.99);

        // “Multi-pack” parts to align with the task note about Set duplicates
        OutsourcedPart guitarPick3Pack = new OutsourcedPart();
        guitarPick3Pack.setName("Guitar Pick (3-pack)");
        guitarPick3Pack.setCompanyName("JHS Pedals");
        guitarPick3Pack.setInv(40);
        guitarPick3Pack.setPrice(2.99);

        OutsourcedPart pedalKnobs2Pack = new OutsourcedPart();
        pedalKnobs2Pack.setName("Pedal Knobs (2-pack)");
        pedalKnobs2Pack.setCompanyName("JHS Pedals");
        pedalKnobs2Pack.setInv(30);
        pedalKnobs2Pack.setPrice(3.49);

        outsourcedPartRepository.save(pedalSwitch);
        outsourcedPartRepository.save(pedalBoxes);
        outsourcedPartRepository.save(enclosure);
        outsourcedPartRepository.save(guitarPick3Pack);
        outsourcedPartRepository.save(pedalKnobs2Pack);

        // ---------------------------
        // 5 PRODUCTS (JHS Pedals)
        // ---------------------------
        Product morningGlory = new Product("JHS Morning Glory", 199.00, 5);
        Product sweetTea = new Product("JHS Sweet Tea", 229.00, 5);
        Product angryCharlie = new Product("JHS Angry Charlie", 199.00, 5);
        Product fireFly = new Product("JHS FireFly", 179.00, 5);
        Product unicorn = new Product("JHS Unicorn", 219.00, 5);

        productRepository.save(morningGlory);
        productRepository.save(sweetTea);
        productRepository.save(angryCharlie);
        productRepository.save(fireFly);
        productRepository.save(unicorn);

        System.out.println("Seeded JHS Pedals sample inventory (5 parts, 5 products).");
    }
}
