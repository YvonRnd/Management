package com.example.erpnext.util;

import jakarta.servlet.http.HttpSession;

public class SessionUtils {
    public static boolean isNotAuthenticated(HttpSession session) {
        return session.getAttribute("frappeSession") == null;
    }
}
