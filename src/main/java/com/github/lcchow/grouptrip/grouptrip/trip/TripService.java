package com.github.lcchow.grouptrip.grouptrip.trip;

import org.springframework.stereotype.Service;

import com.github.lcchow.grouptrip.grouptrip.user.User;
import com.github.lcchow.grouptrip.grouptrip.user.UserService;

@Service
public class TripService {
    private final TripRepository tripRepository;
    private final UserService userService;
    
    public TripService(TripRepository tripRepository, UserService userService) {
        this.tripRepository = tripRepository;
        this.userService = userService;
    }

    public Trip createTrip(Trip trip, String creatorId) {

        User creator = userService.getUserById(creatorId);
        trip.setCreator(creator);

        trip.getMembers().add(creator);

        trip.setId(null);

        return tripRepository.save(trip);
    }

    public Trip getTripById(String id) {
        return tripRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Trip id " + id + " does not exist."));
    }
}
