package wedding.models.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import wedding.data.entities.GuestEntity;
import wedding.data.repositories.GuestRepository;
import wedding.models.dto.GuestDTO;
import wedding.models.dto.mappers.GuestMapper;

import java.util.List;
import java.util.stream.StreamSupport;

@Service
public class GuestServiceImpl implements   GuestService {

    @Autowired
    private GuestRepository guestRepository;

    @Autowired
    private GuestMapper guestMapper;

    @Override
    public void create(GuestDTO guest) {
        GuestEntity guestEntity = guestMapper.toEntity(guest);

        guestRepository.save(guestEntity);
    }

    @Override
    public List<GuestDTO> getAll() {
        return StreamSupport.stream(guestRepository.findAll().spliterator(), false)
                .map(guestMapper::toDTO)
                .toList();
    }

    @Override
    public GuestDTO getById(Long guestId) {
        GuestEntity fetchedEntity = getGuestOrThrow(guestId);
        return guestMapper.toDTO(fetchedEntity);
    }

    @Override
    public void edit(GuestDTO guest) {
        GuestEntity fetchedGuest = getGuestOrThrow(guest.getGuestId());

        guestMapper.updateGuestEntity(guest, fetchedGuest);
        guestRepository.save(fetchedGuest);

    }

    @Override
    public void remove(long guestId) {
        GuestEntity guestEntity = getGuestOrThrow(guestId);
        guestRepository.delete(guestEntity);
    }

    private GuestEntity getGuestOrThrow(long guestId) {
        return guestRepository.findById(guestId)
                .orElseThrow(() -> new IllegalArgumentException("No such guest with id: " + guestId));
    }
}
