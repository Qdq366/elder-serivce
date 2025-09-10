-- 菜单 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('老人家属联系人信息', '2000', '1', 'contact', 'manage/contact/index', 1, 0, 'C', '0', '0', 'manage:contact:list', '#', 'admin', sysdate(), '', null, '老人家属联系人信息菜单');

-- 按钮父菜单ID
SELECT @parentId := LAST_INSERT_ID();

-- 按钮 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('老人家属联系人信息查询', @parentId, '1',  '#', '', 1, 0, 'F', '0', '0', 'manage:contact:query',        '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('老人家属联系人信息新增', @parentId, '2',  '#', '', 1, 0, 'F', '0', '0', 'manage:contact:add',          '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('老人家属联系人信息修改', @parentId, '3',  '#', '', 1, 0, 'F', '0', '0', 'manage:contact:edit',         '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('老人家属联系人信息删除', @parentId, '4',  '#', '', 1, 0, 'F', '0', '0', 'manage:contact:remove',       '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('老人家属联系人信息导出', @parentId, '5',  '#', '', 1, 0, 'F', '0', '0', 'manage:contact:export',       '#', 'admin', sysdate(), '', null, '');