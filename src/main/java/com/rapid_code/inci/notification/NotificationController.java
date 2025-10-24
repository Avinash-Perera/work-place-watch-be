package com.rapid_code.inci.notification;

import com.rapid_code.inci.user.User;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("${app.api.version}/notifications")
@RequiredArgsConstructor
@Tag(name = "Notifications", description = "Notifications API")
public class NotificationController {

    private final NotificationFacade facade;

    @GetMapping
    public ResponseEntity<List<NotificationResponse>> list(final Authentication principal) {
        final User user = (User) principal.getPrincipal();
        return ResponseEntity.ok(facade.listForUser(user));
    }
}

