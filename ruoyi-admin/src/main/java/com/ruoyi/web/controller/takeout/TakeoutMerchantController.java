package com.ruoyi.web.controller.takeout;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.takeout.domain.TakeoutMerchant;
import com.ruoyi.takeout.service.ITakeoutMerchantService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 商家管理Controller
 * 
 * @author ruoyi
 * @date 2025-05-22
 */
@RestController
@RequestMapping("/takeout/merchant")
public class TakeoutMerchantController extends BaseController
{
    @Autowired
    private ITakeoutMerchantService takeoutMerchantService;

    /**
     * 查询商家管理列表
     */
    @PreAuthorize("@ss.hasPermi('takeout:merchant:list')")
    @GetMapping("/list")
    public TableDataInfo list(TakeoutMerchant takeoutMerchant)
    {
        startPage();
        List<TakeoutMerchant> list = takeoutMerchantService.selectTakeoutMerchantList(takeoutMerchant);
        return getDataTable(list);
    }

    /**
     * 导出商家管理列表
     */
    @PreAuthorize("@ss.hasPermi('takeout:merchant:export')")
    @Log(title = "商家管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TakeoutMerchant takeoutMerchant)
    {
        List<TakeoutMerchant> list = takeoutMerchantService.selectTakeoutMerchantList(takeoutMerchant);
        ExcelUtil<TakeoutMerchant> util = new ExcelUtil<TakeoutMerchant>(TakeoutMerchant.class);
        util.exportExcel(response, list, "商家管理数据");
    }

    /**
     * 获取商家管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('takeout:merchant:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(takeoutMerchantService.selectTakeoutMerchantById(id));
    }

    /**
     * 新增商家管理
     */
    @PreAuthorize("@ss.hasPermi('takeout:merchant:add')")
    @Log(title = "商家管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TakeoutMerchant takeoutMerchant)
    {
        return toAjax(takeoutMerchantService.insertTakeoutMerchant(takeoutMerchant));
    }

    /**
     * 修改商家管理
     */
    @PreAuthorize("@ss.hasPermi('takeout:merchant:edit')")
    @Log(title = "商家管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TakeoutMerchant takeoutMerchant)
    {
        return toAjax(takeoutMerchantService.updateTakeoutMerchant(takeoutMerchant));
    }

    /**
     * 删除商家管理
     */
    @PreAuthorize("@ss.hasPermi('takeout:merchant:remove')")
    @Log(title = "商家管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(takeoutMerchantService.deleteTakeoutMerchantByIds(ids));
    }
}
