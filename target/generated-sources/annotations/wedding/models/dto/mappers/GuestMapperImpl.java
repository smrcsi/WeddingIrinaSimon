package wedding.models.dto.mappers;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import wedding.data.entities.GuestEntity;
import wedding.models.dto.GuestDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-12T21:59:18+0200",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.16 (Eclipse Adoptium)"
)
@Component
public class GuestMapperImpl implements GuestMapper {

    @Override
    public GuestEntity toEntity(GuestDTO source) {
        if ( source == null ) {
            return null;
        }

        GuestEntity guestEntity = new GuestEntity();

        guestEntity.setGuestId( source.getGuestId() );
        guestEntity.setGuest1( source.getGuest1() );
        guestEntity.setAttending( source.getAttending() );
        guestEntity.setGuest2( source.getGuest2() );
        guestEntity.setKidsAmount( source.getKidsAmount() );
        guestEntity.setFoodRestrictions( source.getFoodRestrictions() );
        guestEntity.setAdditionalComment( source.getAdditionalComment() );
        guestEntity.setEmail( source.getEmail() );

        return guestEntity;
    }

    @Override
    public GuestDTO toDTO(GuestEntity source) {
        if ( source == null ) {
            return null;
        }

        GuestDTO guestDTO = new GuestDTO();

        guestDTO.setGuestId( source.getGuestId() );
        guestDTO.setGuest1( source.getGuest1() );
        guestDTO.setGuest2( source.getGuest2() );
        guestDTO.setEmail( source.getEmail() );
        guestDTO.setKidsAmount( source.getKidsAmount() );
        guestDTO.setAttending( source.isAttending() );
        guestDTO.setFoodRestrictions( source.getFoodRestrictions() );
        guestDTO.setAdditionalComment( source.getAdditionalComment() );

        return guestDTO;
    }

    @Override
    public void updateGuestDTO(GuestDTO source, GuestDTO target) {
        if ( source == null ) {
            return;
        }

        target.setGuestId( source.getGuestId() );
        target.setGuest1( source.getGuest1() );
        target.setGuest2( source.getGuest2() );
        target.setEmail( source.getEmail() );
        target.setKidsAmount( source.getKidsAmount() );
        target.setAttending( source.getAttending() );
        target.setFoodRestrictions( source.getFoodRestrictions() );
        target.setAdditionalComment( source.getAdditionalComment() );
    }

    @Override
    public List<GuestDTO> guestsToGuestsDTO(List<GuestEntity> guests) {
        if ( guests == null ) {
            return null;
        }

        List<GuestDTO> list = new ArrayList<GuestDTO>( guests.size() );
        for ( GuestEntity guestEntity : guests ) {
            list.add( toDTO( guestEntity ) );
        }

        return list;
    }

    @Override
    public List<GuestEntity> guestsDTOToGuests(List<GuestDTO> guestsDTO) {
        if ( guestsDTO == null ) {
            return null;
        }

        List<GuestEntity> list = new ArrayList<GuestEntity>( guestsDTO.size() );
        for ( GuestDTO guestDTO : guestsDTO ) {
            list.add( toEntity( guestDTO ) );
        }

        return list;
    }
}
