
package com.pomato.dto.response;
import lombok.*;
import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserResponseDto {

    private UUID userId;

    private String firstName;

    private String lastName;

    private String email;

    private String phoneNo;

    private LocalDate dateOfBirth;
}
