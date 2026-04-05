package com.example.demo.controller;

import com.example.demo.model.TouristeSimple;
import com.example.demo.model.User;
import com.example.demo.model.UtilisateurPro;
import com.example.demo.model.enums.RoleType;
import com.example.demo.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/inscrire/touriste")
    public ResponseEntity<?> inscrireTouriste(@RequestBody TouristeSimple touriste) {
        try {
            // On force le rôle pour plus de sécurité
            touriste.setRole(RoleType.TOURISTE);
            return ResponseEntity.ok(authService.inscrire(touriste));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/inscrire/pro")
    public ResponseEntity<?> inscrirePro(@RequestBody UtilisateurPro pro) {
        try {
            pro.setRole(RoleType.TOURISTE_PRO);
            return ResponseEntity.ok(authService.inscrire(pro));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User loginRequest) {
        try {
            User user = authService.connecter(loginRequest.getEmail(), loginRequest.getPassword());
            return ResponseEntity.ok(user); // Connexion réussie
        } catch (Exception e) {
            return ResponseEntity.status(401).body(e.getMessage()); // 401 = Non autorisé
        }
    }

}
