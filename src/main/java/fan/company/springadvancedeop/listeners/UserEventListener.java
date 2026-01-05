package fan.company.springadvancedeop.listeners;

import ch.qos.logback.core.util.TimeUtil;
import fan.company.springadvancedeop.entity.Users;
import fan.company.springadvancedeop.events.OtpGenerateEvent;
import fan.company.springadvancedeop.events.SentMailEvent;
import fan.company.springadvancedeop.repository.UsersRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.core.annotation.Order;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

@Component
@Slf4j
@RequiredArgsConstructor
public class UserEventListener {

    private final UsersRepository usersRepository;

    //    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT, condition = "#event.users.email ne null")
//    @Transactional(propagation = Propagation.REQUIRES_NEW)
    @EventListener({OtpGenerateEvent.class})
    @Order(1)
    @Async
    public CompletableFuture <SentMailEvent> generateOtpListener(OtpGenerateEvent event) throws InterruptedException {
        Users users = event.users();
        TimeUnit.SECONDS.sleep(10);
        users.setOtp(UUID.randomUUID().toString());
        log.info("Generate OTP Event : {}", users);
        usersRepository.save(users);
        return CompletableFuture.completedFuture(new SentMailEvent(users.getEmail(), users.getOtp()));
//        throw new RuntimeException("Otp generation failed");
    }

    @EventListener({SentMailEvent.class})
    @Order(2)
    @Async
    public void verificationMailSenderListener(SentMailEvent event) {
        log.info("Verification Mail Sender Event : {}", event);
    }
}
