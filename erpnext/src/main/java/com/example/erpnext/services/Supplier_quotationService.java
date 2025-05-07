package com.example.erpnext.services;

import java.math.BigDecimal;
import java.util.Date;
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

}
