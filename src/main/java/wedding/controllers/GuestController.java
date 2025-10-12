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

import java.util.List;

@Controller
@RequestMapping("/guests")
public class GuestController {
    @Autowired
    private GuestService guestService;

    @Autowired
    private GuestMapper guestMapper;

    @GetMapping
    public String renderIndex(Model model) {
        List<GuestDTO> guests = guestService.getAll();
        model.addAttribute("guest", guests);
        model.addAttribute("guestDTO", new GuestDTO()); // Add empty form object
        return "pages/home/index";
    }

    @GetMapping("new")
    public String renderCreateForm(@ModelAttribute GuestDTO guest, Model model) {
        List<GuestDTO> guests = guestService.getAll();
        model.addAttribute("guest", guests);
        return "pages/home/index";
    }

    @PostMapping("new")
    public String createGuest(
            @Valid @ModelAttribute GuestDTO guest,
            BindingResult result,
            RedirectAttributes redirectAttributes,
            Model model
    ) {
        if (result.hasErrors()) {
            List<GuestDTO> guests = guestService.getAll();
            model.addAttribute("guest", guests);
            return "pages/home/index";
        }

//        guestService.create(guest);
//        redirectAttributes.addFlashAttribute("success", "Guest created successfully!");

        try {
            guestService.create(guest);
            redirectAttributes.addFlashAttribute("success", "Guest created successfully!");
            return "redirect:/";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "An error occurred while creating the guest: " + e.getMessage());
            return "redirect:/";
        }
    }

    @GetMapping("{guestId}")
    public String renderDetail(
            @PathVariable long guestId,
            Model model
    ) {
        GuestDTO guest = guestService.getById(guestId);
        List<GuestDTO> guests = guestService.getAll();
        model.addAttribute("guest", guests);
        model.addAttribute("selectedGuest", guest);

        return "pages/home/index";
    }

    @GetMapping("editovat/{guestId}")
    public String renderEditForm(
            @PathVariable Long guestId,
            Model model
    ) {
        GuestDTO fetchedGuest = guestService.getById(guestId);
        List<GuestDTO> guests = guestService.getAll();
        model.addAttribute("guest", guests);
        model.addAttribute("editGuest", fetchedGuest);

        return "pages/home/index";
    }

    @PostMapping("editovat/{guestId}")
    public String editGuest(
            @PathVariable long guestId,
            @Valid @ModelAttribute GuestDTO guest,
            BindingResult result,
            RedirectAttributes redirectAttributes,
            Model model
    ) {
        if (result.hasErrors()) {
            List<GuestDTO> guests = guestService.getAll();
            model.addAttribute("guest", guests);
            model.addAttribute("editGuest", guest);
            return "pages/home/index";
        }

        guest.setGuestId(guestId);
        guestService.edit(guest);
        redirectAttributes.addFlashAttribute("success", "Guest updated successfully!");

        return "redirect:/";
    }

    @DeleteMapping("/{guestId}")
    public String deleteGuest(
            @PathVariable long guestId,
            RedirectAttributes redirectAttributes
    ) {
        guestService.remove(guestId);
        redirectAttributes.addFlashAttribute("success", "Guest deleted.");
        return "redirect:/";
    }
}
