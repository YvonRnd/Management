package com.example.erpnext.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestTemplate;

import com.example.erpnext.config.AppConfig;
import com.example.erpnext.model.FrappeSession;

import jakarta.servlet.http.HttpSession;

import java.util.List;

@Controller
public class HomeController {

    private final AppConfig apiConfig;
    private final RestTemplate restTemplate;

    @Autowired
    public HomeController(AppConfig apiConfig, RestTemplate restTemplate) {
        this.apiConfig = apiConfig;
        this.restTemplate = restTemplate;
    }

    @PostMapping("/login")
    public String login(@RequestParam String usr, @RequestParam String pwd, HttpSession session, Model model) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        MultiValueMap<String, String> formData = new LinkedMultiValueMap<>();
        formData.add("usr", usr);
        formData.add("pwd", pwd);

        HttpEntity<MultiValueMap<String, String>> request = new HttpEntity<>(formData, headers);
        String api_login = apiConfig.getFrappeApiUrl() + "/method/login";

        try {
            ResponseEntity<String> response = restTemplate.postForEntity(api_login, request, String.class);
            if (response.getStatusCode() == HttpStatus.OK) {
                List<String> cookies = response.getHeaders().get(HttpHeaders.SET_COOKIE);
                FrappeSession frappeSession = new FrappeSession();
                
                for (String cookie : cookies) {
                    if (cookie.contains("sid=")) {
                        frappeSession.setSid(cookie.split(";")[0].split("=")[1]);
                    }
                    if (cookie.contains("full_name=")) {
                        frappeSession.setFullName(cookie.split(";")[0].split("=")[1]);
                    }
                    if (cookie.contains("user_id=")) {
                        frappeSession.setUserId(cookie.split(";")[0].split("=")[1]);
                    }
                    if (cookie.contains("user_lang=")) {
                        frappeSession.setUserLang(cookie.split(";")[0].split("=")[1]);
                    }
                    if (cookie.contains("system_user=")) {
                        frappeSession.setSystemUser(cookie.split(";")[0].split("=")[1]);
                    }
                }
                
                // Stocker l'objet dans la session (si nécessaire)
                session.setAttribute("frappeSession", frappeSession);
                                
                return "redirect:/home";
            } else {
                model.addAttribute("error", "Identifiants incorrects");
                return "index";
            }
        } catch (Exception e) {
            model.addAttribute("error", "Erreur de connexion au serveur Frappe");
            return "index";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.removeAttribute("frappeSession");
        session.invalidate();
        return "redirect:/";
    }

    
}

