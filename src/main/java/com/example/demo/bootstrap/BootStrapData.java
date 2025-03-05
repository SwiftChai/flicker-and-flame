package com.example.demo.bootstrap;

import com.example.demo.domain.InhousePart;
import com.example.demo.domain.OutsourcedPart;
import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.repositories.InhousePartRepository;
import com.example.demo.repositories.OutsourcedPartRepository;
import com.example.demo.repositories.PartRepository;
import com.example.demo.repositories.ProductRepository;
import com.example.demo.service.OutsourcedPartService;
import com.example.demo.service.OutsourcedPartServiceImpl;
import com.example.demo.service.ProductService;
import com.example.demo.service.ProductServiceImpl;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 *
 *
 *
 *
 */
@Component
public class BootStrapData implements CommandLineRunner {

    private final PartRepository partRepository;
    private final ProductRepository productRepository;

    private final OutsourcedPartRepository outsourcedPartRepository;
    private final InhousePartRepository inhousePartRepository;

    public BootStrapData(PartRepository partRepository, ProductRepository productRepository, OutsourcedPartRepository outsourcedPartRepository, InhousePartRepository inhousePartRepository) {
        this.partRepository = partRepository;
        this.productRepository = productRepository;
        this.outsourcedPartRepository = outsourcedPartRepository;
        this.inhousePartRepository = inhousePartRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        List<InhousePart> inhouseParts = (List<InhousePart>) inhousePartRepository.findAll();
        long partCount = partRepository.count();
        long productCount = productRepository.count();

        if (partRepository.count() == 0) {
            OutsourcedPart op1 = new OutsourcedPart();
            op1.setCompanyName("Amber and Ember");
            op1.setName("Candle Wick");
            op1.setInv(50);
            op1.setPrice(1.99);
            op1.setId(20l);
            op1.setMinInv(5);
            op1.setMaxInv(100);
            outsourcedPartRepository.save(op1);

            OutsourcedPart op2 = new OutsourcedPart();
            op2.setCompanyName("Wick & Glow");
            op2.setName("Glass Jar");
            op2.setInv(50);
            op2.setPrice(4.99);
            op2.setId(201);
            op2.setMinInv(5);
            op2.setMaxInv(100);
            outsourcedPartRepository.save(op2);


            InhousePart ip1 = new InhousePart();
            ip1.setName("Candle Warmer");
            ip1.setInv(59);
            ip1.setPrice(24.99);
            ip1.setId(301);
            ip1.setMinInv(5);
            ip1.setMaxInv(100);
            inhousePartRepository.save(ip1);

            InhousePart ip2 = new InhousePart();
            ip2.setName("Wick Trimmer");
            ip2.setInv(50);
            ip2.setPrice(2.99);
            ip2.setId(302);
            ip2.setMinInv(5);
            ip2.setMaxInv(100);
            inhousePartRepository.save(ip2);


            InhousePart ip3 = new InhousePart();
            ip3.setName("Tealight Holder");
            ip3.setInv(50);
            ip3.setPrice(3.99);
            ip3.setId(303);
            ip3.setMinInv(5);
            ip3.setMaxInv(100);
            inhousePartRepository.save(ip3);
        }

        if (productRepository.count() == 0) {
            Product vanCandle = new Product("Vanilla Candle", 100.00, 100);
            Product lavCandle = new Product("Lavender Candle", 100.00, 100);
            Product cafeCandle = new Product("Cafe Candle", 100.00, 100);
            Product citrusCandle = new Product("Citrus Candle", 100.00, 100);
            Product mintCandle = new Product("Mint Candle", 100.00, 100);
            productRepository.save(vanCandle);
            productRepository.save(lavCandle);
            productRepository.save(cafeCandle);
            productRepository.save(citrusCandle);
            productRepository.save(mintCandle);


            System.out.println("Started in Bootstrap");
            System.out.println("Number of Products" + productRepository.count());
            System.out.println(productRepository.findAll());
            System.out.println("Number of Parts" + partRepository.count());
            System.out.println(partRepository.findAll());
        }

        }
    }


//        OutsourcedPart o= new OutsourcedPart();
//        o.setCompanyName("Western Governors University");
//        o.setName("out test");
//        o.setInv(5);
//        o.setPrice(20.0);
//        o.setId(100L);
//        outsourcedPartRepository.save(o);
//        OutsourcedPart thePart=null;
//        List<OutsourcedPart> outsourcedParts=(List<OutsourcedPart>) outsourcedPartRepository.findAll();
//        for(OutsourcedPart part:outsourcedParts){
//            if(part.getName().equals("out test"))thePart=part;
//        }
//        OutsourcedPart o= new OutsourcedPart();
//        o.setCompanyName("Western Governors University");
//        o.setName("out test");
//        o.setInv(5);
//        o.setPrice(20.0);
//        o.setId(100L);
//        outsourcedPartRepository.save(o);
//        OutsourcedPart thePart=null;
//        List<OutsourcedPart> outsourcedParts=(List<OutsourcedPart>) outsourcedPartRepository.findAll();
//        for(OutsourcedPart part:outsourcedParts){
//            if(part.getName().equals("out test"))thePart=part;
//        }
