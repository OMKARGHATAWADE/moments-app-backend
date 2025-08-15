package com.moments.Service;

import com.moments.Model.MomentModel;
import com.moments.Model.UserModel;
import com.moments.Repository.MomentRepo;
import com.moments.Repository.UserRepository;
import com.moments.dto.MomentResponse;
import com.moments.dto.UserSummary;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MomentService {

    private final MomentRepo momentRepo;
    private final UserRepository userRepository;

    public MomentResponse createMoment(String userEmail, MomentModel moment) {
        UserModel user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        moment.setUser(user);

        MomentModel savedMoment = momentRepo.save(moment);

        return mapToMomentResponse(savedMoment);
    }

    public List<MomentResponse> getUserMoments(String userEmail) {
        UserModel user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return momentRepo.findByUser(user)
                .stream()
                .map(this::mapToMomentResponse)
                .collect(Collectors.toList());
    }

    private MomentResponse mapToMomentResponse(MomentModel moment) {
        UserSummary userSummary = new UserSummary(
                moment.getUser().getId(),
                moment.getUser().getUsername(),
                moment.getUser().getEmail(),
                moment.getUser().getCreatedAt()
        );

        return new MomentResponse(
                moment.getId(),
                moment.getTitle(),
                moment.getDescription(),
                moment.getLocation(),
                moment.getCreatedAt(),
                userSummary
        );


    }

    public void deleteMoment(String userEmail, Long momentId) {
        MomentModel moment = momentRepo.findById(momentId)
                .orElseThrow(() -> new RuntimeException("Moment not found"));

        // Check if this moment belongs to the logged-in user
        if (!moment.getUser().getEmail().equals(userEmail)) {
            throw new RuntimeException("You can only delete your own moments");
        }

        // Check if moment is within 24 hours
        LocalDateTime now = LocalDateTime.now();
        Duration duration = Duration.between(moment.getCreatedAt(), now);
        if (duration.toHours() > 24) {
            throw new RuntimeException("You can only delete moments within 24 hours of creation");
        }

        // Delete moment
        momentRepo.delete(moment);
    }

}
