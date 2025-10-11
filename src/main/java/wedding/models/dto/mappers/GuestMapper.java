package wedding.models.dto.mappers;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import wedding.data.entities.GuestEntity;
import wedding.models.dto.GuestDTO;

import java.util.List;

@Mapper(componentModel = "spring")
public interface GuestMapper {
    GuestEntity toEntity(GuestDTO source);
    GuestDTO toDTO(GuestEntity source);

    void updateGuestDTO(GuestDTO source, @MappingTarget GuestDTO target);

    default void updateGuestEntity(GuestDTO source, GuestEntity target) {
        target.setGuest1(source.getGuest1());
        target.setGuest2(source.getGuest2());
        target.setEmail(source.getEmail());
        target.setKidsAmount(source.getKidsAmount());
        target.setAttending(source.getAttending());
        target.setFoodRestrictions(source.getFoodRestrictions());
        target.setAdditionalComment(source.getAdditionalComment());
    }

    List<GuestDTO> guestsToGuestsDTO(List<GuestEntity> guests);
    List<GuestEntity> guestsDTOToGuests(List<GuestDTO> guestsDTO);
}
