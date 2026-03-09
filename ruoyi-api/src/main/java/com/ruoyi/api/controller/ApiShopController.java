package com.ruoyi.api.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.takeout.domain.Merchant;
import com.ruoyi.takeout.domain.Category;
import com.ruoyi.takeout.domain.Dish;
import com.ruoyi.takeout.service.IMerchantService;
import com.ruoyi.takeout.service.ICategoryService;
import com.ruoyi.takeout.service.IDishService;

@RestController
@RequestMapping("/api/shop")
public class ApiShopController extends BaseController {

    @Autowired
    private IMerchantService merchantService;
    
    @Autowired
    private ICategoryService categoryService;
    
    @Autowired
    private IDishService dishService;

    /**
     * 获取商家列表
     */
    @GetMapping("/merchant/list")
    public AjaxResult listMerchant(Merchant merchant) {
        List<Merchant> list = merchantService.selectMerchantList(merchant);
        return AjaxResult.success(list);
    }

    /**
     * 获取商家详情及其菜品分类
     */
    @GetMapping("/merchant/{merchantId}")
    public AjaxResult getMerchant(@PathVariable("merchantId") Long merchantId) {
        Merchant merchant = merchantService.selectMerchantById(merchantId);
        Category category = new Category();
        category.setMerchantId(merchantId);
        List<Category> categories = categoryService.selectCategoryList(category);
        
        AjaxResult ajax = AjaxResult.success(merchant);
        ajax.put("categories", categories);
        return ajax;
    }

    /**
     * 根据分类获取菜品
     */
    @GetMapping("/dish/list")
    public AjaxResult listDish(Dish dish) {
        List<Dish> list = dishService.selectDishList(dish);
        return AjaxResult.success(list);
    }
}
