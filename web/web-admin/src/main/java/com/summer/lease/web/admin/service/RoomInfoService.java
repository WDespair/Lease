package com.summer.lease.web.admin.service;

import com.summer.lease.model.entity.RoomInfo;
import com.summer.lease.web.admin.vo.room.RoomDetailVo;
import com.summer.lease.web.admin.vo.room.RoomItemVo;
import com.summer.lease.web.admin.vo.room.RoomQueryVo;
import com.summer.lease.web.admin.vo.room.RoomSubmitVo;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author liubo
* @description 针对表【room_info(房间信息表)】的数据库操作Service
* @createDate 2023-07-24 15:48:00
*/
public interface RoomInfoService extends IService<RoomInfo> {

    IPage<RoomItemVo> pageRoomItemByQuery(IPage<RoomItemVo> page, RoomQueryVo queryVo);

    void saveOrUpdateRoom(RoomSubmitVo roomSubmitVo);

    RoomDetailVo getDetailById(Long id);

    void removeRoomById(Long id);
}
