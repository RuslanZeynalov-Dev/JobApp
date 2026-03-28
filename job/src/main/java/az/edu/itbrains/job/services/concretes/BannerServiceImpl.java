package az.edu.itbrains.job.services.concretes;

import az.edu.itbrains.job.dtos.JobTypeDto.JobTypeDto;
import az.edu.itbrains.job.models.Banner;
import az.edu.itbrains.job.repositories.BannerRepository;
import az.edu.itbrains.job.repositories.ContactRepository;
import az.edu.itbrains.job.services.abstracts.BannerService;
import az.edu.itbrains.job.services.abstracts.ContactService;
import az.edu.itbrains.job.services.abstracts.JobTypeService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BannerServiceImpl implements BannerService {
    private final BannerRepository bannerRepository;

    @Override
    public Banner getHomeBanner() {
        return getBanners().getFirst();
    }

    @Override
    public List<Banner> getBanners() {
        return bannerRepository.findAll().stream().sorted(Comparator.comparing(Banner::getId)).toList();
    }
}



