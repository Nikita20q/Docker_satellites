package seminars;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Embedded;
import lombok.Data;
import lombok.Getter;
import lombok.ToString;

@Data
@ToString
@Getter
@Embeddable
public class SatelliteState {
    @JsonIgnore
    @Column(name = "state_is_active")
    private boolean active;
    @JsonIgnore
    @Column(name = "state_status_message")
    private String statusMessage;
    public SatelliteState() {
        this.active = false;
        this.statusMessage = "Не активирован";
    }
    public void setActive(boolean active) {
        active = active;
    }
    public void deactivate() {
        this.active = false;
        statusMessage = "Деактивирован";
    }
    public String getStatusMessage() {
        return statusMessage;
    }

    public boolean activate(boolean hasSufficientPower) {
        if (hasSufficientPower && !active) {
            active = true;
            statusMessage = "Активен";
            return true;
        }
        statusMessage = hasSufficientPower ? "Уже активен" : "Недостаточно энергии";
        return false;
    }

    @Override
    public String toString() {
        return "seminars.SatelliteState{" + "isActive=" + active + ", statusMessage='" + statusMessage + '\'' + '}';
    }
}
