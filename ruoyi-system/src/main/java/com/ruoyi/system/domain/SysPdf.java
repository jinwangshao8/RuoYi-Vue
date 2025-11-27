package com.ruoyi.system.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;
import java.util.List;

/**
 * PDF管理对象 sys_pdf
 * 
 * @author ruoyi
 * @date 2025-05-22
 */
public class SysPdf extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** PDF主键 */
    private Long pdfId;

    /** PDF标题 */
    @Excel(name = "PDF标题")
    private String pdfTitle;

    /** PDF描述 */
    @Excel(name = "PDF描述")
    private String pdfDescription;

    /** PDF文件名 */
    @Excel(name = "PDF文件名")
    private String pdfFileName;

    /** PDF文件路径 */
    @Excel(name = "PDF文件路径")
    private String pdfFilePath;

    /** PDF文件大小(字节) */
    @Excel(name = "PDF文件大小(字节)")
    private Long pdfFileSize;

    /** 总页数 */
    @Excel(name = "总页数")
    private Integer totalPages;

    /** 状态(0:待处理,1:处理中,2:处理完成,3:处理失败) */
    @Excel(name = "状态", readConverterExp = "0=待处理,1=处理中,2=处理完成,3=处理失败")
    private String status;

    /** 图片列表 */
    private List<SysPdfImage> images;

    /** 删除标志(0代表存在 2代表删除) */
    private String delFlag;

    public void setPdfId(Long pdfId)
    {
        this.pdfId = pdfId;
    }

    public Long getPdfId()
    {
        return pdfId;
    }
    public void setPdfTitle(String pdfTitle)
    {
        this.pdfTitle = pdfTitle;
    }

    public String getPdfTitle()
    {
        return pdfTitle;
    }
    public void setPdfDescription(String pdfDescription)
    {
        this.pdfDescription = pdfDescription;
    }

    public String getPdfDescription()
    {
        return pdfDescription;
    }
    public void setPdfFileName(String pdfFileName)
    {
        this.pdfFileName = pdfFileName;
    }

    public String getPdfFileName()
    {
        return pdfFileName;
    }
    public void setPdfFilePath(String pdfFilePath)
    {
        this.pdfFilePath = pdfFilePath;
    }

    public String getPdfFilePath()
    {
        return pdfFilePath;
    }
    public void setPdfFileSize(Long pdfFileSize)
    {
        this.pdfFileSize = pdfFileSize;
    }

    public Long getPdfFileSize()
    {
        return pdfFileSize;
    }
    public void setTotalPages(Integer totalPages)
    {
        this.totalPages = totalPages;
    }

    public Integer getTotalPages()
    {
        return totalPages;
    }
    public void setStatus(String status)
    {
        this.status = status;
    }

    public String getStatus()
    {
        return status;
    }

    public List<SysPdfImage> getImages() {
        return images;
    }

    public void setImages(List<SysPdfImage> images) {
        this.images = images;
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
            .append("pdfId", getPdfId())
            .append("pdfTitle", getPdfTitle())
            .append("pdfDescription", getPdfDescription())
            .append("pdfFileName", getPdfFileName())
            .append("pdfFilePath", getPdfFilePath())
            .append("pdfFileSize", getPdfFileSize())
            .append("totalPages", getTotalPages())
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
