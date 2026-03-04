package com.ruoyi.takeout.mapper;

import java.util.List;
import com.ruoyi.takeout.domain.TakeoutSeckill;

/**
 * 秒杀活动Mapper接口
 */
public interface TakeoutSeckillMapper 
{
    public TakeoutSeckill selectTakeoutSeckillById(Long id);
    public List<TakeoutSeckill> selectTakeoutSeckillList(TakeoutSeckill takeoutSeckill);
    public int insertTakeoutSeckill(TakeoutSeckill takeoutSeckill);
    public int updateTakeoutSeckill(TakeoutSeckill takeoutSeckill);
    public int deleteTakeoutSeckillById(Long id);
}
