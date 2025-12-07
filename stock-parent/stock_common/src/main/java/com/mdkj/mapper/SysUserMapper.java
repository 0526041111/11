package com.mdkj.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.mdkj.domain.SysUser;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface SysUserMapper extends BaseMapper<SysUser> {
    @Select("select * from sys_user where username=#{userName}")
    SysUser findByUsername(@Param("userName")String userName);

    SysUser findByUserName(String username);
}
