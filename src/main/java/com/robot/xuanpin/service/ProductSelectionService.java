package com.robot.xuanpin.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.robot.xuanpin.entity.ProductSelection;

/**
 * 选品服务接口
 *
 * @author robot-xuanpin
 */
public interface ProductSelectionService extends IService<ProductSelection> {

    /**
     * 执行智能选品
     *
     * @param keyword 搜索关键词
     * @param category 分类
     */
    void executeSelection(String keyword, String category);
}
