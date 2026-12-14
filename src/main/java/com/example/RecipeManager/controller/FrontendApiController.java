package com.example.RecipeManager.controller;

import com.example.RecipeManager.Model.Club;
import com.example.RecipeManager.Model.Event;
import com.example.RecipeManager.Model.Member;
import com.example.RecipeManager.Repository.ClubRepository;
import com.example.RecipeManager.Repository.EventRepository;
import com.example.RecipeManager.Repository.MemberRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class FrontendApiController {
    private final ClubRepository clubs;
    private final EventRepository events;
    private final MemberRepository members;
    public FrontendApiController(ClubRepository clubs, EventRepository events, MemberRepository members) {
        this.clubs = clubs; this.events = events; this.members = members;
    }
    @GetMapping("/clubs")
    public List<Map<String,Object>> getClubs() {
        return clubs.findAll().stream().map(c -> {
            Map<String,Object> m = new LinkedHashMap<>();
            m.put("id",c.getId()); m.put("clubName",c.getClubName()); m.put("email",c.getEmail());
            m.put("facultyId",c.getFacultyId()); m.put("clubType",c.getClubType()); m.put("headSrn",c.getHeadSrn());
            m.put("name",c.getName()); m.put("dept",c.getDept()); return m;
        }).toList();
    }
    @GetMapping("/members")
    public List<Map<String,Object>> getMembers() {
        return members.findAll().stream().map(m -> {
            Map<String,Object> row = new LinkedHashMap<>(); row.put("id",m.getId()); row.put("name",m.getName());
            row.put("email",m.getEmail()); row.put("srn",m.getSrn()); row.put("dept",m.getDept());
            row.put("sem",m.getSem()); row.put("domain",m.getDomain()); return row;
        }).toList();
    }
    @PostMapping("/events")
    public ResponseEntity<?> createEvent(@RequestBody Event event) {
        if (event.getEventName() == null || event.getEventName().isBlank())
            return ResponseEntity.badRequest().body(Map.of("message", "Event name is required"));
        if (events.existsById(event.getEventName()))
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("message", "An event with this name already exists"));
        return ResponseEntity.status(HttpStatus.CREATED).body(events.save(event));
    }
}
