package com.ruoyi.system.service;

import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.system.domain.SysPdf;
import com.ruoyi.system.domain.SysPdfImage;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * PDF管理Service接口
 * 
 * @author ruoyi
 * @date 2025-05-22
 */
public interface ISysPdfService 
{
    /**
     * 查询PDF管理
     * 
     * @param pdfId PDF管理主键
     * @return PDF管理
     */
    public SysPdf selectSysPdfByPdfId(Long pdfId);

    /**
     * 查询PDF管理列表
     * 
     * @param sysPdf PDF管理
     * @return PDF管理集合
     */
    public List<SysPdf> selectSysPdfList(SysPdf sysPdf);

    /**
     * 上传PDF文件并转换为图片
     * 
     * @param file PDF文件
     * @param pdfTitle PDF标题
     * @param pdfDescription PDF描述
     * @return 结果
     */
    public AjaxResult uploadPdfAndConvert(MultipartFile file, String pdfTitle, String pdfDescription);

    /**
     * 新增PDF管理
     * 
     * @param sysPdf PDF管理
     * @return 结果
     */
    public int insertSysPdf(SysPdf sysPdf);

    /**
     * 修改PDF管理
     * 
     * @param sysPdf PDF管理
     * @return 结果
     */
    public int updateSysPdf(SysPdf sysPdf);

    /**
     * 批量删除PDF管理
     * 
     * @param pdfIds 需要删除的PDF管理主键集合
     * @return 结果
     */
    public int deleteSysPdfByPdfIds(String[] pdfIds);

    /**
     * 删除PDF管理信息
     * 
     * @param pdfId PDF管理主键
     * @return 结果
     */
    public int deleteSysPdfByPdfId(Long pdfId);

    /**
     * 根据PDF主键查询图片列表
     * 
     * @param pdfId PDF主键
     * @return 图片列表
     */
    public List<SysPdfImage> selectSysPdfImageByPdfId(Long pdfId);

    /**
     * PDF转换为图片
     * 
     * @param pdfId PDF主键
     * @return 结果
     */
    public AjaxResult convertPdfToImages(Long pdfId);
}
