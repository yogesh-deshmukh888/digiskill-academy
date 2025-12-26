package com.digiskill.academy.service;

import org.springframework.stereotype.Service;

import com.digiskill.academy.dto.WorkshopResponse;
import com.digiskill.academy.entity.Registration;
import com.digiskill.academy.entity.Waitlist;
import com.digiskill.academy.entity.Workshop;
import com.digiskill.academy.repository.RegistrationRepository;
import com.digiskill.academy.repository.WaitlistRepository;
import com.digiskill.academy.repository.WorkshopRepository;
import com.digiskill.academy.response.RegistrationResponse;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class WorkshopService {

    private static final int EARLY_PRICE = 999;
    private static final int STANDARD_PRICE = 1499;

    private final WorkshopRepository workshopRepo;
    private final RegistrationRepository regRepo;
    private final WaitlistRepository waitRepo;

    public WorkshopService(
            WorkshopRepository workshopRepo,
            RegistrationRepository regRepo,
            WaitlistRepository waitRepo
    ) {
        this.workshopRepo = workshopRepo;
        this.regRepo = regRepo;
        this.waitRepo = waitRepo;
    }

    // ================= REGISTER / WAITLIST =================
    public RegistrationResponse register(String name, String email, Long workshopId) {

        Workshop workshop = workshopRepo.findById(workshopId)
                .orElseThrow(() -> new RuntimeException("Workshop not found"));

        // Already registered
        if (regRepo.existsByEmailAndWorkshop(email, workshop)) {
            return RegistrationResponse.info("You are already registered.");
        }

        // Seats available → CONFIRMED
        if (workshop.getAvailableSeats() > 0) {
            workshop.decreaseSeat();
            Registration reg = new Registration(name, email, workshop);
            regRepo.save(reg);
            return RegistrationResponse.confirmed(reg.getRegistrationId());
        }

        // Seats full → WAITLIST
        if (!waitRepo.existsByEmailAndWorkshop(email, workshop)) {
            waitRepo.save(new Waitlist(name, email, workshop));
        }

        return RegistrationResponse.waitlisted();
    }

    // ================= WORKSHOP DETAILS =================
    public WorkshopResponse getWorkshopDetails() {

        Workshop w = workshopRepo.findAll()
                .stream()
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Workshop not found"));

        WorkshopResponse res = new WorkshopResponse();
        res.setWorkshopId(w.getId());
        res.setWorkshopName(w.getName());
        res.setStartDate(w.getStartDate());
        res.setDuration(w.getDuration());
        res.setSessionTime(w.getSessionTime());
        res.setPlatform(w.getPlatform());
        res.setSeatsLeft(w.getAvailableSeats());

        if (w.getAvailableSeats() > 10) {
            res.setPrice(EARLY_PRICE);
            res.setPriceLabel("Early Bird Price");
        } else if (w.getAvailableSeats() > 0) {
            res.setPrice(STANDARD_PRICE);
            res.setPriceLabel("Standard Price");
        } else {
            res.setPrice(0);
            res.setPriceLabel("Sold Out");
        }

        return res;
    }
}
