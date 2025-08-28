package com.webmagnet.BusinessListing.service;

import com.webmagnet.BusinessListing.domain.HomeCategorySection;
import com.webmagnet.BusinessListing.model.Deal;
import com.webmagnet.BusinessListing.model.Home;
import com.webmagnet.BusinessListing.model.HomeCategory;
import com.webmagnet.BusinessListing.repository.DealRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class HomeServiceImpl implements HomeService {

    private final DealRepository dealRepository;

    @Override
    public Home createHomePageData(List<HomeCategory> allCategories) {

        // Split categories by section
        List<HomeCategory> gridCategories = allCategories.stream()
                .filter(cat -> cat.getHomeCategorySection() == HomeCategorySection.GRID)
                .collect(Collectors.toList());

        List<HomeCategory> shopByCategories = allCategories.stream()
                .filter(cat -> cat.getHomeCategorySection() == HomeCategorySection.SHOP_BY_CATEGORIES)
                .collect(Collectors.toList());

        List<HomeCategory> dealCategories = allCategories.stream()
                .filter(cat -> cat.getHomeCategorySection() == HomeCategorySection.DEALS)
                .collect(Collectors.toList());

        // Deals handling
        List<Deal> createdDeals;
        if (dealRepository.findAll().isEmpty()) {
            List<Deal> deals = new ArrayList<>();
            for (HomeCategory category : dealCategories) {
                Deal deal = Deal.builder()
                        .discount(10) // ⚡ default discount, or customize later
                        .category(category)
                        .build();
                deals.add(deal);
            }
            createdDeals = dealRepository.saveAll(deals);
        } else {
            createdDeals = dealRepository.findAll();
        }

        // Build Home object
        Home home = new Home();
        home.setGrid(gridCategories);
        home.setShopBYCategories(shopByCategories);
        home.setDealCategories(dealCategories);
        home.setDeals(createdDeals);

        return home;
    }
}
