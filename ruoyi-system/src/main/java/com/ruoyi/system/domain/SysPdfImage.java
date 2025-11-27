package com.ruoyi.system.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * PDF图片明细对象 sys_pdf_image
 * 
 * @author ruoyi
 * @date 2025-05-22
 */
public class SysPdfImage extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 图片主键 */
    private Long imageId;

    /** PDF主键 */
    @Excel(name = "PDF主键")
    private Long pdfId;

    /** 页码 */
    @Excel(name = "页码")
    private Integer pageNumber;

    /** 图片文件名 */
    @Excel(name = "图片文件名")
    private String imageFileName;

    /** 图片文件路径 */
    @Excel(name = "图片文件路径")
    private String imageFilePath;

    /** 图片文件大小(字节) */
    @Excel(name = "图片文件大小(字节)")
    private Long imageFileSize;

    /** 图片宽度 */
    @Excel(name = "图片宽度")
    private Integer imageWidth;

    /** 图片高度 */
    @Excel(name = "图片高度")
    private Integer imageHeight;

    /** 状态(0:待处理,1:处理完成,2:处理失败) */
    @Excel(name = "状态", readConverterExp = "0=待处理,1=处理完成,2=处理失败")
    private String status;

    /** 图片URL */
    private String imageUrl;

    /** 删除标志(0代表存在 2代表删除) */
    private String delFlag;

    public void setImageId(Long imageId)
    {
        this.imageId = imageId;
    }

    public Long getImageId()
    {
        return imageId;
    }
    public void setPdfId(Long pdfId)
    {
        this.pdfId = pdfId;
    }

    public Long getPdfId()
    {
        return pdfId;
    }
    public void setPageNumber(Integer pageNumber)
    {
        this.pageNumber = pageNumber;
    }

    public Integer getPageNumber()
    {
        return pageNumber;
    }
    public void setImageFileName(String imageFileName)
    {
        this.imageFileName = imageFileName;
    }

    public String getImageFileName()
    {
        return imageFileName;
    }
    public void setImageFilePath(String imageFilePath)
    {
        this.imageFilePath = imageFilePath;
    }

    public String getImageFilePath()
    {
        return imageFilePath;
    }
    public void setImageFileSize(Long imageFileSize)
    {
        this.imageFileSize = imageFileSize;
    }

    public Long getImageFileSize()
    {
        return imageFileSize;
    }
    public void setImageWidth(Integer imageWidth)
    {
        this.imageWidth = imageWidth;
    }

    public Integer getImageWidth()
    {
        return imageWidth;
    }
    public void setImageHeight(Integer imageHeight)
    {
        this.imageHeight = imageHeight;
    }

    public Integer getImageHeight()
    {
        return imageHeight;
    }
    public void setStatus(String status)
    {
        this.status = status;
    }

    public String getStatus()
    {
        return status;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getDelFlag() {
        return delFlag;
    }

    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("imageId", getImageId())
            .append("pdfId", getPdfId())
            .append("pageNumber", getPageNumber())
            .append("imageFileName", getImageFileName())
            .append("imageFilePath", getImageFilePath())
            .append("imageFileSize", getImageFileSize())
            .append("imageWidth", getImageWidth())
            .append("imageHeight", getImageHeight())
            .append("status", getStatus())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("delFlag", getDelFlag())
            .toString();
    }
}
