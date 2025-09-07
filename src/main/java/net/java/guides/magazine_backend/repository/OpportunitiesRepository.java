package net.java.guides.magazine_backend.repository;

import net.java.guides.magazine_backend.entity.opportunitees;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface OpportunitiesRepository extends JpaRepository <opportunitees,Long>{
//
//   public List<opportunitees> findByOpportunitiesIdOrderedByDeadline(Long id);

  //  Cette methode recupere les annonces par leurs ids
    // @Query("SELECT o FROM opportunitees o where o.id = :id ORDER BY o.deadline DESC")
    //List <opportunitees> findRecentJobs(@Param("id") Long id);
// C est ici ou on vas implemente une methode
    public List<opportunitees> findTop5ByOrderByDeadlineDesc();

   public  opportunitees findOpportunityById(Long id);
}

