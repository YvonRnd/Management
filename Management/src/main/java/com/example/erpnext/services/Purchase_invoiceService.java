package com.example.erpnext.services;

import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalTime;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.erpnext.config.AppConfig;
import com.example.erpnext.model.FrappeSession;
import com.example.erpnext.model.Purchase_invoice;

@Service
public class Purchase_invoiceService {
    private final AppConfig apiConfig;
    private final RestTemplate restTemplate;

    @Autowired
    public Purchase_invoiceService(AppConfig apiConfig, RestTemplate restTemplate) {
        this.apiConfig = apiConfig;
        this.restTemplate = restTemplate;
    }

    private Date parseDate(Object dateObj) {
        if (dateObj == null) return null;
        try {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse((String) dateObj);
        } catch (ParseException e) {
            return null;
        }
    }

    private int toInt(Object obj) {
        if (obj instanceof Number) return ((Number) obj).intValue();
        if (obj instanceof String) return Integer.parseInt((String) obj);
        return 0;
    }

    private LocalTime parseTime(Object obj) {
        if (obj == null) return null;
        try {
            return LocalTime.parse(obj.toString());
        } catch (Exception e) {
            return null;
        }
    }

    private boolean toBoolean(Object obj) {
        return obj != null && Boolean.parseBoolean(obj.toString());
    }

    public Vector<Purchase_invoice> getAllPurchaseInvoices(FrappeSession frappeSession){
        String sid = frappeSession.getSid();
        String suppliersUrl = apiConfig.getFrappeApiUrl() + "/resource/Purchase Invoice?fields=[\"*\"]";

        HttpHeaders headers = new HttpHeaders();
        headers.set("Cookie", "sid=" + sid);
        HttpEntity<String> entity = new HttpEntity<>(headers);

        ResponseEntity<Map> response = restTemplate.exchange(suppliersUrl, HttpMethod.GET, entity, Map.class);

        if (response != null && response.getBody() != null && response.getBody().containsKey("data")) {
            List<Map<String, Object>> facturesData = (List<Map<String, Object>>) response.getBody().get("data");

            Vector<Purchase_invoice> valiny = new Vector<>();
            for (Map<String, Object> factureData : facturesData) {
                Purchase_invoice temp = new Purchase_invoice();
                    temp.setName((String) factureData.get("name"));
                    temp.setStatus((String) factureData.get("status"));
                    temp.setCreation(parseDate(factureData.get("creation")));
                    temp.setModified(parseDate(factureData.get("modified")));
                    temp.setModifiedBy((String) factureData.get("modified_by"));
                    temp.setOwner((String) factureData.get("owner"));
                    temp.setDocstatus(toInt(factureData.get("docstatus")));
                    temp.setIdx(toInt(factureData.get("idx")));
                    temp.setTitle((String) factureData.get("title"));
                    temp.setNamingSeries((String) factureData.get("naming_series"));
                    temp.setSupplier((String) factureData.get("supplier"));
                    temp.setSupplierName((String) factureData.get("supplier_name"));
                    temp.setTaxId((String) factureData.get("tax_id"));
                    temp.setCompany((String) factureData.get("company"));
                    temp.setPostingDate(parseDate(factureData.get("posting_date")));
                    temp.setPostingTime(parseTime(factureData.get("posting_time")));
                    temp.setSetPostingTime(toBoolean(factureData.get("set_posting_time")));
                    temp.setDueDate(parseDate(factureData.get("due_date")));
                    temp.setPaid(toBoolean(factureData.get("is_paid")));
                    temp.setReturn(toBoolean(factureData.get("is_return")));
                    temp.setReturnAgainst((String) factureData.get("return_against"));
                    temp.setUpdateOutstandingForSelf(toBoolean(factureData.get("update_outstanding_for_self")));
                    temp.setUpdateBilledAmountInPurchaseOrder(toBoolean(factureData.get("update_billed_amount_in_purchase_order")));
                    temp.setUpdateBilledAmountInPurchaseReceipt(toBoolean(factureData.get("update_billed_amount_in_purchase_receipt")));
                    temp.setApplyTds(toBoolean(factureData.get("apply_tds")));
                    temp.setTaxWithholdingCategory((String) factureData.get("tax_withholding_category"));
                    temp.setAmendedFrom((String) factureData.get("amended_from"));
                    temp.setBillNo((String) factureData.get("bill_no"));
                    temp.setBillDate(parseDate(factureData.get("bill_date")));
                    temp.setCostCenter((String) factureData.get("cost_center"));
                    temp.setProject((String) factureData.get("project"));
                    temp.setCurrency((String) factureData.get("currency"));
                    temp.setConversionRate(BigDecimal.valueOf((Double)factureData.get("conversion_rate")));
                    temp.setUseTransactionDateExchangeRate(toBoolean(factureData.get("use_transaction_date_exchange_rate")));
                    temp.setBuyingPriceList((String) factureData.get("buying_price_list"));
                    temp.setPriceListCurrency((String) factureData.get("price_list_currency"));
                    temp.setPlcConversionRate(BigDecimal.valueOf((Double)factureData.get("plc_conversion_rate")));
                    temp.setIgnorePricingRule(toBoolean(factureData.get("ignore_pricing_rule")));
                    temp.setScanBarcode((String) factureData.get("scan_barcode"));
                    temp.setUpdateStock(toBoolean(factureData.get("update_stock")));
                    temp.setSetWarehouse((String) factureData.get("set_warehouse"));
                    temp.setSetFromWarehouse((String) factureData.get("set_from_warehouse"));
                    temp.setSubcontracted(toBoolean(factureData.get("is_subcontracted")));
                    temp.setRejectedWarehouse((String) factureData.get("rejected_warehouse"));
                    temp.setSupplierWarehouse((String) factureData.get("supplier_warehouse"));
                    temp.setTotalQty(BigDecimal.valueOf((Double)factureData.get("total_qty")));
                    temp.setTotalNetWeight(BigDecimal.valueOf((Double)factureData.get("total_net_weight")));
                    temp.setGrandTotal(BigDecimal.valueOf((Double)factureData.get("grand_total")));
                    temp.setPaidAmount(BigDecimal.valueOf((Double)factureData.get("paid_amount")));
                    temp.setOutstandingAmount(BigDecimal.valueOf((Double)factureData.get("outstanding_amount")));
                valiny.add(temp);
            }
            return valiny;
        }
        return new Vector<>();
    }


    public String processPayment(Map<String, Object> data, FrappeSession frappeSession) {
        try {
            // Extraction des données reçues
            String referenceName = (String) data.get("name");
            String party = (String) data.get("party");
            double montant = Double.parseDouble(data.get("montant").toString());
            String paidFrom = (String) data.get("paidFrom");
            String paidTo = (String) data.get("paidTo");

            // Construire le corps de la requête
            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("docstatus", 1);
            requestBody.put("doctype", "Payment Entry");
            requestBody.put("payment_type", "Pay");
            requestBody.put("party_type", "Supplier");
            requestBody.put("party", party);
            requestBody.put("paid_from", paidFrom);
            requestBody.put("paid_to", paidTo);
            requestBody.put("paid_amount", montant);
            requestBody.put("received_amount", montant);

            // Liste des références (tableau dans JSON)
            Map<String, Object> reference = new HashMap<>();
            reference.put("reference_doctype", "Purchase Invoice");
            reference.put("reference_name", referenceName);
            reference.put("allocated_amount", montant);

            requestBody.put("references", List.of(reference));

            // Authentification avec la session Frappe
            String baseUrl = apiConfig.getFrappeApiUrl() + "/resource/Payment Entry";

            HttpHeaders headers = new HttpHeaders();
            headers.set("Cookie", "sid=" + frappeSession.getSid());

            HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);

            // Appel POST
            ResponseEntity<String> response = restTemplate.exchange(baseUrl, HttpMethod.POST, entity, String.class);

            return response.getBody();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Erreur lors de l'envoi du paiement");
        }
    }
}
