package com.bishe.organizer.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.bishe.common.utils.StringUtils;
import com.bishe.organizer.domain.OrganizerCoupon;
import com.bishe.organizer.mapper.OrganizerCouponMapper;
import com.bishe.organizer.service.IOrganizerCouponService;

/**
 * 收纳服务-优惠券 服务层实现
 */
@Service
public class OrganizerCouponServiceImpl implements IOrganizerCouponService
{
    @Autowired
    private OrganizerCouponMapper couponMapper;

    @Override
    public OrganizerCoupon selectOrganizerCouponById(Long couponId)
    {
        return couponMapper.selectOrganizerCouponById(couponId);
    }

    @Override
    public List<OrganizerCoupon> selectOrganizerCouponList(OrganizerCoupon coupon)
    {
        return couponMapper.selectOrganizerCouponList(coupon);
    }

    @Override
    public int insertOrganizerCoupon(OrganizerCoupon coupon)
    {
        if (StringUtils.isBlank(coupon.getStatus()))
        {
            coupon.setStatus("0");
        }
        if (coupon.getUsedCount() == null)
        {
            coupon.setUsedCount(0);
        }
        if (coupon.getTotalCount() == null)
        {
            coupon.setTotalCount(0);
        }
        return couponMapper.insertOrganizerCoupon(coupon);
    }

    @Override
    public int updateOrganizerCoupon(OrganizerCoupon coupon)
    {
        return couponMapper.updateOrganizerCoupon(coupon);
    }

    @Override
    public int updateOrganizerCouponReceive(Long couponId)
    {
        return couponMapper.updateOrganizerCouponReceive(couponId);
    }

    @Override
    public int deleteOrganizerCouponByIds(Long[] couponIds)
    {
        return couponMapper.deleteOrganizerCouponByIds(couponIds);
    }

    @Override
    public int deleteOrganizerCouponById(Long couponId)
    {
        return couponMapper.deleteOrganizerCouponById(couponId);
    }
}
