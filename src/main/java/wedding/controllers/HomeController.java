package wedding.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.LocaleResolver;
import wedding.models.dto.GuestDTO;
import wedding.models.services.GuestService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.List;
import java.util.Locale;

@Controller
public class HomeController {

    @Autowired
    private GuestService guestService;

    @Autowired
    private LocaleResolver localeResolver;

    @GetMapping("/")
    public String index(HttpSession session) {
        // Check if user is authenticated
        Boolean authenticated = (Boolean) session.getAttribute("authenticated");
        if (authenticated == null || !authenticated) {
            return "redirect:/login";
        }
        return "redirect:/home";
    }

    @GetMapping("/home")
    public String home(HttpSession session, Model model) {
        // Check if user is authenticated
        Boolean authenticated = (Boolean) session.getAttribute("authenticated");
        if (authenticated == null || !authenticated) {
            return "redirect:/login";
        }

        List<GuestDTO> guests = guestService.getAll();
        model.addAttribute("guest", guests); // Keep as "guest" to match template
        model.addAttribute("guestDTO", new GuestDTO()); // For RSVP form binding
        return "pages/home/index";
    }

    @GetMapping("/changeLanguage")
    public String changeLanguage(@RequestParam("lang") String language,
                                 HttpServletRequest request,
                                 HttpServletResponse response) {
        // Validate language parameter
        Locale locale;
        switch (language) {
            case "cs":
                locale = new Locale("cs");
                break;
            case "it":
                locale = new Locale("it");
                break;
            case "ro":
                locale = new Locale("ro");
                break;
            case "en":
            default:
                locale = Locale.ENGLISH;
                break;
        }

        // Set the locale
        localeResolver.setLocale(request, response, locale);

        // Redirect back to the referring page or home
        String referer = request.getHeader("Referer");
        if (referer != null && !referer.isEmpty()) {
            return "redirect:" + referer;
        }
        return "redirect:/home";
    }
}
