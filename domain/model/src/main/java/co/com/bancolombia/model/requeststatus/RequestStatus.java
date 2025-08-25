package co.com.bancolombia.model.requeststatus;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.Getter;
//import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
//@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class RequestStatus {
    private final Long id;
    private final String name;
    private final String description;

}
