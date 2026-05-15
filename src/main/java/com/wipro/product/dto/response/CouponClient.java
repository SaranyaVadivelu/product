package com.wipro.product.dto.response;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.wipro.product.dto.Coupon;

@FeignClient("COUPON-APP")
public interface CouponClient {
@GetMapping("/api/v1/coupons/{cid}")
public Coupon findCouponById(@PathVariable("cid") String id);

}
