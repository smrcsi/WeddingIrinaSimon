package wedding.data.entities;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class GuestEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long guestId; // Changed from long to Long

    @Column(nullable = false)
    private String guest1;

    @Column
    private String guest2;

    @Column
    private String email;

    @Column
    private Integer kidsAmount; // Changed from int to Integer

    @Column
    private Boolean attending; // Changed from boolean to Boolean

    @Column
    private String foodRestrictions;

    @Column
    private String additionalComment;


    public Long getGuestId() { // Changed return type to Long
        return guestId;
    }

    public void setGuestId(Long guestId) { // Changed parameter type to Long
        this.guestId = guestId;
    }

    public String getGuest1() {
        return guest1;
    }

    public void setGuest1(String guest1) {
        this.guest1 = guest1;
    }

    public Boolean isAttending() { // Changed return type to Boolean
        return attending;
    }

    public void setAttending(Boolean attending) { // Changed parameter type to Boolean
        this.attending = attending;
    }

    public String getGuest2() {
        return guest2;
    }

    public void setGuest2(String guest2) {
        this.guest2 = guest2;
    }

    public Integer getKidsAmount() { // Changed return type to Integer
        return kidsAmount;
    }

    public void setKidsAmount(Integer kidsAmount) { // Changed parameter type to Integer
        this.kidsAmount = kidsAmount;
    }

    public String getFoodRestrictions() {
        return foodRestrictions;
    }

    public void setFoodRestrictions(String foodRestrictions) {
        this.foodRestrictions = foodRestrictions;
    }

    public String getAdditionalComment() {
        return additionalComment;
    }

    public void setAdditionalComment(String additionalComment) {
        this.additionalComment = additionalComment;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
