package com.example.erpnext.services;

import java.math.BigDecimal;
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
import com.example.erpnext.model.ItemUpdateRequest;
import com.example.erpnext.model.Supplier_quotation;

@Service
public class Supplier_quotationService {
    private final AppConfig apiConfig;
    private final RestTemplate restTemplate;

    @Autowired
    public Supplier_quotationService(AppConfig apiConfig, RestTemplate restTemplate) {
        this.apiConfig = apiConfig;
        this.restTemplate = restTemplate;
    }

    private Date parseDate(Object dateObj) {
        if (dateObj == null) return null;
        try {
            String dateStr = (String) dateObj;
            return java.sql.Date.valueOf(dateStr); // fonctionne pour "yyyy-MM-dd"
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    public Vector<Supplier_quotation> getSupplierQuotationFiltreSupllier(FrappeSession frappeSession, String nameSupplier){
        String sid = frappeSession.getSid();
        String filtreUrls = apiConfig.getFrappeApiUrl() 
            + "/resource/Supplier Quotation?filters=[[\"supplier\",\"=\",\"" + nameSupplier + "\"]]"
            + "&fields=[\"supplier_name\",\"status\",\"transaction_date\",\"valid_till\",\"grand_total\",\"name\"]";


        HttpHeaders headers = new HttpHeaders();
        headers.set("Cookie", "sid=" + sid);
        HttpEntity<String> entity = new HttpEntity<>(headers);
        ResponseEntity<Map> response = restTemplate.exchange(filtreUrls, HttpMethod.GET, entity, Map.class);

        if (response != null && response.getBody() != null && response.getBody().containsKey("data")) {
            Vector<Supplier_quotation> valiny = new Vector<>();
            List<Map<String, Object>> dataList = (List<Map<String, Object>>) response.getBody().get("data");

            for (Map<String, Object> data : dataList) {
                Supplier_quotation quota = new Supplier_quotation();
                quota.setSupplierName((String) data.get("supplier_name"));
                quota.setName((String) data.get("name"));
                quota.setStatus((String) data.get("status"));
                quota.setGrandTotal(BigDecimal.valueOf((Double) data.get("grand_total")));
                quota.setTransactionDate(parseDate(data.get("transaction_date")));
                quota.setValidTill(parseDate(data.get("valid_till")));
                valiny.add(quota);
            }
            return valiny;
        }
        return new Vector<>();
    }

    public Vector<Map<String, Object>> getItemFiltreSupplierQuotation(FrappeSession frappeSession, String name) {
        String sid = frappeSession.getSid();
        String filtreUrls = apiConfig.getFrappeApiUrl() + "/resource/Supplier Quotation/" + name;

        HttpHeaders headers = new HttpHeaders();
        headers.set("Cookie", "sid=" + sid);
        HttpEntity<String> entity = new HttpEntity<>(headers);
        ResponseEntity<Map> response = restTemplate.exchange(filtreUrls, HttpMethod.GET, entity, Map.class);

        Vector<Map<String, Object>> items = new Vector<>();

        if (response != null && response.getBody() != null && response.getBody().containsKey("data")) {
            Map<String, Object> data = (Map<String, Object>) response.getBody().get("data");

            // Extracting items from the response
            List<Map<String, Object>> itemList = (List<Map<String, Object>>) data.get("items");

            for (Map<String, Object> item : itemList) {
                Map<String, Object> itemDetails = new HashMap<>();
                itemDetails.put("name", item.get("name"));
                itemDetails.put("item_code", item.get("item_code"));
                itemDetails.put("item_name", item.get("item_name"));
                itemDetails.put("qty", item.get("qty"));
                itemDetails.put("rate", item.get("rate"));
                itemDetails.put("amount", item.get("amount"));
                itemDetails.put("description", item.get("description"));

                // Add item details to the vector
                items.add(itemDetails);
            }
        }
        return items;
    }


    public String updateItemPrices(String quotationName, List<ItemUpdateRequest> updates, FrappeSession frappeSession) {
        try {
            String baseUrl = apiConfig.getFrappeApiUrl() + "/resource/Supplier Quotation/" + quotationName;

            HttpHeaders headers = new HttpHeaders();
            headers.set("Cookie", "sid=" + frappeSession.getSid());

            HttpEntity<Void> getEntity = new HttpEntity<>(headers);
            ResponseEntity<Map> response = restTemplate.exchange(baseUrl, HttpMethod.GET, getEntity, Map.class);
            Map<String, Object> data = (Map<String, Object>) response.getBody().get("data");
            List<Map<String, Object>> items = (List<Map<String, Object>>) data.get("items");

            // Modifier les items correspondants
            for (ItemUpdateRequest update : updates) {
                for (Map<String, Object> item : items) {
                    if (update.getItemCode().equals(item.get("item_code"))) {
                        item.put("rate", update.getNewRate());
                        break;
                    }
                }
            }

            // Préparer la mise à jour
            Map<String, Object> updateBody = new HashMap<>();
            updateBody.put("items", items);
            updateBody.put("docstatus", 1);

            HttpEntity<Map<String, Object>> updateEntity = new HttpEntity<>(updateBody, headers);
            ResponseEntity<String> updateResponse = restTemplate.exchange(baseUrl, HttpMethod.PUT, updateEntity, String.class);

            return updateResponse.getBody();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Erreur lors de la mise à jour des prix des articles");
        }
    }

}
