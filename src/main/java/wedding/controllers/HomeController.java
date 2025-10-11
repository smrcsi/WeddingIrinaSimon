package wedding.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import wedding.models.dto.GuestDTO;
import wedding.models.services.GuestService;

import java.util.List;

@Controller
public class HomeController {

    @Autowired
    private GuestService guestService;

    @GetMapping("/")
    public String home(Model model) {
        List<GuestDTO> guests = guestService.getAll();
        model.addAttribute("guest", guests); // Keep as "guest" to match template
        model.addAttribute("guestDTO", new GuestDTO()); // For RSVP form binding
        return "pages/home/index";
    }
}
