package com.ecommerce.clothing.dto;

import java.math.BigDecimal;
import java.util.List;

import com.ecommerce.clothing.model.Orders;

import lombok.Data;

@Data
public class InventoryDashboardDataResponse extends CommonApiResponse {

	private BigDecimal totalSale;

	private BigDecimal totalProfit;

	private Long totalCustomerCount;

	private Long totalCategoryCount;

	private Long totalProductCount;

	private Integer totalTodaysOrdersCount;

	private Integer totalOrderCount;

	private Integer totalProductsSold; // quantity count

	// highest sold products --> based quantity
	private List<ProductQuantityDTO> top5HighestSoldProducts;

	// highest profit products --> based on profit
	private List<ProductProfitDTO> top5HighestProfitProducts;

	private List<Orders> totalOrders;

}
