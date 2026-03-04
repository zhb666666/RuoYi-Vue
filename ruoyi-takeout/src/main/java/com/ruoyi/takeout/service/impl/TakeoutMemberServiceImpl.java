package com.ruoyi.takeout.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.takeout.mapper.TakeoutMemberMapper;
import com.ruoyi.takeout.domain.TakeoutMember;
import com.ruoyi.takeout.service.ITakeoutMemberService;

/**
 * 会员信息Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-05-22
 */
@Service
public class TakeoutMemberServiceImpl implements ITakeoutMemberService 
{
    @Autowired
    private TakeoutMemberMapper takeoutMemberMapper;

    @Override
    public TakeoutMember selectTakeoutMemberById(Long id)
    {
        return takeoutMemberMapper.selectTakeoutMemberById(id);
    }

    @Override
    public TakeoutMember selectTakeoutMemberByOpenid(String openid)
    {
        return takeoutMemberMapper.selectTakeoutMemberByOpenid(openid);
    }

    @Override
    public List<TakeoutMember> selectTakeoutMemberList(TakeoutMember takeoutMember)
    {
        return takeoutMemberMapper.selectTakeoutMemberList(takeoutMember);
    }

    @Override
    public int insertTakeoutMember(TakeoutMember takeoutMember)
    {
        takeoutMember.setCreateTime(DateUtils.getNowDate());
        return takeoutMemberMapper.insertTakeoutMember(takeoutMember);
    }

    @Override
    public int updateTakeoutMember(TakeoutMember takeoutMember)
    {
        takeoutMember.setUpdateTime(DateUtils.getNowDate());
        return takeoutMemberMapper.updateTakeoutMember(takeoutMember);
    }

    @Override
    public int deleteTakeoutMemberByIds(Long[] ids)
    {
        return takeoutMemberMapper.deleteTakeoutMemberByIds(ids);
    }

    @Override
    public int deleteTakeoutMemberById(Long id)
    {
        return takeoutMemberMapper.deleteTakeoutMemberById(id);
    }
}
