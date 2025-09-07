package net.java.guides.magazine_backend.controller;

import net.java.guides.magazine_backend.entity.news;
import net.java.guides.magazine_backend.entity.opportunitees;
import net.java.guides.magazine_backend.services.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@PreAuthorize("hasRole('ADMIN')")
@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/admin/jobs")
public class AdminJobController {
    @Autowired
    JobService jobService;
    @GetMapping
    public ResponseEntity<List<opportunitees>> getAllJobs(){
        return new ResponseEntity<>(jobService.getAllJobsOffers(), HttpStatus.OK);
    }
    @PostMapping
    public ResponseEntity<opportunitees> createJob(@RequestBody opportunitees job) {
        return new ResponseEntity<>(jobService.createJob(job), HttpStatus.CREATED);
    }
    @PutMapping("/{id}")
    public ResponseEntity<opportunitees> updateJob(@PathVariable Long id,@RequestBody opportunitees job ){
       opportunitees updated = jobService.updateJob(id,job);
        return updated != null ? new ResponseEntity<>(updated,HttpStatus.OK)
                :new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteJob(@PathVariable Long id) {
        boolean deleted = jobService.deletejob(id);
        return deleted
                ? new ResponseEntity<>(HttpStatus.NO_CONTENT)
                : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
