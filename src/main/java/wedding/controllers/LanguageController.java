package wedding.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.LocaleResolver;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.Locale;

@Controller
public class LanguageController {

    @Autowired
    private LocaleResolver localeResolver;

    @GetMapping("/language")
    public String changeLanguage(@RequestParam("lang") String language,
                               HttpServletRequest request,
                               HttpServletResponse response) {
        // Set the locale based on the language parameter
        Locale locale;
        switch (language.toLowerCase()) {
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

        // Apply the locale change
        localeResolver.setLocale(request, response, locale);

        // Redirect back to the referring page or home if no referer
        String referer = request.getHeader("Referer");
        if (referer != null && !referer.isEmpty()) {
            // Remove any existing lang parameter from the referer URL
            String cleanReferer = referer.replaceAll("[?&]lang=[^&]*", "");
            return "redirect:" + cleanReferer;
        }

        return "redirect:/home";
    }
}
