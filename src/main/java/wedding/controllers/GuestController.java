package wedding.controllers;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import wedding.models.dto.GuestDTO;
import wedding.models.dto.mappers.GuestMapper;
import wedding.models.services.GuestService;

import jakarta.servlet.http.HttpSession;
import java.util.List;

@Controller
@RequestMapping("/guests")
public class GuestController {
    @Autowired
    private GuestService guestService;

    @Autowired
    private GuestMapper guestMapper;

    private boolean isAuthenticated(HttpSession session) {
        Boolean authenticated = (Boolean) session.getAttribute("authenticated");
        return authenticated != null && authenticated;
    }

    @GetMapping
    public String renderIndex(HttpSession session, Model model) {
        if (!isAuthenticated(session)) {
            return "redirect:/login";
        }
        List<GuestDTO> guests = guestService.getAll();
        model.addAttribute("guest", guests);
        model.addAttribute("guestDTO", new GuestDTO()); // Add empty form object
        return "pages/home/index";
    }

    @GetMapping("new")
    public String renderCreateForm(HttpSession session, @ModelAttribute GuestDTO guest, Model model) {
        if (!isAuthenticated(session)) {
            return "redirect:/login";
        }
        List<GuestDTO> guests = guestService.getAll();
        model.addAttribute("guest", guests);
        return "pages/home/index";
    }

    @PostMapping("new")
    public String createGuest(
            HttpSession session,
            @Valid @ModelAttribute GuestDTO guest,
            BindingResult result,
            RedirectAttributes redirectAttributes,
            Model model
    ) {
        if (!isAuthenticated(session)) {
            return "redirect:/login";
        }

        if (result.hasErrors()) {
            List<GuestDTO> guests = guestService.getAll();
            model.addAttribute("guest", guests);
            return "pages/home/index";
        }

        try {
            guestService.create(guest);
            redirectAttributes.addFlashAttribute("success", "Guest created successfully!");
            return "redirect:/home";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "An error occurred while creating the guest: " + e.getMessage());
            return "redirect:/home";
        }
    }

    @GetMapping("{guestId}")
    public String renderDetail(
            HttpSession session,
            @PathVariable long guestId,
            Model model
    ) {
        if (!isAuthenticated(session)) {
            return "redirect:/login";
        }

        GuestDTO guest = guestService.getById(guestId);
        List<GuestDTO> guests = guestService.getAll();
        model.addAttribute("guest", guests);
        model.addAttribute("selectedGuest", guest);

        return "pages/home/index";
    }

    @GetMapping("editovat/{guestId}")
    public String renderEditForm(
            HttpSession session,
            @PathVariable Long guestId,
            Model model
    ) {
        if (!isAuthenticated(session)) {
            return "redirect:/login";
        }

        GuestDTO fetchedGuest = guestService.getById(guestId);
        List<GuestDTO> guests = guestService.getAll();
        model.addAttribute("guest", guests);
        model.addAttribute("editGuest", fetchedGuest);

        return "pages/home/index";
    }

    @PostMapping("editovat/{guestId}")
    public String editGuest(
            HttpSession session,
            @PathVariable long guestId,
            @Valid @ModelAttribute GuestDTO guest,
            BindingResult result,
            RedirectAttributes redirectAttributes,
            Model model
    ) {
        if (!isAuthenticated(session)) {
            return "redirect:/login";
        }

        if (result.hasErrors()) {
            List<GuestDTO> guests = guestService.getAll();
            model.addAttribute("guest", guests);
            model.addAttribute("editGuest", guest);
            return "pages/home/index";
        }

        guest.setGuestId(guestId);
        guestService.edit(guest);
        redirectAttributes.addFlashAttribute("success", "Guest updated successfully!");

        return "redirect:/home";
    }

    @DeleteMapping("/{guestId}")
    public String deleteGuest(
            HttpSession session,
            @PathVariable long guestId,
            RedirectAttributes redirectAttributes
    ) {
        if (!isAuthenticated(session)) {
            return "redirect:/login";
        }

        guestService.remove(guestId);
        redirectAttributes.addFlashAttribute("success", "Guest deleted.");
        return "redirect:/home";
    }
}
