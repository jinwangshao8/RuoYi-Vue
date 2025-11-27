package com.ruoyi.web.controller.system;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.system.domain.SysPdf;
import com.ruoyi.system.domain.SysPdfImage;
import com.ruoyi.system.service.ISysPdfService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * PDF管理Controller
 * 
 * @author ruoyi
 * @date 2025-05-22
 */
@RestController
@RequestMapping("/system/pdf")
public class SysPdfController extends BaseController
{
    @Autowired
    private ISysPdfService sysPdfService;

    /**
     * 查询PDF管理列表
     */
    @PreAuthorize("@ss.hasPermi('system:pdf:list')")
    @GetMapping("/list")
    public TableDataInfo list(SysPdf sysPdf)
    {
        startPage();
        List<SysPdf> list = sysPdfService.selectSysPdfList(sysPdf);
        return getDataTable(list);
    }

    /**
     * 导出PDF管理列表
     */
    @PreAuthorize("@ss.hasPermi('system:pdf:export')")
    @Log(title = "PDF管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SysPdf sysPdf)
    {
        List<SysPdf> list = sysPdfService.selectSysPdfList(sysPdf);
        ExcelUtil<SysPdf> util = new ExcelUtil<SysPdf>(SysPdf.class);
        util.exportExcel(response, list, "PDF管理数据");
    }

    /**
     * 获取PDF管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:pdf:query')")
    @GetMapping(value = "/{pdfId}")
    public AjaxResult getInfo(@PathVariable("pdfId") Long pdfId)
    {
        return AjaxResult.success(sysPdfService.selectSysPdfByPdfId(pdfId));
    }

    /**
     * 根据PDF主键查询图片列表
     */
    @PreAuthorize("@ss.hasPermi('system:pdf:query')")
    @GetMapping(value = "/images/{pdfId}")
    public AjaxResult getImages(@PathVariable("pdfId") Long pdfId)
    {
        List<SysPdfImage> images = sysPdfService.selectSysPdfImageByPdfId(pdfId);
        return AjaxResult.success(images);
    }

    /**
     * 上传PDF文件并转换为图片
     */
    @PreAuthorize("@ss.hasPermi('system:pdf:add')")
    @Log(title = "PDF管理", businessType = BusinessType.INSERT)
    @PostMapping("/upload")
    public AjaxResult uploadPdf(@RequestParam("file") MultipartFile file, 
                               @RequestParam("pdfTitle") String pdfTitle, 
                               @RequestParam(value = "pdfDescription", required = false) String pdfDescription)
    {
        return sysPdfService.uploadPdfAndConvert(file, pdfTitle, pdfDescription);
    }

    /**
     * 转换PDF为图片
     */
    @PreAuthorize("@ss.hasPermi('system:pdf:edit')")
    @Log(title = "PDF管理", businessType = BusinessType.UPDATE)
    @PostMapping("/convert/{pdfId}")
    public AjaxResult convertPdf(@PathVariable("pdfId") Long pdfId)
    {
        return sysPdfService.convertPdfToImages(pdfId);
    }

    /**
     * 修改PDF管理
     */
    @PreAuthorize("@ss.hasPermi('system:pdf:edit')")
    @Log(title = "PDF管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SysPdf sysPdf)
    {
        return toAjax(sysPdfService.updateSysPdf(sysPdf));
    }

    /**
     * 删除PDF管理
     */
    @PreAuthorize("@ss.hasPermi('system:pdf:remove')")
    @Log(title = "PDF管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{pdfIds}")
    public AjaxResult remove(@PathVariable String[] pdfIds)
    {
        return toAjax(sysPdfService.deleteSysPdfByPdfIds(pdfIds));
    }
}
