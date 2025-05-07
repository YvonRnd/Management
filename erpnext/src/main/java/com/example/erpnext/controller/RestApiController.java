package com.example.erpnext.controller;

import java.util.List;
import java.util.Vector;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.erpnext.model.FrappeSession;
import com.example.erpnext.model.Purchase_order;
import com.example.erpnext.model.Supplier_quotation;
import com.example.erpnext.services.Purchase_orderService;
import com.example.erpnext.services.Supplier_quotationService;

import jakarta.servlet.http.HttpSession;

@RestController 
@RequestMapping("/api")
public class RestApiController {
    @Autowired
    private Supplier_quotationService supplier_quotationService;

    @Autowired
    private Purchase_orderService purchase_orderService;

    @GetMapping("/filtreSupplier")
    public ResponseEntity<List<Purchase_order>> getBySupplier(@RequestParam String supplier,HttpSession session) {
        try {
            FrappeSession frappeSession = (FrappeSession) session.getAttribute("frappeSession");
            Vector<Purchase_order> orders = purchase_orderService.getPurchaseFiltreSupllier(frappeSession, supplier);
            return ResponseEntity.ok(orders);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/filtreDevis")
    public ResponseEntity<List<Supplier_quotation>> getDevisBySupplier(@RequestParam String supplier,HttpSession session) {
        try {
            FrappeSession frappeSession = (FrappeSession) session.getAttribute("frappeSession");
            Vector<Supplier_quotation> quota = supplier_quotationService.getSupplierQuotationFiltreSupllier(frappeSession, supplier);
            return ResponseEntity.ok(quota);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
