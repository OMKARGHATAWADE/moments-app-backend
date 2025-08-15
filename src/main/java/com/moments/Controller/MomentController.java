package com.moments.Controller;

import com.moments.Model.MomentModel;
import com.moments.Service.MomentService;
import com.moments.dto.MomentResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/moments")
@RequiredArgsConstructor
public class MomentController {

    private final MomentService momentService;

    @PostMapping
    public ResponseEntity<MomentResponse> createMoment(@Valid @RequestBody MomentModel moment, Principal principal) {
        String userEmail = principal.getName(); // email from JWT
        MomentResponse savedMoment = momentService.createMoment(userEmail, moment);
        return ResponseEntity.ok(savedMoment);
    }

    @GetMapping
    public ResponseEntity<List<MomentResponse>> getMyMoments(Principal principal) {
        String userEmail = principal.getName();
        List<MomentResponse> moments = momentService.getUserMoments(userEmail);
        return ResponseEntity.ok(moments);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteMoment(@PathVariable Long id, Principal principal) {
        String userEmail = principal.getName();
        momentService.deleteMoment(userEmail, id);
        return ResponseEntity.ok("Moment deleted successfully");
    }

}
