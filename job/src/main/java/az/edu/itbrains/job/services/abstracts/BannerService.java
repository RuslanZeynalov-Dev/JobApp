package az.edu.itbrains.job.services.abstracts;

import az.edu.itbrains.job.models.Banner;
import az.edu.itbrains.job.repositories.BannerRepository;

import java.util.List;

public interface BannerService {
    Banner getHomeBanner();
    List<Banner> getBanners();
}
