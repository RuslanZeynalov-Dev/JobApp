package az.edu.itbrains.job.repositories;

import az.edu.itbrains.job.models.JobType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JobTypeRepository extends JpaRepository<JobType,Long> {

}
