package com.ruoyi.system.service.impl;

import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.file.FileUploadUtils;
import com.ruoyi.common.utils.file.FileUtils;
import com.ruoyi.system.domain.SysPdf;
import com.ruoyi.system.domain.SysPdfImage;
import com.ruoyi.system.mapper.SysPdfImageMapper;
import com.ruoyi.system.mapper.SysPdfMapper;
import com.ruoyi.system.service.ISysPdfService;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.rendering.PDFRenderer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * PDF管理Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-05-22
 */
@Service
public class SysPdfServiceImpl implements ISysPdfService 
{
    private static final Logger log = LoggerFactory.getLogger(SysPdfServiceImpl.class);

    @Autowired
    private SysPdfMapper sysPdfMapper;

    @Autowired
    private SysPdfImageMapper sysPdfImageMapper;

    /**
     * 查询PDF管理
     * 
     * @param pdfId PDF管理主键
     * @return PDF管理
     */
    @Override
    public SysPdf selectSysPdfByPdfId(Long pdfId)
    {
        return sysPdfMapper.selectSysPdfByPdfId(pdfId);
    }

    /**
     * 查询PDF管理列表
     * 
     * @param sysPdf PDF管理
     * @return PDF管理
     */
    @Override
    public List<SysPdf> selectSysPdfList(SysPdf sysPdf)
    {
        return sysPdfMapper.selectSysPdfList(sysPdf);
    }

    /**
     * 上传PDF文件并转换为图片
     * 
     * @param file PDF文件
     * @param pdfTitle PDF标题
     * @param pdfDescription PDF描述
     * @return 结果
     */
    @Override
    public AjaxResult uploadPdfAndConvert(MultipartFile file, String pdfTitle, String pdfDescription)
    {
        try
        {
            // 上传PDF文件
            String pdfFileName = FileUploadUtils.upload(RuoYiConfig.getUploadPath(), file);
            String pdfFilePath = RuoYiConfig.getUploadPath() + File.separator + pdfFileName;
            File pdfFile = new File(pdfFilePath);

            // 创建PDF记录
            SysPdf sysPdf = new SysPdf();
            sysPdf.setPdfTitle(pdfTitle);
            sysPdf.setPdfDescription(pdfDescription);
            sysPdf.setPdfFileName(file.getOriginalFilename());
            sysPdf.setPdfFilePath(pdfFileName);
            sysPdf.setPdfFileSize(file.getSize());
            sysPdf.setStatus("1"); // 处理中
            sysPdfMapper.insertSysPdf(sysPdf);

            // PDF转换为图片
            convertPdfToImages(sysPdf.getPdfId());

            return AjaxResult.success("PDF上传成功，正在转换为图片");
        }
        catch (Exception e)
        {
            log.error("PDF上传失败：{}", e.getMessage(), e);
            return AjaxResult.error("PDF上传失败：" + e.getMessage());
        }
    }

    /**
     * 新增PDF管理
     * 
     * @param sysPdf PDF管理
     * @return 结果
     */
    @Override
    public int insertSysPdf(SysPdf sysPdf)
    {
        sysPdf.setCreateTime(DateUtils.getNowDate());
        return sysPdfMapper.insertSysPdf(sysPdf);
    }

    /**
     * 修改PDF管理
     * 
     * @param sysPdf PDF管理
     * @return 结果
     */
    @Override
    public int updateSysPdf(SysPdf sysPdf)
    {
        sysPdf.setUpdateTime(DateUtils.getNowDate());
        return sysPdfMapper.updateSysPdf(sysPdf);
    }

    /**
     * 批量删除PDF管理
     * 
     * @param pdfIds 需要删除的PDF管理主键集合
     * @return 结果
     */
    @Override
    public int deleteSysPdfByPdfIds(String[] pdfIds)
    {
        int result = 0;
        for (String pdfId : pdfIds)
        {
            result += deleteSysPdfByPdfId(Convert.toLong(pdfId));
        }
        return result;
    }

    /**
     * 删除PDF管理信息
     * 
     * @param pdfId PDF管理主键
     * @return 结果
     */
    @Override
    public int deleteSysPdfByPdfId(Long pdfId)
    {
        // 删除PDF记录
        int result = sysPdfMapper.deleteSysPdfByPdfId(pdfId);
        if (result > 0)
        {
            // 删除关联的图片记录
            sysPdfImageMapper.deleteSysPdfImageByPdfId(pdfId);
        }
        return result;
    }

    /**
     * 根据PDF主键查询图片列表
     * 
     * @param pdfId PDF主键
     * @return 图片列表
     */
    @Override
    public List<SysPdfImage> selectSysPdfImageByPdfId(Long pdfId)
    {
        return sysPdfImageMapper.selectSysPdfImageByPdfId(pdfId);
    }

    /**
     * PDF转换为图片
     * 
     * @param pdfId PDF主键
     * @return 结果
     */
    @Override
    public AjaxResult convertPdfToImages(Long pdfId)
    {
        try
        {
            SysPdf sysPdf = sysPdfMapper.selectSysPdfByPdfId(pdfId);
            if (sysPdf == null)
            {
                return AjaxResult.error("PDF不存在");
            }

            String pdfFilePath = RuoYiConfig.getUploadPath() + File.separator + sysPdf.getPdfFilePath();
            File pdfFile = new File(pdfFilePath);
            if (!pdfFile.exists())
            {
                return AjaxResult.error("PDF文件不存在");
            }

            // 打开PDF文档
            try (PDDocument document = PDDocument.load(pdfFile))
            {
                PDFRenderer pdfRenderer = new PDFRenderer(document);
                int totalPages = document.getNumberOfPages();

                // 更新PDF总页数和状态
                sysPdf.setTotalPages(totalPages);
                sysPdf.setStatus("1"); // 处理中
                sysPdfMapper.updateSysPdf(sysPdf);

                // 删除原有的图片记录
                sysPdfImageMapper.deleteSysPdfImageByPdfId(pdfId);

                // 转换每一页为图片
                List<SysPdfImage> images = new ArrayList<>();
                for (int pageNumber = 0; pageNumber < totalPages; pageNumber++)
                {
                    // 渲染PDF页面为图片
                    BufferedImage image = pdfRenderer.renderImageWithDPI(pageNumber, 300); // 300 DPI

                    // 保存图片
                    String imageFileName = sysPdf.getPdfId() + "_page_" + (pageNumber + 1) + ".png";
                    String imageFilePath = RuoYiConfig.getUploadPath() + File.separator + imageFileName;
                    File imageFile = new File(imageFilePath);
                    ImageIO.write(image, "png", imageFile);

                    // 创建图片记录
                    SysPdfImage sysPdfImage = new SysPdfImage();
                    sysPdfImage.setPdfId(pdfId);
                    sysPdfImage.setPageNumber(pageNumber + 1);
                    sysPdfImage.setImageFileName(imageFileName);
                    sysPdfImage.setImageFilePath(imageFileName);
                    sysPdfImage.setImageFileSize(imageFile.length());
                    sysPdfImage.setImageWidth(image.getWidth());
                    sysPdfImage.setImageHeight(image.getHeight());
                    sysPdfImage.setStatus("1"); // 处理完成
                    sysPdfImage.setCreateBy(sysPdf.getCreateBy());
                    images.add(sysPdfImage);
                }

                // 批量插入图片记录
                if (!images.isEmpty())
                {
                    sysPdfImageMapper.batchInsertSysPdfImage(images);
                }

                // 更新PDF状态为处理完成
                sysPdf.setStatus("2"); // 处理完成
                sysPdfMapper.updateSysPdf(sysPdf);

                return AjaxResult.success("PDF转换为图片成功");
            }
        }
        catch (Exception e)
        {
            log.error("PDF转换为图片失败：{}", e.getMessage(), e);
            // 更新PDF状态为处理失败
            SysPdf sysPdf = sysPdfMapper.selectSysPdfByPdfId(pdfId);
            if (sysPdf != null)
            {
                sysPdf.setStatus("3"); // 处理失败
                sysPdfMapper.updateSysPdf(sysPdf);
            }
            return AjaxResult.error("PDF转换为图片失败：" + e.getMessage());
        }
    }
}
