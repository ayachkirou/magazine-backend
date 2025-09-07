package net.java.guides.magazine_backend.services;

import net.java.guides.magazine_backend.entity.opportunitees;
import net.java.guides.magazine_backend.repository.OpportunitiesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {

    @Autowired
    OpportunitiesRepository opportunitiesRepository;


            public List<opportunitees> getAllJobsOffers(){
                return opportunitiesRepository.findAll();
            }
            public List<opportunitees> getRecentOffers(){
                return opportunitiesRepository.findTop5ByOrderByDeadlineDesc();
            }

            public opportunitees getOpportunityById(Long id) {
                return opportunitiesRepository.findOpportunityById(id);
    }
    public opportunitees createJob(opportunitees opportunity){
                return opportunitiesRepository.save(opportunity);
    }
    public opportunitees updateJob(Long id , opportunitees opportunity){
                opportunitees current = opportunitiesRepository.findOpportunityById(id);
                if( current!= null){
                    current.setLocation(opportunity.getLocation());
                    current.setType(opportunity.getType());
                    current.setTitle(opportunity.getTitle());
                    current.setCompany(opportunity.getCompany());
                    current.setSalary(opportunity.getSalary());
                    current.setContact(opportunity.getContact());
                    current.setDeadline(opportunity.getDeadline());
                  return   opportunitiesRepository.save(current);

                }
                return null;
    }
    public boolean deletejob(Long id ){
                if(opportunitiesRepository.existsById(id)){
                    opportunitiesRepository.deleteById(id);
                    return true;
                }
                return false;

    }
}
