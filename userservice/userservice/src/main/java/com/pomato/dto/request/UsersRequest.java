package com.pomato.dto.request;
        import com.pomato.enums.AccountStatus;
import com.pomato.enums.Gender;
import java.time.LocalDate;
        public record UsersRequest(
            String firstName,
        String lastName,
        String email,
        String phone,
        LocalDate dob,
        Gender gender,
        String profileImageUrl,
        AccountStatus accountStatus,
        Boolean emailVerified,
        Boolean phoneVerified
        ) {}
