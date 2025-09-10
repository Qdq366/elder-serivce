-- 菜单 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('老人基本信息档案', '2000', '1', 'elderInfo', 'manage/elderInfo/index', 1, 0, 'C', '0', '0', 'manage:elderInfo:list', '#', 'admin', sysdate(), '', null, '老人基本信息档案菜单');

-- 按钮父菜单ID
SELECT @parentId := LAST_INSERT_ID();

-- 按钮 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('老人基本信息档案查询', @parentId, '1',  '#', '', 1, 0, 'F', '0', '0', 'manage:elderInfo:query',        '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('老人基本信息档案新增', @parentId, '2',  '#', '', 1, 0, 'F', '0', '0', 'manage:elderInfo:add',          '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('老人基本信息档案修改', @parentId, '3',  '#', '', 1, 0, 'F', '0', '0', 'manage:elderInfo:edit',         '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('老人基本信息档案删除', @parentId, '4',  '#', '', 1, 0, 'F', '0', '0', 'manage:elderInfo:remove',       '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('老人基本信息档案导出', @parentId, '5',  '#', '', 1, 0, 'F', '0', '0', 'manage:elderInfo:export',       '#', 'admin', sysdate(), '', null, '');