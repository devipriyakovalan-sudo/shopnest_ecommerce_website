// ── AuthRequest.java ─────────────────────────────────────────────────────────
package com.shopnest.dto;
import lombok.Data;
@Data
public class AuthRequest {
    private String email;
    private String password;
}

// ── RegisterRequest.java ──────────────────────────────────────────────────────
// (same package — save as separate file in your IDE)
