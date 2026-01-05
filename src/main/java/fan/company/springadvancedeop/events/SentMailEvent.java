package fan.company.springadvancedeop.events;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

public record SentMailEvent(String email, String otp) {}
