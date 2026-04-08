package com.bishe.organizer.service;

import java.util.List;
import com.bishe.organizer.domain.OrganizerUserCoupon;

/**
 * 收纳服务-用户优惠券 服务层
 */
public interface IOrganizerUserCouponService
{
    OrganizerUserCoupon selectOrganizerUserCouponById(Long userCouponId);

    List<OrganizerUserCoupon> selectOrganizerUserCouponList(OrganizerUserCoupon coupon);

    OrganizerUserCoupon selectOrganizerUserCouponByUserAndCoupon(Long userId, Long couponId);

    int insertOrganizerUserCoupon(OrganizerUserCoupon coupon);

    int updateOrganizerUserCoupon(OrganizerUserCoupon coupon);

    int deleteOrganizerUserCouponById(Long userCouponId);
}
