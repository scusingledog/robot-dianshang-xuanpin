package com.robot.xuanpin.controller;

import com.robot.xuanpin.common.Result;
import com.robot.xuanpin.entity.ProductSelection;
import com.robot.xuanpin.service.ProductSelectionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 选品控制器
 *
 * @author robot-xuanpin
 */
@RestController
@RequestMapping("/api/selection")
@RequiredArgsConstructor
public class ProductSelectionController {

    private final ProductSelectionService productSelectionService;

    /**
     * 执行智能选品
     */
    @PostMapping("/execute")
    public Result<String> executeSelection(@RequestParam String keyword,
                                           @RequestParam(required = false) String category) {
        productSelectionService.executeSelection(keyword, category);
        return Result.success("选品任务已提交");
    }

    /**
     * 获取选品列表
     */
    @GetMapping("/list")
    public Result<List<ProductSelection>> list() {
        List<ProductSelection> list = productSelectionService.list();
        return Result.success(list);
    }

    /**
     * 根据ID获取选品详情
     */
    @GetMapping("/{id}")
    public Result<ProductSelection> getById(@PathVariable Long id) {
        ProductSelection selection = productSelectionService.getById(id);
        return Result.success(selection);
    }
}
