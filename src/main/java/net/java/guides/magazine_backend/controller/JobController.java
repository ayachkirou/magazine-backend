package net.java.guides.magazine_backend.controller;

import net.java.guides.magazine_backend.entity.opportunitees;
import net.java.guides.magazine_backend.services.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "http://localhost:5173")
//jobs = opportunitees
@RestController
@RequestMapping("/api/jobs")
public class JobController {
    @Autowired
    JobService jobService;
// si cettte methode prend dans l url le id avec ue valeur il rend les articles recents de l id present

    @GetMapping("/recent")
    public List<opportunitees> getRecentOfferJobs(){

            return jobService.getRecentOffers();

    }
    @GetMapping("/opportunities")
    public ResponseEntity<List<opportunitees>> getAllOfferJobs(){
        return new ResponseEntity <> (jobService.getAllJobsOffers(),HttpStatus.OK);
    }
   @GetMapping("/opportunities/{id}")
    public ResponseEntity<opportunitees> getOpportunityById(@PathVariable Long id){
        opportunitees opportunity = jobService.getOpportunityById(id);
        return new ResponseEntity<>(opportunity,HttpStatus.OK);
   }
}
