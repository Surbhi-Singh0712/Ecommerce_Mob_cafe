package com.mobileCafe.service;

import com.mobileCafe.model.Home;
import com.mobileCafe.model.HomeCategory;

import java.util.List;

public interface HomeService {
    Home createHomePageData(List<HomeCategory> allCategories);
}
