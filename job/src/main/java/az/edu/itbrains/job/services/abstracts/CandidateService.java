package az.edu.itbrains.job.services.abstracts;

import az.edu.itbrains.job.dtos.candidate.CandidateHomeDto;
import az.edu.itbrains.job.models.Candidate;

import java.util.List;

public interface CandidateService {
    List<CandidateHomeDto> getHomeCandidates();
}
