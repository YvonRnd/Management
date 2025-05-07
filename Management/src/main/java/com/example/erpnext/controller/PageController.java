package com.example.erpnext.controller;

import java.util.Vector;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.erpnext.model.FrappeSession;
import com.example.erpnext.model.Supplier;
import com.example.erpnext.services.SupplierService;
import com.example.erpnext.util.SessionUtils;

import jakarta.servlet.http.HttpSession;

@Controller
public class PageController {

    @Autowired
    private SupplierService supplierService;

    @GetMapping("/")
    public String index(Model model) {
        return "index";
    }

    @GetMapping("/home")
    public String home(HttpSession session, Model model) {
        if (SessionUtils.isNotAuthenticated(session)) {
            return "redirect:/";
        }
        model.addAttribute("sidebar", "Home");
        return "Home/home";
    }

    @GetMapping("/fournisseur")
    public String view_fournisseur(HttpSession session,Model model) {
        if (SessionUtils.isNotAuthenticated(session)) {
            return "redirect:/";
        }
        FrappeSession frappeSession = (FrappeSession) session.getAttribute("frappeSession");
        model.addAttribute("sidebar", "Fournisseur");
        Vector<Supplier> suppliers = supplierService.getAllSuppliers(frappeSession);
        model.addAttribute("Suppliers",suppliers);
        return "Fournisseur/fournisseur";
    }

    @GetMapping("/facture")
    public String view_facture(HttpSession session,Model model) {
        if (SessionUtils.isNotAuthenticated(session)) {
            return "redirect:/";
        }
        model.addAttribute("sidebar", "Facture");
        return "Facture/facture";
    }


}
