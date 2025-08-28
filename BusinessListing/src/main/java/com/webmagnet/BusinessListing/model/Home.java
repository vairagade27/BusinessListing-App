package com.webmagnet.BusinessListing.model;

import jakarta.persistence.Entity;
import lombok.*;

import java.util.List;

@Data
public class Home {
    private List<HomeCategory>grid;
    private List<HomeCategory> shopBYCategories;
    private List<HomeCategory>dealCategories;
    private List<Deal> deals;
}
