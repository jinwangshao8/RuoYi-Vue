package com.ruoyi.system.mapper;

import com.ruoyi.system.domain.SysPdf;
import java.util.List;

/**
 * PDF管理Mapper接口
 * 
 * @author ruoyi
 * @date 2025-05-22
 */
public interface SysPdfMapper 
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
     * 删除PDF管理
     * 
     * @param pdfId PDF管理主键
     * @return 结果
     */
    public int deleteSysPdfByPdfId(Long pdfId);

    /**
     * 批量删除PDF管理
     * 
     * @param pdfIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSysPdfByPdfIds(String[] pdfIds);
}
