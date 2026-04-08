package com.bishe.organizer.mapper;

import java.util.List;
import com.bishe.organizer.domain.OrganizerCoupon;

/**
 * 收纳服务-优惠券 Mapper接口
 */
public interface OrganizerCouponMapper
{
    OrganizerCoupon selectOrganizerCouponById(Long couponId);

    List<OrganizerCoupon> selectOrganizerCouponList(OrganizerCoupon coupon);

    int insertOrganizerCoupon(OrganizerCoupon coupon);

    int updateOrganizerCoupon(OrganizerCoupon coupon);

    int updateOrganizerCouponReceive(Long couponId);

    int deleteOrganizerCouponById(Long couponId);

    int deleteOrganizerCouponByIds(Long[] couponIds);
}
