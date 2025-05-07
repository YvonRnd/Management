package com.example.erpnext.services;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.erpnext.config.AppConfig;
import com.example.erpnext.model.FrappeSession;
import com.example.erpnext.model.Purchase_order;

@Service
public class Purchase_orderService {
    private final AppConfig apiConfig;
    private final RestTemplate restTemplate;

    @Autowired
    public Purchase_orderService(AppConfig apiConfig, RestTemplate restTemplate) {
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

    public Vector<Purchase_order> getPurchaseFiltreSupllier(FrappeSession frappeSession, String nameSupplier){
        String sid = frappeSession.getSid();
        String filtreUrls = apiConfig.getFrappeApiUrl() 
            + "/resource/Purchase Order?filters=[[\"supplier\",\"=\",\"" + nameSupplier + "\"]]"
            + "&fields=[\"supplier_name\",\"name\",\"status\",\"total\",\"per_received\",\"per_billed\",\"modified\"]";


        HttpHeaders headers = new HttpHeaders();
        headers.set("Cookie", "sid=" + sid);
        HttpEntity<String> entity = new HttpEntity<>(headers);
        ResponseEntity<Map> response = restTemplate.exchange(filtreUrls, HttpMethod.GET, entity, Map.class);

        if (response != null && response.getBody() != null && response.getBody().containsKey("data")) {
            Vector<Purchase_order> valiny = new Vector<>();
            // Récupération des données et transformation en objets Purchase_order
            List<Map<String, Object>> dataList = (List<Map<String, Object>>) response.getBody().get("data");

            for (Map<String, Object> data : dataList) {
                Purchase_order order = new Purchase_order();

                order.setSupplierName((String) data.get("supplier_name"));
                order.setName((String) data.get("name"));
                order.setStatus((String) data.get("status"));
                order.setTotal(BigDecimal.valueOf((Double) data.get("total")));
                order.setPerReceived(BigDecimal.valueOf((Double) data.get("per_received")));
                order.setPerBilled(BigDecimal.valueOf((Double) data.get("per_billed")));
                order.setModified(parseDate(data.get("modified")));

                valiny.add(order);
            }
            return valiny;
        }
        return new Vector<>();
    }


}
