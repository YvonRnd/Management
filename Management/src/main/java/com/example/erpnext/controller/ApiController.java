package com.example.erpnext.controller;

import java.util.List;
import java.util.Map;
import java.util.Vector;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.erpnext.model.FrappeSession;
import com.example.erpnext.model.ItemUpdateRequest;
import com.example.erpnext.model.Purchase_invoice;
import com.example.erpnext.model.Purchase_order;
import com.example.erpnext.model.Supplier_quotation;
import com.example.erpnext.services.Purchase_invoiceService;
import com.example.erpnext.services.Purchase_orderService;
import com.example.erpnext.services.Supplier_quotationService;

import jakarta.servlet.http.HttpSession;

@RestController 
@RequestMapping("/api")
public class ApiController {
    @Autowired
    private Supplier_quotationService supplier_quotationService;

    @Autowired
    private Purchase_orderService purchase_orderService;

    @Autowired
    private Purchase_invoiceService purchase_invoiceService;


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

    @GetMapping("/AllFacture")
    public ResponseEntity<List<Purchase_invoice>> getAllFacture(HttpSession session) {
        try {
            FrappeSession frappeSession = (FrappeSession) session.getAttribute("frappeSession");
            Vector<Purchase_invoice> facture = purchase_invoiceService.getAllPurchaseInvoices(frappeSession);
            return ResponseEntity.ok(facture);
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

    @GetMapping("/ItemsBySupQuota")
    public ResponseEntity<Vector<Map<String, Object>>> getItemsBySupQuota(@RequestParam String name,HttpSession session) {
        try {
            FrappeSession frappeSession = (FrappeSession) session.getAttribute("frappeSession");
            Vector<Map<String, Object>> quota = supplier_quotationService.getItemFiltreSupplierQuotation(frappeSession, name);
            return ResponseEntity.ok(quota);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PutMapping("/updateItemsPrices")
    public ResponseEntity<String> updateItemsPrices(@RequestParam String quotationName, @RequestBody List<ItemUpdateRequest> updates, HttpSession session) {
        try {
            // Récupérer la session Frappe
            FrappeSession frappeSession = (FrappeSession) session.getAttribute("frappeSession");
            String response = supplier_quotationService.updateItemPrices(quotationName, updates, frappeSession);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Erreur lors de la mise à jour des prix");
        }
    }

    @PostMapping("/paymentEntry")
    public ResponseEntity<String> paymentEntry(@RequestBody Map<String, Object> data, HttpSession session) {
        try {
            // Récupérer la session Frappe
            FrappeSession frappeSession = (FrappeSession) session.getAttribute("frappeSession");
            String response = purchase_invoiceService.processPayment(data, frappeSession);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Erreur lors de l'envoi du paiement");
        }
    }


}
