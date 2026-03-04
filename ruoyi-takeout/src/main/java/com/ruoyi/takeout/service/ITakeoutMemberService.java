package com.ruoyi.takeout.service;

import java.util.List;
import com.ruoyi.takeout.domain.TakeoutMember;

/**
 * 会员信息Service接口
 * 
 * @author ruoyi
 * @date 2025-05-22
 */
public interface ITakeoutMemberService 
{
    public TakeoutMember selectTakeoutMemberById(Long id);
    public TakeoutMember selectTakeoutMemberByOpenid(String openid);
    public List<TakeoutMember> selectTakeoutMemberList(TakeoutMember takeoutMember);
    public int insertTakeoutMember(TakeoutMember takeoutMember);
    public int updateTakeoutMember(TakeoutMember takeoutMember);
    public int deleteTakeoutMemberByIds(Long[] ids);
    public int deleteTakeoutMemberById(Long id);
}
