package com.bishe.organizer.mapper;

import java.util.List;
import com.bishe.organizer.domain.OrganizerUserCoupon;

/**
 * 收纳服务-用户优惠券 Mapper接口
 */
public interface OrganizerUserCouponMapper
{
    OrganizerUserCoupon selectOrganizerUserCouponById(Long userCouponId);

    List<OrganizerUserCoupon> selectOrganizerUserCouponList(OrganizerUserCoupon coupon);

    OrganizerUserCoupon selectOrganizerUserCouponByUserAndCoupon(Long userId, Long couponId);

    int insertOrganizerUserCoupon(OrganizerUserCoupon coupon);

    int updateOrganizerUserCoupon(OrganizerUserCoupon coupon);

    int deleteOrganizerUserCouponById(Long userCouponId);
}
