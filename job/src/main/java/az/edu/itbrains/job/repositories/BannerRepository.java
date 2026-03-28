package az.edu.itbrains.job.repositories;

import az.edu.itbrains.job.dtos.JobTypeDto.JobTypeDto;
import az.edu.itbrains.job.models.Banner;
import az.edu.itbrains.job.models.Contact;
import az.edu.itbrains.job.models.JobType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BannerRepository extends JpaRepository<Banner,Long> {

}