package az.edu.itbrains.job.services.concretes;

import az.edu.itbrains.job.dtos.candidate.CandidateHomeDto;
import az.edu.itbrains.job.models.Candidate;
import az.edu.itbrains.job.repositories.CandidateRepository;
import az.edu.itbrains.job.services.abstracts.CandidateService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CandidateServiceImpl implements CandidateService {
    private final CandidateRepository candidateRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<CandidateHomeDto> getHomeCandidates() {
        return candidateRepository.findAll()
                .stream()
                .map(candidate->modelMapper.map(candidate,CandidateHomeDto.class))
                .toList();
    }
}
