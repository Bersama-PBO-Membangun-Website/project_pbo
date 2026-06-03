package com.Handpone.Inventaris.controller;

import java.util.Random;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.Handpone.Inventaris.entity.AppUser;
import com.Handpone.Inventaris.repository.AppUserRepository;

import jakarta.servlet.http.HttpSession;

@Controller
public class AuthController {

    private final AppUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(AppUserRepository appUserRepository,
                          PasswordEncoder passwordEncoder) {
        this.appUserRepository = appUserRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/login")
    public String loginPage() {
        return "auth/login";
    }

    @GetMapping("/register")
    public String registerPage() {
        return "auth/register";
    }

    @PostMapping("/register")
    public String registerStepOne(@RequestParam String username,
                                  @RequestParam String email,
                                  @RequestParam String password,
                                  @RequestParam String confirmPassword,
                                  HttpSession session,
                                  RedirectAttributes redirectAttributes) {

        if (!password.equals(confirmPassword)) {
            redirectAttributes.addFlashAttribute("error", "Password dan konfirmasi password tidak sama!");
            return "redirect:/register";
        }

        if (appUserRepository.existsByUsername(username)) {
            redirectAttributes.addFlashAttribute("error", "Username sudah digunakan!");
            return "redirect:/register";
        }

        if (appUserRepository.existsByEmail(email)) {
            redirectAttributes.addFlashAttribute("error", "Email sudah digunakan!");
            return "redirect:/register";
        }

        String code = generateCode();

        session.setAttribute("register_username", username);
        session.setAttribute("register_email", email);
        session.setAttribute("register_password", password);
        session.setAttribute("register_code", code);

        redirectAttributes.addFlashAttribute("success", "Kode verifikasi berhasil dibuat.");
        redirectAttributes.addFlashAttribute("demoCode", code);

        return "redirect:/register/verify";
    }

    @GetMapping("/register/verify")
    public String registerVerifyPage() {
        return "auth/register-verify";
    }

    @PostMapping("/register/verify")
    public String registerStepTwo(@RequestParam String code,
                                  HttpSession session,
                                  RedirectAttributes redirectAttributes) {

        String sessionCode = (String) session.getAttribute("register_code");
        String username = (String) session.getAttribute("register_username");
        String email = (String) session.getAttribute("register_email");
        String password = (String) session.getAttribute("register_password");

        if (sessionCode == null || username == null || email == null || password == null) {
            redirectAttributes.addFlashAttribute("error", "Session register habis. Silakan register ulang.");
            return "redirect:/register";
        }

        if (!sessionCode.equals(code)) {
            redirectAttributes.addFlashAttribute("error", "Kode verifikasi salah!");
            redirectAttributes.addFlashAttribute("demoCode", sessionCode);
            return "redirect:/register/verify";
        }

        AppUser user = new AppUser();
        user.setUsername(username);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));
        user.setRole("USER");

        appUserRepository.save(user);

        session.removeAttribute("register_username");
        session.removeAttribute("register_email");
        session.removeAttribute("register_password");
        session.removeAttribute("register_code");

        redirectAttributes.addFlashAttribute("success", "Register berhasil. Silakan login.");
        return "redirect:/login";
    }

    @GetMapping("/forgot-password")
    public String forgotPasswordPage() {
        return "auth/forgot-password";
    }

    @PostMapping("/forgot-password")
    public String forgotPasswordStepOne(@RequestParam String email,
                                        HttpSession session,
                                        RedirectAttributes redirectAttributes) {

        AppUser user = appUserRepository.findByEmail(email).orElse(null);

        if (user == null) {
            redirectAttributes.addFlashAttribute("error", "Email tidak ditemukan!");
            return "redirect:/forgot-password";
        }

        String code = generateCode();

        session.setAttribute("forgot_email", email);
        session.setAttribute("forgot_code", code);
        session.setAttribute("forgot_verified", false);

        redirectAttributes.addFlashAttribute("success", "Kode verifikasi berhasil dibuat.");
        redirectAttributes.addFlashAttribute("demoCode", code);

        return "redirect:/forgot-password/verify";
    }

    @GetMapping("/forgot-password/verify")
    public String forgotPasswordVerifyPage() {
        return "auth/forgot-password-verify";
    }

    @PostMapping("/forgot-password/verify")
    public String forgotPasswordStepTwo(@RequestParam String code,
                                        HttpSession session,
                                        RedirectAttributes redirectAttributes) {

        String sessionCode = (String) session.getAttribute("forgot_code");

        if (sessionCode == null) {
            redirectAttributes.addFlashAttribute("error", "Session habis. Silakan ulangi.");
            return "redirect:/forgot-password";
        }

        if (!sessionCode.equals(code)) {
            redirectAttributes.addFlashAttribute("error", "Kode verifikasi salah!");
            redirectAttributes.addFlashAttribute("demoCode", sessionCode);
            return "redirect:/forgot-password/verify";
        }

        session.setAttribute("forgot_verified", true);

        return "redirect:/forgot-password/reset";
    }

    @GetMapping("/forgot-password/reset")
    public String resetPasswordPage(HttpSession session,
                                    RedirectAttributes redirectAttributes) {

        Boolean verified = (Boolean) session.getAttribute("forgot_verified");

        if (verified == null || !verified) {
            redirectAttributes.addFlashAttribute("error", "Verifikasi kode terlebih dahulu!");
            return "redirect:/forgot-password";
        }

        return "auth/reset-password";
    }

    @PostMapping("/forgot-password/reset")
    public String resetPassword(@RequestParam String password,
                                @RequestParam String confirmPassword,
                                HttpSession session,
                                RedirectAttributes redirectAttributes) {

        Boolean verified = (Boolean) session.getAttribute("forgot_verified");
        String email = (String) session.getAttribute("forgot_email");

        if (verified == null || !verified || email == null) {
            redirectAttributes.addFlashAttribute("error", "Session reset password habis.");
            return "redirect:/forgot-password";
        }

        if (!password.equals(confirmPassword)) {
            redirectAttributes.addFlashAttribute("error", "Password dan konfirmasi password tidak sama!");
            return "redirect:/forgot-password/reset";
        }

        AppUser user = appUserRepository.findByEmail(email).orElse(null);

        if (user == null) {
            redirectAttributes.addFlashAttribute("error", "User tidak ditemukan!");
            return "redirect:/forgot-password";
        }

        user.setPassword(passwordEncoder.encode(password));
        appUserRepository.save(user);

        session.removeAttribute("forgot_email");
        session.removeAttribute("forgot_code");
        session.removeAttribute("forgot_verified");

        redirectAttributes.addFlashAttribute("success", "Password berhasil diubah. Silakan login.");
        return "redirect:/login";
    }

    private String generateCode() {
        Random random = new Random();
        int number = 100000 + random.nextInt(900000);
        return String.valueOf(number);
    }
}