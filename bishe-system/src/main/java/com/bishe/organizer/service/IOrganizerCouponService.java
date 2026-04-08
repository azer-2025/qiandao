package com.bishe.organizer.service;

import java.util.List;
import com.bishe.organizer.domain.OrganizerCoupon;

/**
 * 收纳服务-优惠券 服务层
 */
public interface IOrganizerCouponService
{
    OrganizerCoupon selectOrganizerCouponById(Long couponId);

    List<OrganizerCoupon> selectOrganizerCouponList(OrganizerCoupon coupon);

    int insertOrganizerCoupon(OrganizerCoupon coupon);

    int updateOrganizerCoupon(OrganizerCoupon coupon);

    int updateOrganizerCouponReceive(Long couponId);

    int deleteOrganizerCouponByIds(Long[] couponIds);

    int deleteOrganizerCouponById(Long couponId);
}
