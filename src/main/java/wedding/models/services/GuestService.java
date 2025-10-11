package wedding.models.services;

import wedding.models.dto.GuestDTO;

import java.util.List;

public interface GuestService {

    void create (GuestDTO guest);

    List<GuestDTO> getAll();

    GuestDTO getById(Long id);

    void edit(GuestDTO guest);

    void remove(long guestId);

}
