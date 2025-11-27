package com.ruoyi.system.mapper;

import com.ruoyi.system.domain.SysPdfImage;
import java.util.List;

/**
 * PDF图片明细Mapper接口
 * 
 * @author ruoyi
 * @date 2025-05-22
 */
public interface SysPdfImageMapper 
{
    /**
     * 查询PDF图片明细
     * 
     * @param imageId PDF图片明细主键
     * @return PDF图片明细
     */
    public SysPdfImage selectSysPdfImageByImageId(Long imageId);

    /**
     * 查询PDF图片明细列表
     * 
     * @param sysPdfImage PDF图片明细
     * @return PDF图片明细集合
     */
    public List<SysPdfImage> selectSysPdfImageList(SysPdfImage sysPdfImage);

    /**
     * 根据PDF主键查询图片列表
     * 
     * @param pdfId PDF主键
     * @return PDF图片明细集合
     */
    public List<SysPdfImage> selectSysPdfImageByPdfId(Long pdfId);

    /**
     * 新增PDF图片明细
     * 
     * @param sysPdfImage PDF图片明细
     * @return 结果
     */
    public int insertSysPdfImage(SysPdfImage sysPdfImage);

    /**
     * 批量新增PDF图片明细
     * 
     * @param sysPdfImages PDF图片明细集合
     * @return 结果
     */
    public int batchInsertSysPdfImage(List<SysPdfImage> sysPdfImages);

    /**
     * 修改PDF图片明细
     * 
     * @param sysPdfImage PDF图片明细
     * @return 结果
     */
    public int updateSysPdfImage(SysPdfImage sysPdfImage);

    /**
     * 删除PDF图片明细
     * 
     * @param imageId PDF图片明细主键
     * @return 结果
     */
    public int deleteSysPdfImageByImageId(Long imageId);

    /**
     * 根据PDF主键删除图片明细
     * 
     * @param pdfId PDF主键
     * @return 结果
     */
    public int deleteSysPdfImageByPdfId(Long pdfId);

    /**
     * 批量删除PDF图片明细
     * 
     * @param imageIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSysPdfImageByImageIds(String[] imageIds);
}
