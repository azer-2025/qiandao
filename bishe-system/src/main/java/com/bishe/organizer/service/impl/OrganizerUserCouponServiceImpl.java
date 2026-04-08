package com.bishe.organizer.service.impl;

import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.bishe.common.utils.StringUtils;
import com.bishe.organizer.domain.OrganizerUserCoupon;
import com.bishe.organizer.mapper.OrganizerUserCouponMapper;
import com.bishe.organizer.service.IOrganizerUserCouponService;

/**
 * 收纳服务-用户优惠券 服务层实现
 */
@Service
public class OrganizerUserCouponServiceImpl implements IOrganizerUserCouponService
{
    @Autowired
    private OrganizerUserCouponMapper couponMapper;

    @Override
    public OrganizerUserCoupon selectOrganizerUserCouponById(Long userCouponId)
    {
        return couponMapper.selectOrganizerUserCouponById(userCouponId);
    }

    @Override
    public List<OrganizerUserCoupon> selectOrganizerUserCouponList(OrganizerUserCoupon coupon)
    {
        return couponMapper.selectOrganizerUserCouponList(coupon);
    }

    @Override
    public OrganizerUserCoupon selectOrganizerUserCouponByUserAndCoupon(Long userId, Long couponId)
    {
        return couponMapper.selectOrganizerUserCouponByUserAndCoupon(userId, couponId);
    }

    @Override
    public int insertOrganizerUserCoupon(OrganizerUserCoupon coupon)
    {
        if (StringUtils.isBlank(coupon.getStatus()))
        {
            coupon.setStatus("0");
        }
        if (coupon.getReceiveTime() == null)
        {
            coupon.setReceiveTime(new Date());
        }
        return couponMapper.insertOrganizerUserCoupon(coupon);
    }

    @Override
    public int updateOrganizerUserCoupon(OrganizerUserCoupon coupon)
    {
        return couponMapper.updateOrganizerUserCoupon(coupon);
    }

    @Override
    public int deleteOrganizerUserCouponById(Long userCouponId)
    {
        return couponMapper.deleteOrganizerUserCouponById(userCouponId);
    }
}
