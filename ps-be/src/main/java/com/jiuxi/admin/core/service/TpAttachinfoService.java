package com.jiuxi.admin.core.service;

import com.jiuxi.admin.core.bean.entity.TpAttachinfo;
import com.jiuxi.admin.core.bean.vo.TpAttachinfoRefVO;
import com.jiuxi.admin.core.bean.vo.TpAttachinfoVO;

import java.util.List;

/**
 * 附件服务适配器接口
 * 用于兼容旧的代码依赖
 */
public interface TpAttachinfoService {

    int save(TpAttachinfo bean);

    TpAttachinfo view(String attachId);

    List<TpAttachinfoVO> selectByReferIdAndType(String referId, String referType);

    int update(TpAttachinfo bean, String pid);

    /**
     * 删除附件
     * <pre>
     * 根据 referId 和 attachId 删除附件：
     *    如果 referId 为空，则只能删除当前登录人自己创建的附件，物理删除
     *    如果 referId 不为空， 则根据 数据权限 判断是否能够删除，如果权限不对，则抛出异常 逻辑删除
     *</pre>
     *
     * @param attachId: 附件ID
     * @param jwtpid:   JWT用户标识
     * @return int 删除结果
     */
    int remove(String referId, String attachId, String jwtpid);

    /**
     * 物理删除
     *
     * @param attachId: 附件ID
     * @return int 删除结果
     */
    int delete(String attachId);

    int deleteByReferId(TpAttachinfo bean, String pid);

    /**
     * 根据 referId 删除附件
     * @param referId    关联业务主键
     * @param referType  关联业务类型
     * @param pid        操作人员ID
     * @return int 删除结果
     */
    int deleteByReferIdAndReferType(String referId, String referType, String pid);

    /**
     * 批量附件绑定
     * @param list    附件列表
     * @param referId 关联业务主键
     * @param pid     操作人员ID
     */
    void listBand(List<TpAttachinfoRefVO> list, String referId, String pid);

    /**
     * 单类型附件绑定
     * @param vo      附件信息
     * @param referId 关联业务主键
     * @param pid     操作人员ID
     */
    void band(TpAttachinfoRefVO vo, String referId, String pid);

    /**
     * 修改附件的rederId
     *
     * @param attachIds 多个附件id
     * @param referId   业务id
     * @param pid       操作人员id
     * @return void
     */
    void modifyReferId(List<String> attachIds, String referId, String pid);

    /**
     * 逻辑删除附件
     *
     * @param attachId 附件id
     * @param pid      操作人员id
     * @return void
     */
    void deleteByAttachId(String attachId, String pid);
    
    /**
     * 判断附件是否存在 （忽略actived字段）
     *
     * @param attachId 附件ID
     * @return boolean 是否存在
     */
    boolean exists(String attachId);
}