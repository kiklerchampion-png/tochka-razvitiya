package ru.tochkarazvitiya.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;
import ru.tochkarazvitiya.repository.UserRepository;
import ru.tochkarazvitiya.service.*;
import ru.tochkarazvitiya.library.constants.ToolTypes;
import ru.tochkarazvitiya.library.validation.GenerationInput;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class PageController {
    private final RegistrationService registration;
    private final UserRepository users;
    private final AiGenerationService ai;
    private final HistoryService history;

    public PageController(RegistrationService registration, UserRepository users,
                          AiGenerationService ai, HistoryService history) {
        this.registration=registration; this.users=users; this.ai=ai; this.history=history;
    }

    @GetMapping("/") public String home() { return "index"; }
    @GetMapping("/login") public String login() { return "login"; }
    @GetMapping("/register") public String registerPage(Model model) {
        model.addAttribute("name",""); model.addAttribute("email",""); return "register";
    }

    @PostMapping("/register")
    public String register(@RequestParam String name, @RequestParam String email,
                           @RequestParam String password, RedirectAttributes redirect) {
        try {
            if (name.isBlank() || email.isBlank() || password.length()<8)
                throw new IllegalArgumentException("Заполни все поля. Пароль должен содержать не менее 8 символов.");
            registration.register(name,email,password);
            redirect.addFlashAttribute("success","Аккаунт создан. Теперь войди в систему.");
            return "redirect:/login";
        } catch (IllegalArgumentException ex) {
            redirect.addFlashAttribute("error",ex.getMessage());
            return "redirect:/register";
        }
    }

    @GetMapping("/dashboard") public String dashboard(Authentication auth, Model model) {
        var user=users.findByEmail(auth.getName()).orElseThrow();
        model.addAttribute("user",user);
        model.addAttribute("tools",ToolTypes.TITLES);
        model.addAttribute("history",history.list(auth.getName()));
        return "dashboard";
    }

    @GetMapping("/tool/{type}") public String tool(@PathVariable String type, Model model) {
        if ("explain".equals(type)) return "redirect:/tool/materials";
        if (!ToolTypes.TITLES.containsKey(type)) return "redirect:/dashboard";
        model.addAttribute("type",type);
        model.addAttribute("title",ToolTypes.TITLES.get(type));
        model.addAttribute("input",new GenerationInput());
        return "tool";
    }

    @PostMapping("/tool/{type}")
    public String generate(@PathVariable String type, @Valid @ModelAttribute("input") GenerationInput input,
                           BindingResult errors, Authentication auth, Model model) {
        if ("explain".equals(type)) return "redirect:/tool/materials";
        if (!ToolTypes.TITLES.containsKey(type)) return "redirect:/dashboard";
        model.addAttribute("type",type);
        model.addAttribute("title",ToolTypes.TITLES.get(type));
        if (errors.hasErrors()) return "tool";
        try {
            String result=ai.generate(type,input);
            history.save(auth.getName(),type,input.getTopic(),result);
            model.addAttribute("result",result);
        } catch (Exception ex) {
            model.addAttribute("error",ex.getMessage());
        }
        return "tool";
    }

    @PostMapping("/history/{id}/delete")
    public String deleteHistory(@PathVariable Long id, Authentication auth, RedirectAttributes redirect) {
        history.delete(id,auth.getName());
        redirect.addFlashAttribute("success","Запись удалена.");
        return "redirect:/dashboard";
    }
}
