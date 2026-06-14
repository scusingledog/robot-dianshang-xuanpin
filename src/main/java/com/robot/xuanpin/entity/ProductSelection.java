package com.robot.xuanpin.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 选品记录实体
 *
 * @author robot-xuanpin
 */
@Data
@TableName("t_product_selection")
public class ProductSelection implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Long id;

    /** Temu 商品 ID */
    private String productId;

    /** 商品名称 */
    private String productName;

    /** 商品分类 */
    private String category;

    /** 商品价格 */
    private BigDecimal price;

    /** 销量 */
    private Integer salesVolume;

    /** 评分 */
    private Double rating;

    /** 评论数 */
    private Integer reviewCount;

    /** 选品评分（机器人算法打分） */
    private Double selectionScore;

    /** 选品状态：0-待评估 1-已入选 2-已淘汰 */
    private Integer selectionStatus;

    /** 逻辑删除：0-未删除 1-已删除 */
    @TableLogic
    private Integer deleted;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
