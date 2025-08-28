package com.webmagnet.BusinessListing.service;

import com.webmagnet.BusinessListing.model.Home;
import com.webmagnet.BusinessListing.model.HomeCategory;

import java.util.List;

public interface HomeService {
    public Home createHomePageData(List<HomeCategory> allCategories);
}
