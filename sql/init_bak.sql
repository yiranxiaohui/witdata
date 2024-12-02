

drop table if exists t_reservation_log;
create table t_reservation_log (
                                   id bigint auto_increment primary key comment '预约记录ID',
                                   seat_id bigint comment '座位ID',
                                   location varchar(255) comment '位置',
                                   time datetime comment '预约时间',
                                   is_used boolean comment '是否使用(1：使用，0：未使用，-1：已取消)'
) engine InnoDB default charset = utf8mb4 comment '预约记录表';

insert into  t_reservation_log values (null, 1, '图书馆-五楼501-计算机类图书阅览室', now(), '0');
insert into  t_reservation_log values (null, 1, '图书馆-五楼503-综合类图书阅览室', now(), '0');
insert into  t_reservation_log values (null, 1, '图书馆-五楼503-综合类图书阅览室', now(), '0');
insert into  t_reservation_log values (null, 1, '图书馆-五楼503-综合类图书阅览室', now(), '0');

drop table if exists t_user_reservation;
create table t_user_reservation (
                                    id bigint auto_increment primary key comment 'ID',
                                    user_id bigint(64) comment '用户ID',
                                    reservation_id bigint comment '预约记录ID'
) engine InnoDB default charset = utf8mb4 comment '用户预约记录表';

insert into  t_user_reservation values (null, 1001, 1);
insert into  t_user_reservation values (null, 1002, 2);
insert into  t_user_reservation values (null, 45714692509696, 3);
insert into  t_user_reservation values (null, 45714692509696, 4);

drop table if exists t_study_room;
create table t_study_room (
                              st_id int not null auto_increment primary key comment '自习室ID',
                              building varchar(255) comment '建筑物名称',
                              floor varchar(64) comment '楼层信息',
                              room_num varchar(64) comment '房间号码',
                              purpose varchar(255) comment '房间',
                              open_time time comment '开放时间',
                              close_time time comment '关闭时间',
                              seat_total int comment '座位总数'
) engine InnoDB default charset = utf8mb4 comment '自习室表';

insert into t_study_room values (null, '图书馆', '二楼', '207室', '学生共享空间', '07:00:00', '22:30:00', 223);
insert into t_study_room values (null, '图书馆', '三楼', '301室', '文学类图书浏览室', '07:00:00', '22:30:00', 64);
insert into t_study_room values (null, '图书馆', '四楼', '401室', '经济管理类图书阅览室(一)', '07:00:00', '22:30:00', 156);

drop table if exists t_user_community;
create table t_user_community (
                                  id int not null auto_increment primary key comment 'ID',
                                  user_id bigint not null comment '用户ID',
                                  community_id bigint not null comment '社区ID'
) engine InnoDB default charset = utf8mb4 comment '用户社区表';

insert into t_user_community values (null, 45714692509696, 1);
insert into t_user_community values (null, 45714692509696, 2);
insert into t_user_community values (null, 45714692509696, 3);

drop table if exists t_community;
create table t_community (
                             id bigint not null primary key comment '社区ID',
                             name varchar(255) not null comment '社区名',
                             image varchar(255) comment '社区图片地址',
                             del_flag boolean default 0 comment '删除标志（0存在、1删除）',
                             create_time datetime comment '创建时间',
                             remark varchar(500) default null comment '备注'
) engine InnoDB default charset = utf8mb4 comment '社区表';

insert into t_community values (1, '高数一考研地', '/static/log.png', '0', now(), '好');
insert into t_community values (2, '英语一考研地', '/static/log.png', '0', now(), '好');
insert into t_community values (3, '政治一考研地', '/static/log.png', '0', now(), '好');

drop table if exists t_community_label;
create table t_community_label (
                                   id bigint not null primary key comment 'ID',
                                   community_id bigint not null comment '社区ID',
                                   label_id bigint not null comment '标签ID'
) engine InnoDB default charset = utf8mb4 comment '社区标签表';

insert into t_community_label values (1000, 1, 100001);
insert into t_community_label values (1001, 1, 100002);
insert into t_community_label values (1002, 1, 100003);
insert into t_community_label values (1003, 1, 100004);
insert into t_community_label values (1004, 1, 100005);
insert into t_community_label values (1005, 1, 100006);
insert into t_community_label values (1006, 1, 100007);
insert into t_community_label values (1007, 1, 100008);
insert into t_community_label values (1008, 1, 100009);

drop table if exists t_article;
create table t_article (
                           id bigint(64) not null primary key comment '文章ID',
                           theme varchar(255) comment '文章主题',
                           content longtext comment '文章内容',
                           create_time datetime not null comment '创建时间',
                           last_time datetime not null comment '最后编辑时间'
) engine InnoDB default charset = utf8mb4 comment '文章表';

insert into t_article values (123456, '世界，你好1！', 'Flexbox布局也叫Flex布局，弹性盒子布局。它的目标是提供一个更有效地布局、对齐方式，并且能够使父元素在子元素的大小未知或动态变化情况下仍然能够分配好子元素之间的间隙。主要思想是使父元素能够调整子元素的宽度、高度、排列方式，从而更好的适应可用的布局空间。设定为flex布局的元素能够放大子元素使之尽可能填充可用空间，也可以收缩子元素使之不溢出。\nFlex布局更适合小规模的布局，可以简便、完整、响应式的实现各种页面布局。但是，设为Flex布局以后，其子元素的float、clear和vertical-align属性将失效。Flex弹性盒模型的优势在于只需声明布局应该具有的⾏为，⽽不需要给出具体的实现⽅式，浏览器负责完成实际布局，当布局涉及到不定宽度，分布对⻬的场景时，就要优先考虑弹性盒布局。\nFlex布局是一个完整的模块，它包括了一套完整的属性。其中采用 Flex 布局的元素，称为 Flex 容器，简称"容器"。它的所有子元素就是容器成员，称为 Flex 项目，简称"项目"。', now(), now());
insert into t_article values (1234567, '世界，你好2！', 'Flexbox布局也叫Flex布局，弹性盒子布局。它的目标是提供一个更有效地布局、对齐方式，并且能够使父元素在子元素的大小未知或动态变化情况下仍然能够分配好子元素之间的间隙。主要思想是使父元素能够调整子元素的宽度、高度、排列方式，从而更好的适应可用的布局空间。设定为flex布局的元素能够放大子元素使之尽可能填充可用空间，也可以收缩子元素使之不溢出。\nFlex布局更适合小规模的布局，可以简便、完整、响应式的实现各种页面布局。但是，设为Flex布局以后，其子元素的float、clear和vertical-align属性将失效。Flex弹性盒模型的优势在于只需声明布局应该具有的⾏为，⽽不需要给出具体的实现⽅式，浏览器负责完成实际布局，当布局涉及到不定宽度，分布对⻬的场景时，就要优先考虑弹性盒布局。\nFlex布局是一个完整的模块，它包括了一套完整的属性。其中采用 Flex 布局的元素，称为 Flex 容器，简称"容器"。它的所有子元素就是容器成员，称为 Flex 项目，简称"项目"。', now(), now());
insert into t_article values (1234568, '世界，你好3！', 'Flexbox布局也叫Flex布局，弹性盒子布局。它的目标是提供一个更有效地布局、对齐方式，并且能够使父元素在子元素的大小未知或动态变化情况下仍然能够分配好子元素之间的间隙。主要思想是使父元素能够调整子元素的宽度、高度、排列方式，从而更好的适应可用的布局空间。设定为flex布局的元素能够放大子元素使之尽可能填充可用空间，也可以收缩子元素使之不溢出。\nFlex布局更适合小规模的布局，可以简便、完整、响应式的实现各种页面布局。但是，设为Flex布局以后，其子元素的float、clear和vertical-align属性将失效。Flex弹性盒模型的优势在于只需声明布局应该具有的⾏为，⽽不需要给出具体的实现⽅式，浏览器负责完成实际布局，当布局涉及到不定宽度，分布对⻬的场景时，就要优先考虑弹性盒布局。\nFlex布局是一个完整的模块，它包括了一套完整的属性。其中采用 Flex 布局的元素，称为 Flex 容器，简称"容器"。它的所有子元素就是容器成员，称为 Flex 项目，简称"项目"。', now(), now());

drop table if exists t_user_article;
create table t_user_article (
                                id bigint primary key comment 'ID',
                                user_id bigint comment '用户ID',
                                article_id bigint comment '文章ID'
) engine = InnoDB default charset = utf8mb4 comment '用户文章表';

drop table if exists t_article_like;
create table t_article_like (
                                id bigint not null primary key comment 'ID',
                                article_id bigint not null comment '文章ID',
                                liker bigint not null comment '点赞者ID'
) engine = InnoDB default charset = utf8mb4 comment '文章点赞表';

drop table if exists t_article_label;
create table t_article_label (
                                 id int not null auto_increment primary key comment 'ID',
                                 article_id bigint not null comment '文章ID',
                                 label_id bigint not null comment '标签ID'
) engine InnoDB default charset = utf8mb4 comment '文章标签表';

insert into t_article_label values (null, 123456, 100001);
insert into t_article_label values (null, 1234567, 100001);
insert into t_article_label values (null, 1234568, 100001);
insert into t_article_label values (null, 1234569, 100001);
insert into t_article_label values (null, 123456, 100002);
insert into t_article_label values (null, 1234567, 100002);
insert into t_article_label values (null, 123456, 100003);
insert into t_article_label values (null, 1234567, 100003);
insert into t_article_label values (null, 123456, 100004);
insert into t_article_label values (null, 1234567, 100004);
insert into t_article_label values (null, 123456, 100005);
insert into t_article_label values (null, 1234567, 100005);

drop table if exists t_label;
create table t_label (
                         id bigint not null primary key comment '标签ID',
                         type varchar(255) not null comment '标签类型',
                         is_default boolean default false not null comment '是否默认有',
                         name varchar(255) not null comment '标签名'
) engine InnoDB default charset = utf8mb4 comment '标签表';

insert into t_label  values (100001, 'Community', true, '最新');
insert into t_label  values (100002, 'Community', true, '最热');
insert into t_label  values (100003, 'Community', true, '推荐');
insert into t_label  values (100004, 'Community', true, '蓝星计划');
insert into t_label  values (100005, 'Community', true, '只看星主');
insert into t_label values (100006, 'Community', true, '问答');
insert into t_label  values (100007, 'Community', true, '打卡');
insert into t_label  values (100008, 'Community', true, '文件');
insert into t_label  values (100009, 'Community', true, '图片');

drop table if exists t_community_label_article;
create table t_community_label_article (
                                           id bigint not null auto_increment primary key comment 'ID',
                                           community_id bigint not null comment '社区ID',
                                           label_id bigint not null comment '标签ID',
                                           article_id bigint not null comment '文章ID'
) engine InnoDB default charset = utf8mb4 comment '社区标签文章表';

drop table if exists t_menu;
create table t_menu (
                        id bigint not null primary key comment '菜单ID',
                        parent_id bigint comment '父菜单ID',
                        name varchar(32) not null comment '菜单名称',
                        type varchar(32) comment '菜单类型',
                        path varchar(64) comment '菜单路径',
                        component varchar(64) not null comment '组件路径',
                        sort int comment '菜单次序',
                        hidden boolean comment '菜单是否隐藏',
                        icon varchar(255) not null comment '图标',
                        redirect varchar(64) comment '跳转路径',
                        perm varchar(64) comment '按钮权限标识'
) engine = InnoDB charset = utf8mb4 comment '菜单表';

insert into t_menu values (1, 0, '系统管理', 'CATALOG', '/system', 'Layout', 1, false, 'system', '/system/user', null);
insert into t_menu values (2, 1, '用户管理', 'Menu', 'user', 'system/user/index', 1, false, 'user', null, null);

drop table if exists t_menu_role;
create table t_menu_role (
                             id bigint primary key auto_increment comment 'ID',
                             menu_id bigint not null comment '菜单ID',
                             role_id bigint not null comment '角色ID'
) engine = InnoDB charset = utf8mb4 comment '菜单角色表';

insert into t_menu_role values (null, 1, 1);
insert into t_menu_role values (null, 2, 1);


# drop table if exists t_course;
# create table t_course (
                            #     id bigint not null primary key comment '课程ID',
                            #     title varchar(64) comment '课程标题',
                            #     description varchar(255) comment '课程简介',
                            #     cover varchar(255) comment '视频封面地址',
                            #     url varchar(255) comment '课程地址',
                            #     upload_time datetime comment '上传时间',
                            #     update_time datetime comment '最后更新时间'
# ) engine = InnoDB charset = utf8mb4 comment '课程表';
#
# insert into t_course values (1, '高等数学（一）_同济大学_中国大学MOOC(慕课)', '很好', 'http://yanmeng.huinao.top:19000/yanmeng/video/cover/psc.jpg', 'http://yanmeng.huinao.top:19000/yanmeng/video/111111.mp4', now(), now());
# insert into t_course values (2, '高等数学（一）_同济大学_中国大学MOOC(慕课)', '很好', 'http://yanmeng.huinao.top:19000/yanmeng/video/cover/psc.jpg', 'http://yanmeng.huinao.top:19000/yanmeng/video/111111.mp4', now(), now());
# insert into t_course values (3, '高等数学（一）_同济大学_中国大学MOOC(慕课)', '很好', 'http://yanmeng.huinao.top:19000/yanmeng/video/cover/psc.jpg', 'http://yanmeng.huinao.top:19000/yanmeng/video/111111.mp4', now(), now());
# insert into t_course values (4, '高等数学（一）_同济大学_中国大学MOOC(慕课)', '很好', 'http://yanmeng.huinao.top:19000/yanmeng/video/cover/psc.jpg', 'http://yanmeng.huinao.top:19000/yanmeng/video/111111.mp4', now(), now());

drop table if exists t_user_course;
create table t_user_course (
                               id bigint not null primary key auto_increment comment 'ID',
                               user_id bigint not null comment '用户ID',
                               course_id bigint not null comment '课程ID'
) engine = InnoDB charset = utf8mb4 comment '用户课程表';

insert into t_user_course values (null, 45714692509696, 1);

drop table if exists t_question;
create table t_question (
                            id bigint not null primary key comment '题目ID',
                            content text not null comment '题目内容',
                            upload_time datetime comment '上传时间',
                            update_time datetime comment '最后更新时间'
) engine = InnoDB charset = utf8mb4 comment '题目表';

insert into t_question values (1, '世界上最大的洲是什么？', now(), now());
insert into t_question values (2, '计算机编程语言Python的创始人是谁', now(), now());

drop table if exists t_subject;
create table t_subject (
                           id bigint not null primary key comment '题单ID',
                           name varchar(64) not null comment '题单名',
                           level int not null comment '级别',
                           parent_id bigint comment '父题单ID',
                           picture varchar(255) comment '图片链接'
) engine = InnoDB charset = utf8mb4 comment '题单表';

drop table if exists t_subject_question;
create table t_subject_question (
                                    id bigint primary key auto_increment comment 'ID',
                                    subject_id bigint not null comment '题单ID',
                                    question_id bigint not null comment '问题ID'
) engine = InnoDB charset = utf8mb4 comment '题单问题表';

drop table if exists t_user_question_error;
create table t_user_question_error (
                                       id bigint not null primary key auto_increment comment 'ID',
                                       user_id bigint not null comment '用户ID',
                                       question_id bigint not null comment '题目ID',
                                       option_id bigint not null comment '选项ID',
                                       time datetime not null comment '日期时间'
) engine = InnoDB charset = utf8mb4 comment '用户错题表';

drop table if exists t_tag;
create table t_tag (
                       id bigint not null primary key comment '标签ID',
                       name varchar(64) not null comment '标签名'
) engine = InnoDB charset = utf8mb4 comment '标签表';

insert into t_tag values (100, '常识题');
insert into t_tag values (101, '计算机组成原理题');
insert into t_tag values (102, '计算机网络题');
insert into t_tag values (103, '考研英语题');

drop table if exists t_tag_question;
create table t_tag_question (
                                id bigint not null primary key auto_increment comment 'ID',
                                tag_id bigint not null comment '标签ID',
                                question_id bigint not null comment '题目ID'
) engine = InnoDB charset = utf8mb4 comment '标签题目表';

insert into t_tag_question values (null, 100, 1);
insert into t_tag_question values (null, 100, 2);
insert into t_tag_question values (null, 101, 1);
insert into t_tag_question values (null, 101, 2);
insert into t_tag_question values (null, 102, 1);
insert into t_tag_question values (null, 102, 2);
insert into t_tag_question values (null, 103, 1);
insert into t_tag_question values (null, 103, 2);

drop table if exists t_question_option;
create table t_question_option (
                                   id bigint not null primary key comment '选项ID',
                                   question_id bigint not null comment '题目ID',
                                   content varchar(255) not null comment '选项内容',
                                   is_correct boolean not null comment '是否为正确答案'
) engine = InnoDB charset = utf8mb4 comment '题目选项表';

insert into t_question_option values (1, 1, '亚洲', true);
insert into t_question_option values (2, 1, '非洲', false);
insert into t_question_option values (3, 1, '南美洲', false);
insert into t_question_option values (4, 1, '北美洲', false);
insert into t_question_option values (5, 2, 'Guido van Rossum', TRUE);
insert into t_question_option values (6, 2, 'Brendan Eich', FALSE);
insert into t_question_option values (7, 2, 'Dennis Ritchie', FALSE);
insert into t_question_option values (8, 2, 'James Gosling', FALSE);

drop table if exists t_school;
create table t_school (
                          id bigint not null primary key comment '学校ID',
                          name varchar(64) not null comment '学校名',
                          introduction text comment '介绍',
                          scholarship text comment '奖学金',
                          level int default 0 comment '排序',
                          type varchar(16) comment '类型',
                          alpha varchar(2) comment '首字母',
                          province varchar(16) comment '所在地',
                          is_graduate_school boolean comment '是否是考研院校',
                          badge_url varchar(255) comment '校徽路径',
                          is_985 boolean comment '是否是985',
                          is_211 boolean comment '是否是211',
                          is_good boolean comment '是否是双一流'
) engine = InnoDB charset = utf8mb4 comment '学校表';

drop table if exists t_user_school;
create table t_user_school (
                               user_id bigint not null primary key comment '用户ID',
                               school_id bigint not null comment '学校ID'
) engine = InnoDB charset = utf8mb4 comment '用户学校表';

drop table if exists t_dict;
create table t_dict (
                        id bigint not null primary key comment '字典ID',
                        label varchar(64) not null comment '字典名',
                        value varchar(64) not null comment '字典值'
) engine = InnoDB charset = utf8mb4 comment '字典表';
insert into t_dict values (1001, 'sex', '男');
insert into t_dict values (1002, 'sex', '女');
insert into t_dict values (1003, 'sex', '未知');

drop table if exists t_app_version;
create table t_app_version (
                               id bigint primary key comment '版本ID',
                               version varchar(64) not null comment '版本号',
                               content text not null comment '更新内容',
                               upload_time datetime comment '上传时间'
) comment 'APP版本表';

drop table if exists t_user_follow;
create table t_user_follow (
                               id bigint primary key auto_increment comment '关注ID',
                               user_id bigint comment '用户ID',
                               followee bigint comment '被关注者ID',
                               is_del boolean default false comment '是否删除'
) engine = InnoDB charset = utf8mb4 comment '关注表';

drop table if exists t_user_session;
create table t_user_session (
                                id bigint primary key auto_increment comment 'ID',
                                session_id bigint comment '会话ID',
                                user_id bigint comment '用户ID',
                                create_time datetime comment '创建时间'
) engine = InnoDB charset = utf8mb4 comment '聊天会话表';

drop table if exists t_session_message;
create table t_session_message (
                                   id bigint primary key auto_increment comment 'ID',
                                   session_id bigint comment '会话ID',
                                   message_id bigint comment '消息ID',
                                   send_time datetime comment '发送时间'
) engine = InnoDB charset = utf8mb4 comment '会话消息表';

drop table if exists t_message;
create table t_message (
                           id bigint primary key comment '消息ID',
                           sender bigint comment '发送人',
                           content text comment '消息内容',
                           is_del boolean comment '是否删除',
                           time datetime comment '日期时间'
) engine = InnoDB charset = utf8mb4 comment '消息表';

drop table if exists t_question_search;
create table t_question_search
(
    id           bigint        not null comment '用户id',
    question_url varchar(1024) not null comment '图片地址',
    answer       text null comment '回答',
    question     varchar(1024) null comment '问题',
    create_time  timestamp     null comment '创建时间'
)comment '搜题记录';

drop table if exists t_ai_search;
create table t_ai_search
(
    id           bigint        not null comment '用户id',
    question     varchar(1024) null,
    answer       varchar(4096) null,
    create_time  timestamp     null comment '创建时间'
)comment 'ai搜索记录';
INSERT INTO t_perm (perm_name, path, level, status, del_flag, create_time, create_by, remark) VALUES ('upload:image', '/upload/image', 2, '0', '0', null, 1001, '小辉创建的');
INSERT INTO t_role_perm (role_id, perm_id) VALUES (2, 60);

drop table if exists t_review;
create table t_review (
                          id bigint primary key comment '评论ID',
                          content text comment '内容',
                          time datetime comment '时间',
                          is_del boolean comment '是否删除'
) engine = InnoDB charset = utf8mb4 comment '评论表';

drop table if exists t_article_review;
create table t_article_review (
                                  id bigint primary key comment 'ID',
                                  article_id bigint comment '文章ID',
                                  user_id bigint comment '用户ID',
                                  review_id bigint comment '评论ID'
) engine = InnoDB charset = utf8mb4 comment '文章评论表';

drop table if exists t_course;
CREATE TABLE t_course (
                          id BIGINT NOT NULL PRIMARY KEY AUTO_INCREMENT COMMENT '课程ID',
                          name VARCHAR(255) COMMENT '课程名',
                          cover varchar(255) comment '封面',
                          description VARCHAR(255) COMMENT '课程描述',
                          create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                          update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间'
) ENGINE = InnoDB CHARSET = utf8mb4 COMMENT '课程表';

INSERT INTO yanmeng.t_course (id, name, cover, description, create_time, update_time) VALUES (1, '25考研1小时爆杀考研数学概念题', 'https://obsidian-oss-openx.oss-cn-guangzhou.aliyuncs.com/img/DM_20240817215010_001.png', null, '2024-08-16 22:31:22', '2024-08-17 22:00:21');
INSERT INTO yanmeng.t_course (id, name, cover, description, create_time, update_time) VALUES (2, '100句学完5500考研单词（真人带背串讲版）', 'https://obsidian-oss-openx.oss-cn-guangzhou.aliyuncs.com/img/DM_20240817215039_001.jpg', null, '2024-08-16 22:31:22', '2024-08-17 22:00:21');
INSERT INTO yanmeng.t_course (id, name, cover, description, create_time, update_time) VALUES (3, '2025年考研408操作系统习题讲解', 'https://obsidian-oss-openx.oss-cn-guangzhou.aliyuncs.com/img/DM_20240817215440_001.png', null, '2024-08-16 22:31:22', '2024-08-17 22:00:21');
INSERT INTO yanmeng.t_course (id, name, cover, description, create_time, update_time) VALUES (4, '2025肖秀荣考研政治1000题超精简磨耳朵挖空带背', 'https://obsidian-oss-openx.oss-cn-guangzhou.aliyuncs.com/img/DM_20240817215106_001.png', null, '2024-08-16 22:31:22', '2024-08-17 22:00:21');
INSERT INTO yanmeng.t_course (id, name, cover, description, create_time, update_time) VALUES (5, '考研线代6小时速通', 'https://obsidian-oss-openx.oss-cn-guangzhou.aliyuncs.com/img/DM_20240817214912_001.jpg', null, '2024-08-16 22:31:22', '2024-08-17 22:00:21');
INSERT INTO yanmeng.t_course (id, name, cover, description, create_time, update_time) VALUES (6, '考研数学公式速题班', 'https://obsidian-oss-openx.oss-cn-guangzhou.aliyuncs.com/img/DM_20240817215342_001.jpg', null, '2024-08-16 22:31:22', '2024-08-17 22:00:21');
INSERT INTO yanmeng.t_course (id, name, cover, description, create_time, update_time) VALUES (7, '考研数学武忠祥 高等数学0基础课', 'https://obsidian-oss-openx.oss-cn-guangzhou.aliyuncs.com/img/DM_20240817215242_001.jpg', null, '2024-08-16 22:31:22', '2024-08-17 22:00:21');

drop table if exists t_user_viewing_history;
create table t_user_viewing_history (
                                        id bigint primary key comment 'ID',
                                        user_id bigint comment '用户ID',
                                        course_id bigint comment '课程ID',
                                        video_id bigint comment '视频ID',
                                        time datetime comment '时间'
) engine = InnoDB charset = utf8mb4 comment '用户观看记录表';

drop table if exists t_course_video;
CREATE TABLE t_course_video (
                                id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT 'ID',
                                course_id BIGINT COMMENT '课程ID',
                                video_id BIGINT COMMENT '视频ID'
) ENGINE = InnoDB CHARSET = utf8mb4 COMMENT '课程视频表';

INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 1, 1);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 2, 1);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 3, 1);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 4, 1);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 5, 1);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 6, 1);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 7, 1);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 8, 1);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 9, 2);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 10, 2);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 11, 2);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 12, 2);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 13, 2);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 14, 2);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 15, 2);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 16, 2);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 17, 3);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 18, 3);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 19, 3);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 20, 3);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 21, 3);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 22, 3);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 23, 3);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 24, 3);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 25, 3);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 26, 3);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 27, 3);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 28, 3);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 29, 4);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 30, 4);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 31, 4);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 32, 4);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 33, 4);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 34, 4);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 35, 4);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 36, 4);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 37, 4);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 38, 4);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 39, 4);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 40, 5);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 41, 5);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 42, 5);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 43, 5);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 44, 5);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 45, 5);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 46, 5);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 47, 5);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 48, 5);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 49, 5);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 50, 5);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 51, 5);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 52, 5);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 53, 5);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 54, 5);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 55, 5);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 56, 5);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 57, 5);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 58, 5);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 59, 6);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 60, 6);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 61, 6);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 62, 6);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 63, 6);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 64, 6);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 65, 6);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 66, 6);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 67, 6);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 68, 7);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 69, 7);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 70, 7);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 71, 7);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 72, 7);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 73, 7);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 74, 7);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 75, 7);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 76, 7);
INSERT INTO yanmeng.t_course_video (id, course_id, video_id) VALUES (null, 77, 7);

drop table if exists t_video;
create table t_video (
                         id bigint primary key comment '视频ID',
                         name varchar(64) comment '视频名',
                         url varchar(1024) comment '视频地址',
                         create_time datetime comment '创建时间',
                         update_time datetime comment '修改时间'
) engine = InnoDB charset = utf8mb4 comment '视频表';

INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (1, '1.概念题导学（P1）', 'http://120.25.125.227:19000/yanmeng/video/%E3%80%9025%E8%80%83%E7%A0%94%E3%80%911%E5%B0%8F%E6%97%B6%E7%88%86%E6%9D%80%E8%80%83%E7%A0%94%E6%95%B0%E5%AD%A6%E6%A6%82%E5%BF%B5%E9%A2%98%EF%BC%8C%E5%AD%A6%E6%87%82%E9%80%BB%E8%BE%91%E5%90%8E%EF%BC%8C%E9%86%8D%E9%86%90%E7%81%8C%E9%A1%B6%EF%BC%81/1.%E6%A6%82%E5%BF%B5%E9%A2%98%E5%AF%BC%E5%AD%A6%28P1%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (2, '2.第一章函数、极限、连续（1）一一数列概念题（P2）', 'http://120.25.125.227:19000/yanmeng/video/%E3%80%9025%E8%80%83%E7%A0%94%E3%80%911%E5%B0%8F%E6%97%B6%E7%88%86%E6%9D%80%E8%80%83%E7%A0%94%E6%95%B0%E5%AD%A6%E6%A6%82%E5%BF%B5%E9%A2%98%EF%BC%8C%E5%AD%A6%E6%87%82%E9%80%BB%E8%BE%91%E5%90%8E%EF%BC%8C%E9%86%8D%E9%86%90%E7%81%8C%E9%A1%B6%EF%BC%81/2.%E7%AC%AC%E4%B8%80%E7%AB%A0%20%E5%87%BD%E6%95%B0%E3%80%81%E6%9E%81%E9%99%90%E3%80%81%E8%BF%9E%E7%BB%AD%EF%BC%881%EF%BC%89%E2%80%94%E2%80%94%E6%95%B0%E5%88%97%E6%A6%82%E5%BF%B5%E9%A2%98%28P2%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (3, '3.第一章（2）一一极限存在的充要条件（P3）', 'http://120.25.125.227:19000/yanmeng/video/%E3%80%9025%E8%80%83%E7%A0%94%E3%80%911%E5%B0%8F%E6%97%B6%E7%88%86%E6%9D%80%E8%80%83%E7%A0%94%E6%95%B0%E5%AD%A6%E6%A6%82%E5%BF%B5%E9%A2%98%EF%BC%8C%E5%AD%A6%E6%87%82%E9%80%BB%E8%BE%91%E5%90%8E%EF%BC%8C%E9%86%8D%E9%86%90%E7%81%8C%E9%A1%B6%EF%BC%81/3.%E7%AC%AC%E4%B8%80%E7%AB%A0%20%EF%BC%882%EF%BC%89%E2%80%94%E2%80%94%E6%9E%81%E9%99%90%E5%AD%98%E5%9C%A8%E7%9A%84%E5%85%85%E8%A6%81%E6%9D%A1%E4%BB%B6%28P3%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (4, '4.第二章（1）单调性与极值（P4）', 'http://120.25.125.227:19000/yanmeng/video/%E3%80%9025%E8%80%83%E7%A0%94%E3%80%911%E5%B0%8F%E6%97%B6%E7%88%86%E6%9D%80%E8%80%83%E7%A0%94%E6%95%B0%E5%AD%A6%E6%A6%82%E5%BF%B5%E9%A2%98%EF%BC%8C%E5%AD%A6%E6%87%82%E9%80%BB%E8%BE%91%E5%90%8E%EF%BC%8C%E9%86%8D%E9%86%90%E7%81%8C%E9%A1%B6%EF%BC%81/4.%E7%AC%AC%E4%BA%8C%E7%AB%A0%EF%BC%881%EF%BC%89%E5%8D%95%E8%B0%83%E6%80%A7%E4%B8%8E%E6%9E%81%E5%80%BC%28P4%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (5, '5.第二章（2）单调性与凹凸（P5）', 'http://120.25.125.227:19000/yanmeng/video/%E3%80%9025%E8%80%83%E7%A0%94%E3%80%911%E5%B0%8F%E6%97%B6%E7%88%86%E6%9D%80%E8%80%83%E7%A0%94%E6%95%B0%E5%AD%A6%E6%A6%82%E5%BF%B5%E9%A2%98%EF%BC%8C%E5%AD%A6%E6%87%82%E9%80%BB%E8%BE%91%E5%90%8E%EF%BC%8C%E9%86%8D%E9%86%90%E7%81%8C%E9%A1%B6%EF%BC%81/5.%E7%AC%AC%E4%BA%8C%E7%AB%A0%EF%BC%882%EF%BC%89%E5%8D%95%E8%B0%83%E6%80%A7%E4%B8%8E%E5%87%B9%E5%87%B8%28P5%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (6, '6.第三章一元函数积分学（1）连续、可导与可积的关系（P6）', 'http://120.25.125.227:19000/yanmeng/video/%E3%80%9025%E8%80%83%E7%A0%94%E3%80%911%E5%B0%8F%E6%97%B6%E7%88%86%E6%9D%80%E8%80%83%E7%A0%94%E6%95%B0%E5%AD%A6%E6%A6%82%E5%BF%B5%E9%A2%98%EF%BC%8C%E5%AD%A6%E6%87%82%E9%80%BB%E8%BE%91%E5%90%8E%EF%BC%8C%E9%86%8D%E9%86%90%E7%81%8C%E9%A1%B6%EF%BC%81/6.%E7%AC%AC%E4%B8%89%E7%AB%A0%20%E4%B8%80%E5%85%83%E5%87%BD%E6%95%B0%E7%A7%AF%E5%88%86%E5%AD%A6%EF%BC%881%EF%BC%89%20%E8%BF%9E%E7%BB%AD%E3%80%81%E5%8F%AF%E5%AF%BC%E4%B8%8E%E5%8F%AF%E7%A7%AF%E7%9A%84%E5%85%B3%E7%B3%BB%28P6%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (7, '7.第三章一元函数积分学（2）判敛散（P7）', 'http://120.25.125.227:19000/yanmeng/video/%E3%80%9025%E8%80%83%E7%A0%94%E3%80%911%E5%B0%8F%E6%97%B6%E7%88%86%E6%9D%80%E8%80%83%E7%A0%94%E6%95%B0%E5%AD%A6%E6%A6%82%E5%BF%B5%E9%A2%98%EF%BC%8C%E5%AD%A6%E6%87%82%E9%80%BB%E8%BE%91%E5%90%8E%EF%BC%8C%E9%86%8D%E9%86%90%E7%81%8C%E9%A1%B6%EF%BC%81/7.%E7%AC%AC%E4%B8%89%E7%AB%A0%20%E4%B8%80%E5%85%83%E5%87%BD%E6%95%B0%E7%A7%AF%E5%88%86%E5%AD%A6%EF%BC%882%EF%BC%89%E5%88%A4%E6%95%9B%E6%95%A3%28P7%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (8, '8.第三章一元函数积分学（3）奇偶性、周期性与收敛的充要条件（P8）', 'http://120.25.125.227:19000/yanmeng/video/%E3%80%9025%E8%80%83%E7%A0%94%E3%80%911%E5%B0%8F%E6%97%B6%E7%88%86%E6%9D%80%E8%80%83%E7%A0%94%E6%95%B0%E5%AD%A6%E6%A6%82%E5%BF%B5%E9%A2%98%EF%BC%8C%E5%AD%A6%E6%87%82%E9%80%BB%E8%BE%91%E5%90%8E%EF%BC%8C%E9%86%8D%E9%86%90%E7%81%8C%E9%A1%B6%EF%BC%81/8.%E7%AC%AC%E4%B8%89%E7%AB%A0%20%E4%B8%80%E5%85%83%E5%87%BD%E6%95%B0%E7%A7%AF%E5%88%86%E5%AD%A6%EF%BC%883%EF%BC%89%E5%A5%87%E5%81%B6%E6%80%A7%E3%80%81%E5%91%A8%E6%9C%9F%E6%80%A7%E4%B8%8E%E6%94%B6%E6%95%9B%E7%9A%84%E5%85%85%E8%A6%81%E6%9D%A1%E4%BB%B6%28P8%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (9, '100句学完5500考研单词（真人带背串讲版）(P1)', 'http://120.25.125.227:19000/yanmeng/video/100%E5%8F%A5%E5%AD%A6%E5%AE%8C5500%E8%80%83%E7%A0%94%E5%8D%95%E8%AF%8D%EF%BC%88%E7%9C%9F%E4%BA%BA%E5%B8%A6%E8%83%8C%E4%B8%B2%E8%AE%B2%E7%89%88%EF%BC%89/100%E5%8F%A5%E5%AD%A6%E5%AE%8C5500%E8%80%83%E7%A0%94%E5%8D%95%E8%AF%8D%EF%BC%88%E7%9C%9F%E4%BA%BA%E5%B8%A6%E8%83%8C%E4%B8%B2%E8%AE%B2%E7%89%88%EF%BC%89_%20%E8%80%83%E7%A0%94%E8%AF%8D%E6%B1%87%20_%20%E8%80%83%E7%A0%94%E8%8B%B1%E8%AF%AD%20_%20%E8%8B%B1%E8%AF%AD%E5%8D%95%E8%AF%8D%20-%201.%E8%80%83%E7%A0%94%E5%8D%95%E8%AF%8D5500-P1%28Av300749491%2CP1%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (10, '100句学完5500考研单词（真人带背串讲版）(P2)', 'http://120.25.125.227:19000/yanmeng/video/100%E5%8F%A5%E5%AD%A6%E5%AE%8C5500%E8%80%83%E7%A0%94%E5%8D%95%E8%AF%8D%EF%BC%88%E7%9C%9F%E4%BA%BA%E5%B8%A6%E8%83%8C%E4%B8%B2%E8%AE%B2%E7%89%88%EF%BC%89/100%E5%8F%A5%E5%AD%A6%E5%AE%8C5500%E8%80%83%E7%A0%94%E5%8D%95%E8%AF%8D%EF%BC%88%E7%9C%9F%E4%BA%BA%E5%B8%A6%E8%83%8C%E4%B8%B2%E8%AE%B2%E7%89%88%EF%BC%89_%20%E8%80%83%E7%A0%94%E8%AF%8D%E6%B1%87%20_%20%E8%80%83%E7%A0%94%E8%8B%B1%E8%AF%AD%20_%20%E8%8B%B1%E8%AF%AD%E5%8D%95%E8%AF%8D%20-%2010.%E8%80%83%E7%A0%94%E5%8D%95%E8%AF%8D5500-P10%28Av300749491%2CP10%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (11, '100句学完5500考研单词（真人带背串讲版）(P3)', 'http://120.25.125.227:19000/yanmeng/video/100%E5%8F%A5%E5%AD%A6%E5%AE%8C5500%E8%80%83%E7%A0%94%E5%8D%95%E8%AF%8D%EF%BC%88%E7%9C%9F%E4%BA%BA%E5%B8%A6%E8%83%8C%E4%B8%B2%E8%AE%B2%E7%89%88%EF%BC%89/100%E5%8F%A5%E5%AD%A6%E5%AE%8C5500%E8%80%83%E7%A0%94%E5%8D%95%E8%AF%8D%EF%BC%88%E7%9C%9F%E4%BA%BA%E5%B8%A6%E8%83%8C%E4%B8%B2%E8%AE%B2%E7%89%88%EF%BC%89_%20%E8%80%83%E7%A0%94%E8%AF%8D%E6%B1%87%20_%20%E8%80%83%E7%A0%94%E8%8B%B1%E8%AF%AD%20_%20%E8%8B%B1%E8%AF%AD%E5%8D%95%E8%AF%8D%20-%203.%E8%80%83%E7%A0%94%E5%8D%95%E8%AF%8D5500-P3%28Av300749491%2CP3%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (12, '100句学完5500考研单词（真人带背串讲版）(P4)', 'http://120.25.125.227:19000/yanmeng/video/100%E5%8F%A5%E5%AD%A6%E5%AE%8C5500%E8%80%83%E7%A0%94%E5%8D%95%E8%AF%8D%EF%BC%88%E7%9C%9F%E4%BA%BA%E5%B8%A6%E8%83%8C%E4%B8%B2%E8%AE%B2%E7%89%88%EF%BC%89/100%E5%8F%A5%E5%AD%A6%E5%AE%8C5500%E8%80%83%E7%A0%94%E5%8D%95%E8%AF%8D%EF%BC%88%E7%9C%9F%E4%BA%BA%E5%B8%A6%E8%83%8C%E4%B8%B2%E8%AE%B2%E7%89%88%EF%BC%89_%20%E8%80%83%E7%A0%94%E8%AF%8D%E6%B1%87%20_%20%E8%80%83%E7%A0%94%E8%8B%B1%E8%AF%AD%20_%20%E8%8B%B1%E8%AF%AD%E5%8D%95%E8%AF%8D%20-%204.%E8%80%83%E7%A0%94%E5%8D%95%E8%AF%8D5500-P4%28Av300749491%2CP4%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (13, '100句学完5500考研单词（真人带背串讲版）(P5)', 'http://120.25.125.227:19000/yanmeng/video/100%E5%8F%A5%E5%AD%A6%E5%AE%8C5500%E8%80%83%E7%A0%94%E5%8D%95%E8%AF%8D%EF%BC%88%E7%9C%9F%E4%BA%BA%E5%B8%A6%E8%83%8C%E4%B8%B2%E8%AE%B2%E7%89%88%EF%BC%89/100%E5%8F%A5%E5%AD%A6%E5%AE%8C5500%E8%80%83%E7%A0%94%E5%8D%95%E8%AF%8D%EF%BC%88%E7%9C%9F%E4%BA%BA%E5%B8%A6%E8%83%8C%E4%B8%B2%E8%AE%B2%E7%89%88%EF%BC%89_%20%E8%80%83%E7%A0%94%E8%AF%8D%E6%B1%87%20_%20%E8%80%83%E7%A0%94%E8%8B%B1%E8%AF%AD%20_%20%E8%8B%B1%E8%AF%AD%E5%8D%95%E8%AF%8D%20-%205.%E8%80%83%E7%A0%94%E5%8D%95%E8%AF%8D5500-P5%28Av300749491%2CP5%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (14, '100句学完5500考研单词（真人带背串讲版）(P6)', 'http://120.25.125.227:19000/yanmeng/video/100%E5%8F%A5%E5%AD%A6%E5%AE%8C5500%E8%80%83%E7%A0%94%E5%8D%95%E8%AF%8D%EF%BC%88%E7%9C%9F%E4%BA%BA%E5%B8%A6%E8%83%8C%E4%B8%B2%E8%AE%B2%E7%89%88%EF%BC%89/100%E5%8F%A5%E5%AD%A6%E5%AE%8C5500%E8%80%83%E7%A0%94%E5%8D%95%E8%AF%8D%EF%BC%88%E7%9C%9F%E4%BA%BA%E5%B8%A6%E8%83%8C%E4%B8%B2%E8%AE%B2%E7%89%88%EF%BC%89_%20%E8%80%83%E7%A0%94%E8%AF%8D%E6%B1%87%20_%20%E8%80%83%E7%A0%94%E8%8B%B1%E8%AF%AD%20_%20%E8%8B%B1%E8%AF%AD%E5%8D%95%E8%AF%8D%20-%206.%E8%80%83%E7%A0%94%E5%8D%95%E8%AF%8D5500-P6%28Av300749491%2CP6%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (15, '100句学完5500考研单词（真人带背串讲版）(P7)', 'http://120.25.125.227:19000/yanmeng/video/100%E5%8F%A5%E5%AD%A6%E5%AE%8C5500%E8%80%83%E7%A0%94%E5%8D%95%E8%AF%8D%EF%BC%88%E7%9C%9F%E4%BA%BA%E5%B8%A6%E8%83%8C%E4%B8%B2%E8%AE%B2%E7%89%88%EF%BC%89/100%E5%8F%A5%E5%AD%A6%E5%AE%8C5500%E8%80%83%E7%A0%94%E5%8D%95%E8%AF%8D%EF%BC%88%E7%9C%9F%E4%BA%BA%E5%B8%A6%E8%83%8C%E4%B8%B2%E8%AE%B2%E7%89%88%EF%BC%89_%20%E8%80%83%E7%A0%94%E8%AF%8D%E6%B1%87%20_%20%E8%80%83%E7%A0%94%E8%8B%B1%E8%AF%AD%20_%20%E8%8B%B1%E8%AF%AD%E5%8D%95%E8%AF%8D%20-%207.%E8%80%83%E7%A0%94%E5%8D%95%E8%AF%8D5500-P7%28Av300749491%2CP7%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (16, '100句学完5500考研单词（真人带背串讲版）(P8)', 'http://120.25.125.227:19000/yanmeng/video/100%E5%8F%A5%E5%AD%A6%E5%AE%8C5500%E8%80%83%E7%A0%94%E5%8D%95%E8%AF%8D%EF%BC%88%E7%9C%9F%E4%BA%BA%E5%B8%A6%E8%83%8C%E4%B8%B2%E8%AE%B2%E7%89%88%EF%BC%89/100%E5%8F%A5%E5%AD%A6%E5%AE%8C5500%E8%80%83%E7%A0%94%E5%8D%95%E8%AF%8D%EF%BC%88%E7%9C%9F%E4%BA%BA%E5%B8%A6%E8%83%8C%E4%B8%B2%E8%AE%B2%E7%89%88%EF%BC%89_%20%E8%80%83%E7%A0%94%E8%AF%8D%E6%B1%87%20_%20%E8%80%83%E7%A0%94%E8%8B%B1%E8%AF%AD%20_%20%E8%8B%B1%E8%AF%AD%E5%8D%95%E8%AF%8D%20-%208.%E8%80%83%E7%A0%94%E5%8D%95%E8%AF%8D5500-P8%28Av300749491%2CP8%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (17, '1.1-选择1-5', 'http://120.25.125.227:19000/yanmeng/video/2025%E5%B9%B4%E8%80%83%E7%A0%94408%E6%93%8D%E4%BD%9C%E7%B3%BB%E7%BB%9F%E4%B9%A0%E9%A2%98%E8%AE%B2%E8%A7%A3/1.1-%E9%80%89%E6%8B%A91-5.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (18, '1.1-选择11-14', 'http://120.25.125.227:19000/yanmeng/video/2025%E5%B9%B4%E8%80%83%E7%A0%94408%E6%93%8D%E4%BD%9C%E7%B3%BB%E7%BB%9F%E4%B9%A0%E9%A2%98%E8%AE%B2%E8%A7%A3/1.1-%E9%80%89%E6%8B%A911-14.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (19, '1.1-选择6-10', 'http://120.25.125.227:19000/yanmeng/video/2025%E5%B9%B4%E8%80%83%E7%A0%94408%E6%93%8D%E4%BD%9C%E7%B3%BB%E7%BB%9F%E4%B9%A0%E9%A2%98%E8%AE%B2%E8%A7%A3/1.1-%E9%80%89%E6%8B%A96-10.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (20, '2.1-选择11-15', 'http://120.25.125.227:19000/yanmeng/video/2025%E5%B9%B4%E8%80%83%E7%A0%94408%E6%93%8D%E4%BD%9C%E7%B3%BB%E7%BB%9F%E4%B9%A0%E9%A2%98%E8%AE%B2%E8%A7%A3/2.1-%E9%80%89%E6%8B%A911-15.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (21, '2.1-选择31-35', 'http://120.25.125.227:19000/yanmeng/video/2025%E5%B9%B4%E8%80%83%E7%A0%94408%E6%93%8D%E4%BD%9C%E7%B3%BB%E7%BB%9F%E4%B9%A0%E9%A2%98%E8%AE%B2%E8%A7%A3/2.1-%E9%80%89%E6%8B%A931-35.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (22, '2.1-选择41-45', 'http://120.25.125.227:19000/yanmeng/video/2025%E5%B9%B4%E8%80%83%E7%A0%94408%E6%93%8D%E4%BD%9C%E7%B3%BB%E7%BB%9F%E4%B9%A0%E9%A2%98%E8%AE%B2%E8%A7%A3/2.1-%E9%80%89%E6%8B%A941-45.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (23, '2.1-综合1-4', 'http://120.25.125.227:19000/yanmeng/video/2025%E5%B9%B4%E8%80%83%E7%A0%94408%E6%93%8D%E4%BD%9C%E7%B3%BB%E7%BB%9F%E4%B9%A0%E9%A2%98%E8%AE%B2%E8%A7%A3/2.1-%E7%BB%BC%E5%90%881-4.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (24, '2.2-选择16-20', 'http://120.25.125.227:19000/yanmeng/video/2025%E5%B9%B4%E8%80%83%E7%A0%94408%E6%93%8D%E4%BD%9C%E7%B3%BB%E7%BB%9F%E4%B9%A0%E9%A2%98%E8%AE%B2%E8%A7%A3/2.2-%E9%80%89%E6%8B%A916-20.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (25, '2.2-选择21-25', 'http://120.25.125.227:19000/yanmeng/video/2025%E5%B9%B4%E8%80%83%E7%A0%94408%E6%93%8D%E4%BD%9C%E7%B3%BB%E7%BB%9F%E4%B9%A0%E9%A2%98%E8%AE%B2%E8%A7%A3/2.2-%E9%80%89%E6%8B%A921-25.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (26, '2.2-选择26-30', 'http://120.25.125.227:19000/yanmeng/video/2025%E5%B9%B4%E8%80%83%E7%A0%94408%E6%93%8D%E4%BD%9C%E7%B3%BB%E7%BB%9F%E4%B9%A0%E9%A2%98%E8%AE%B2%E8%A7%A3/2.2-%E9%80%89%E6%8B%A926-30.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (27, '2.2-选择41-45', 'http://120.25.125.227:19000/yanmeng/video/2025%E5%B9%B4%E8%80%83%E7%A0%94408%E6%93%8D%E4%BD%9C%E7%B3%BB%E7%BB%9F%E4%B9%A0%E9%A2%98%E8%AE%B2%E8%A7%A3/2.2-%E9%80%89%E6%8B%A941-45.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (28, '2.2-综合6-11', 'http://120.25.125.227:19000/yanmeng/video/2025%E5%B9%B4%E8%80%83%E7%A0%94408%E6%93%8D%E4%BD%9C%E7%B3%BB%E7%BB%9F%E4%B9%A0%E9%A2%98%E8%AE%B2%E8%A7%A3/2.2-%E7%BB%BC%E5%90%886-11.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (29, '1.文稿获取及视频介绍（P1）', 'http://120.25.125.227:19000/yanmeng/video/2025%E8%82%96%E7%A7%80%E8%8D%A3%E8%80%83%E7%A0%94%E6%94%BF%E6%B2%BB1000%E9%A2%98%E8%B6%85%E7%B2%BE%E7%AE%80%E7%A3%A8%E8%80%B3%E6%9C%B5%E6%8C%96%E7%A9%BA%E5%B8%A6%E8%83%8C/1.%E6%96%87%E7%A8%BF%E8%8E%B7%E5%8F%96%E5%8F%8A%E8%A7%86%E9%A2%91%E4%BB%8B%E7%BB%8D%28P1%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (30, '2.马原单选（P2)', 'http://120.25.125.227:19000/yanmeng/video/2025%E8%82%96%E7%A7%80%E8%8D%A3%E8%80%83%E7%A0%94%E6%94%BF%E6%B2%BB1000%E9%A2%98%E8%B6%85%E7%B2%BE%E7%AE%80%E7%A3%A8%E8%80%B3%E6%9C%B5%E6%8C%96%E7%A9%BA%E5%B8%A6%E8%83%8C/2.%E9%A9%AC%E5%8E%9F%E5%8D%95%E9%80%89%28P2%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (31, '3.马原多选（P3)', 'http://120.25.125.227:19000/yanmeng/video/2025%E8%82%96%E7%A7%80%E8%8D%A3%E8%80%83%E7%A0%94%E6%94%BF%E6%B2%BB1000%E9%A2%98%E8%B6%85%E7%B2%BE%E7%AE%80%E7%A3%A8%E8%80%B3%E6%9C%B5%E6%8C%96%E7%A9%BA%E5%B8%A6%E8%83%8C/3.%E9%A9%AC%E5%8E%9F%E5%A4%9A%E9%80%89%28P3%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (32, '4.毛特单选（P4）', 'http://120.25.125.227:19000/yanmeng/video/2025%E8%82%96%E7%A7%80%E8%8D%A3%E8%80%83%E7%A0%94%E6%94%BF%E6%B2%BB1000%E9%A2%98%E8%B6%85%E7%B2%BE%E7%AE%80%E7%A3%A8%E8%80%B3%E6%9C%B5%E6%8C%96%E7%A9%BA%E5%B8%A6%E8%83%8C/4.%E6%AF%9B%E7%89%B9%E5%8D%95%E9%80%89%28P4%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (33, '5.毛特多选（P5）', 'http://120.25.125.227:19000/yanmeng/video/2025%E8%82%96%E7%A7%80%E8%8D%A3%E8%80%83%E7%A0%94%E6%94%BF%E6%B2%BB1000%E9%A2%98%E8%B6%85%E7%B2%BE%E7%AE%80%E7%A3%A8%E8%80%B3%E6%9C%B5%E6%8C%96%E7%A9%BA%E5%B8%A6%E8%83%8C/5.%E6%AF%9B%E7%89%B9%E5%A4%9A%E9%80%89%28P5%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (34, '6.中特单选（P6）', 'http://120.25.125.227:19000/yanmeng/video/2025%E8%82%96%E7%A7%80%E8%8D%A3%E8%80%83%E7%A0%94%E6%94%BF%E6%B2%BB1000%E9%A2%98%E8%B6%85%E7%B2%BE%E7%AE%80%E7%A3%A8%E8%80%B3%E6%9C%B5%E6%8C%96%E7%A9%BA%E5%B8%A6%E8%83%8C/6.%E4%B8%AD%E7%89%B9%E5%8D%95%E9%80%89%28P6%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (35, '7.中特多选（P7）', 'http://120.25.125.227:19000/yanmeng/video/2025%E8%82%96%E7%A7%80%E8%8D%A3%E8%80%83%E7%A0%94%E6%94%BF%E6%B2%BB1000%E9%A2%98%E8%B6%85%E7%B2%BE%E7%AE%80%E7%A3%A8%E8%80%B3%E6%9C%B5%E6%8C%96%E7%A9%BA%E5%B8%A6%E8%83%8C/7.%E4%B8%AD%E7%89%B9%E5%A4%9A%E9%80%89%28P7%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (36, '8.史纲单选（P8）', 'http://120.25.125.227:19000/yanmeng/video/2025%E8%82%96%E7%A7%80%E8%8D%A3%E8%80%83%E7%A0%94%E6%94%BF%E6%B2%BB1000%E9%A2%98%E8%B6%85%E7%B2%BE%E7%AE%80%E7%A3%A8%E8%80%B3%E6%9C%B5%E6%8C%96%E7%A9%BA%E5%B8%A6%E8%83%8C/8.%E5%8F%B2%E7%BA%B2%E5%8D%95%E9%80%89%28P8%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (37, '9.史纲多选（P9）', 'http://120.25.125.227:19000/yanmeng/video/2025%E8%82%96%E7%A7%80%E8%8D%A3%E8%80%83%E7%A0%94%E6%94%BF%E6%B2%BB1000%E9%A2%98%E8%B6%85%E7%B2%BE%E7%AE%80%E7%A3%A8%E8%80%B3%E6%9C%B5%E6%8C%96%E7%A9%BA%E5%B8%A6%E8%83%8C/9.%E5%8F%B2%E7%BA%B2%E5%A4%9A%E9%80%89%28P9%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (38, '10.思修单选(P10)', 'http://120.25.125.227:19000/yanmeng/video/2025%E8%82%96%E7%A7%80%E8%8D%A3%E8%80%83%E7%A0%94%E6%94%BF%E6%B2%BB1000%E9%A2%98%E8%B6%85%E7%B2%BE%E7%AE%80%E7%A3%A8%E8%80%B3%E6%9C%B5%E6%8C%96%E7%A9%BA%E5%B8%A6%E8%83%8C/10.%E6%80%9D%E4%BF%AE%E5%8D%95%E9%80%89%28P10%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (39, '11.思修多选（P11）', 'http://120.25.125.227:19000/yanmeng/video/2025%E8%82%96%E7%A7%80%E8%8D%A3%E8%80%83%E7%A0%94%E6%94%BF%E6%B2%BB1000%E9%A2%98%E8%B6%85%E7%B2%BE%E7%AE%80%E7%A3%A8%E8%80%B3%E6%9C%B5%E6%8C%96%E7%A9%BA%E5%B8%A6%E8%83%8C/11.%E6%80%9D%E4%BF%AE%E5%A4%9A%E9%80%89%28P11%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (40, '1.0课程说明（必看）（P1)', 'http://120.25.125.227:19000/yanmeng/video/%E8%80%83%E7%A0%94%E7%BA%BF%E4%BB%A36%E5%B0%8F%E6%97%B6%E9%80%9F%E9%80%9A/1.0%E8%AF%BE%E7%A8%8B%E8%AF%B4%E6%98%8E%EF%BC%88%E5%BF%85%E7%9C%8B%EF%BC%89%28P1%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (41, '10.9三大工具8冲刺课（P10)', 'http://120.25.125.227:19000/yanmeng/video/%E8%80%83%E7%A0%94%E7%BA%BF%E4%BB%A36%E5%B0%8F%E6%97%B6%E9%80%9F%E9%80%9A/10.9%E4%B8%89%E5%A4%A7%E5%B7%A5%E5%85%B78%E5%86%B2%E5%88%BA%E8%AF%BE%28P10%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (42, '11.10三大工具9冲刺课（P11）', 'http://120.25.125.227:19000/yanmeng/video/%E8%80%83%E7%A0%94%E7%BA%BF%E4%BB%A36%E5%B0%8F%E6%97%B6%E9%80%9F%E9%80%9A/11.10%E4%B8%89%E5%A4%A7%E5%B7%A5%E5%85%B79%E5%86%B2%E5%88%BA%E8%AF%BE%28P11%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (43, '12.11三大工具10冲刺课(P12)mp4', 'http://120.25.125.227:19000/yanmeng/video/%E8%80%83%E7%A0%94%E7%BA%BF%E4%BB%A36%E5%B0%8F%E6%97%B6%E9%80%9F%E9%80%9A/12.11%E4%B8%89%E5%A4%A7%E5%B7%A5%E5%85%B710%E5%86%B2%E5%88%BA%E8%AF%BE%28P12%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (44, '13.12三大工具11冲刺课（P13)', 'http://120.25.125.227:19000/yanmeng/video/%E8%80%83%E7%A0%94%E7%BA%BF%E4%BB%A36%E5%B0%8F%E6%97%B6%E9%80%9F%E9%80%9A/13.12%E4%B8%89%E5%A4%A7%E5%B7%A5%E5%85%B711%E5%86%B2%E5%88%BA%E8%AF%BE%28P13%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (45, '14.13三大工具12冲刺课（P14）', 'http://120.25.125.227:19000/yanmeng/video/%E8%80%83%E7%A0%94%E7%BA%BF%E4%BB%A36%E5%B0%8F%E6%97%B6%E9%80%9F%E9%80%9A/14.13%E4%B8%89%E5%A4%A7%E5%B7%A5%E5%85%B712%E5%86%B2%E5%88%BA%E8%AF%BE%28P14%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (46, '15.14大题爆破1冲刺课（P15）', 'http://120.25.125.227:19000/yanmeng/video/%E8%80%83%E7%A0%94%E7%BA%BF%E4%BB%A36%E5%B0%8F%E6%97%B6%E9%80%9F%E9%80%9A/15.14%E5%A4%A7%E9%A2%98%E7%88%86%E7%A0%B41%E5%86%B2%E5%88%BA%E8%AF%BE%28P15%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (47, '16.15大题爆破2冲刺课（P16）', 'http://120.25.125.227:19000/yanmeng/video/%E8%80%83%E7%A0%94%E7%BA%BF%E4%BB%A36%E5%B0%8F%E6%97%B6%E9%80%9F%E9%80%9A/16.15%E5%A4%A7%E9%A2%98%E7%88%86%E7%A0%B42%E5%86%B2%E5%88%BA%E8%AF%BE%28P16%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (48, '17.16大题爆破3冲刺课（P17）', 'http://120.25.125.227:19000/yanmeng/video/%E8%80%83%E7%A0%94%E7%BA%BF%E4%BB%A36%E5%B0%8F%E6%97%B6%E9%80%9F%E9%80%9A/17.16%E5%A4%A7%E9%A2%98%E7%88%86%E7%A0%B43%E5%86%B2%E5%88%BA%E8%AF%BE%28P17%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (49, '18.17大题爆破4冲刺课（P18）', 'http://120.25.125.227:19000/yanmeng/video/%E8%80%83%E7%A0%94%E7%BA%BF%E4%BB%A36%E5%B0%8F%E6%97%B6%E9%80%9F%E9%80%9A/18.17%E5%A4%A7%E9%A2%98%E7%88%86%E7%A0%B44%E5%86%B2%E5%88%BA%E8%AF%BE%28P18%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (50, '19.18大题爆破5冲刺课（P19）', 'http://120.25.125.227:19000/yanmeng/video/%E8%80%83%E7%A0%94%E7%BA%BF%E4%BB%A36%E5%B0%8F%E6%97%B6%E9%80%9F%E9%80%9A/19.18%E5%A4%A7%E9%A2%98%E7%88%86%E7%A0%B45%E5%86%B2%E5%88%BA%E8%AF%BE%28P19%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (51, '2.1研究对象1冲刺课（P2）', 'http://120.25.125.227:19000/yanmeng/video/%E8%80%83%E7%A0%94%E7%BA%BF%E4%BB%A36%E5%B0%8F%E6%97%B6%E9%80%9F%E9%80%9A/2.1%E7%A0%94%E7%A9%B6%E5%AF%B9%E8%B1%A11%E5%86%B2%E5%88%BA%E8%AF%BE%28P2%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (52, '3.2三大工具1冲刺课（P3）', 'http://120.25.125.227:19000/yanmeng/video/%E8%80%83%E7%A0%94%E7%BA%BF%E4%BB%A36%E5%B0%8F%E6%97%B6%E9%80%9F%E9%80%9A/3.2%E4%B8%89%E5%A4%A7%E5%B7%A5%E5%85%B71%E5%86%B2%E5%88%BA%E8%AF%BE%28P3%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (53, '4.3三大工具2冲刺课（P4）', 'http://120.25.125.227:19000/yanmeng/video/%E8%80%83%E7%A0%94%E7%BA%BF%E4%BB%A36%E5%B0%8F%E6%97%B6%E9%80%9F%E9%80%9A/4.3%E4%B8%89%E5%A4%A7%E5%B7%A5%E5%85%B72%E5%86%B2%E5%88%BA%E8%AF%BE%28P4%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (54, '5.4三大工具3冲刺课（P5)', 'http://120.25.125.227:19000/yanmeng/video/%E8%80%83%E7%A0%94%E7%BA%BF%E4%BB%A36%E5%B0%8F%E6%97%B6%E9%80%9F%E9%80%9A/5.4%E4%B8%89%E5%A4%A7%E5%B7%A5%E5%85%B73%E5%86%B2%E5%88%BA%E8%AF%BE%28P5%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (55, '6.5三大工具4冲刺课（P6)', 'http://120.25.125.227:19000/yanmeng/video/%E8%80%83%E7%A0%94%E7%BA%BF%E4%BB%A36%E5%B0%8F%E6%97%B6%E9%80%9F%E9%80%9A/6.5%E4%B8%89%E5%A4%A7%E5%B7%A5%E5%85%B74%E5%86%B2%E5%88%BA%E8%AF%BE%28P6%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (56, '7.6三大工具5冲刺课(P7)', 'http://120.25.125.227:19000/yanmeng/video/%E8%80%83%E7%A0%94%E7%BA%BF%E4%BB%A36%E5%B0%8F%E6%97%B6%E9%80%9F%E9%80%9A/7.6%E4%B8%89%E5%A4%A7%E5%B7%A5%E5%85%B75%E5%86%B2%E5%88%BA%E8%AF%BE%28P7%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (57, '8.7三大工具6冲刺课(P8)', 'http://120.25.125.227:19000/yanmeng/video/%E8%80%83%E7%A0%94%E7%BA%BF%E4%BB%A36%E5%B0%8F%E6%97%B6%E9%80%9F%E9%80%9A/8.7%E4%B8%89%E5%A4%A7%E5%B7%A5%E5%85%B76%E5%86%B2%E5%88%BA%E8%AF%BE%28P8%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (58, '9.8三大工具7冲刺课(P9)', 'http://120.25.125.227:19000/yanmeng/video/%E8%80%83%E7%A0%94%E7%BA%BF%E4%BB%A36%E5%B0%8F%E6%97%B6%E9%80%9F%E9%80%9A/9.8%E4%B8%89%E5%A4%A7%E5%B7%A5%E5%85%B77%E5%86%B2%E5%88%BA%E8%AF%BE%28P9%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (59, '第1课', 'http://120.25.125.227:19000/yanmeng/video/%E8%80%83%E7%A0%94%E6%95%B0%E5%AD%A6%E5%85%AC%E5%BC%8F%E9%80%9F%E9%A2%98%E7%8F%AD/%E7%AC%AC1.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (60, '第2课', 'http://120.25.125.227:19000/yanmeng/video/%E8%80%83%E7%A0%94%E6%95%B0%E5%AD%A6%E5%85%AC%E5%BC%8F%E9%80%9F%E9%A2%98%E7%8F%AD/%E7%AC%AC2.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (61, '第3课', 'http://120.25.125.227:19000/yanmeng/video/%E8%80%83%E7%A0%94%E6%95%B0%E5%AD%A6%E5%85%AC%E5%BC%8F%E9%80%9F%E9%A2%98%E7%8F%AD/%E7%AC%AC3%E8%AF%BE.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (62, '第4课', 'http://120.25.125.227:19000/yanmeng/video/%E8%80%83%E7%A0%94%E6%95%B0%E5%AD%A6%E5%85%AC%E5%BC%8F%E9%80%9F%E9%A2%98%E7%8F%AD/%E7%AC%AC4%E8%AF%BE.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (63, '第5课', 'http://120.25.125.227:19000/yanmeng/video/%E8%80%83%E7%A0%94%E6%95%B0%E5%AD%A6%E5%85%AC%E5%BC%8F%E9%80%9F%E9%A2%98%E7%8F%AD/%E7%AC%AC5%E8%AF%BE.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (64, '第6课', 'http://120.25.125.227:19000/yanmeng/video/%E8%80%83%E7%A0%94%E6%95%B0%E5%AD%A6%E5%85%AC%E5%BC%8F%E9%80%9F%E9%A2%98%E7%8F%AD/%E7%AC%AC6%E8%AF%BE.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (65, '第7课', 'http://120.25.125.227:19000/yanmeng/video/%E8%80%83%E7%A0%94%E6%95%B0%E5%AD%A6%E5%85%AC%E5%BC%8F%E9%80%9F%E9%A2%98%E7%8F%AD/%E7%AC%AC7%E8%AF%BE.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (66, '第8课', 'http://120.25.125.227:19000/yanmeng/video/%E8%80%83%E7%A0%94%E6%95%B0%E5%AD%A6%E5%85%AC%E5%BC%8F%E9%80%9F%E9%A2%98%E7%8F%AD/%E7%AC%AC8%E8%AF%BE.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (67, '第9课', 'http://120.25.125.227:19000/yanmeng/video/%E8%80%83%E7%A0%94%E6%95%B0%E5%AD%A6%E5%85%AC%E5%BC%8F%E9%80%9F%E9%A2%98%E7%8F%AD/%E7%AC%AC9%E8%AF%BE.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (68, '1.01函数与极限绪论（P1）', 'http://120.25.125.227:19000/yanmeng/video/%E8%80%83%E7%A0%94%E6%95%B0%E5%AD%A6%E6%AD%A6%E5%BF%A0%E7%A5%A5%20%E9%AB%98%E7%AD%89%E6%95%B0%E5%AD%A60%E5%9F%BA%E7%A1%80%E8%AF%BE/1.01%E5%87%BD%E6%95%B0%E4%B8%8E%E6%9E%81%E9%99%90%20%E7%BB%AA%E8%AE%BA%28P1%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (69, '10.01.函数与极限第六节极限存在法则两个重要极限01（P10）', 'http://120.25.125.227:19000/yanmeng/video/%E8%80%83%E7%A0%94%E6%95%B0%E5%AD%A6%E6%AD%A6%E5%BF%A0%E7%A5%A5%20%E9%AB%98%E7%AD%89%E6%95%B0%E5%AD%A60%E5%9F%BA%E7%A1%80%E8%AF%BE/10.01.%E5%87%BD%E6%95%B0%E4%B8%8E%E6%9E%81%E9%99%90%E7%AC%AC%E5%85%AD%E8%8A%82%20%E6%9E%81%E9%99%90%E5%AD%98%E5%9C%A8%E6%B3%95%E5%88%99%20%E4%B8%A4%E4%B8%AA%E9%87%8D%E8%A6%81%E6%9E%81%E9%99%90%2001%28P10%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (70, '2.01.函数与极限第一节映射与函数01（P2）', 'http://120.25.125.227:19000/yanmeng/video/%E8%80%83%E7%A0%94%E6%95%B0%E5%AD%A6%E6%AD%A6%E5%BF%A0%E7%A5%A5%20%E9%AB%98%E7%AD%89%E6%95%B0%E5%AD%A60%E5%9F%BA%E7%A1%80%E8%AF%BE/2.01.%E5%87%BD%E6%95%B0%E4%B8%8E%E6%9E%81%E9%99%90%E7%AC%AC%E4%B8%80%E8%8A%82%20%20%E6%98%A0%E5%B0%84%E4%B8%8E%E5%87%BD%E6%95%B0%2001%28P2%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (71, '3.01.函数与极限第一节映射与函数02（P3）', 'http://120.25.125.227:19000/yanmeng/video/%E8%80%83%E7%A0%94%E6%95%B0%E5%AD%A6%E6%AD%A6%E5%BF%A0%E7%A5%A5%20%E9%AB%98%E7%AD%89%E6%95%B0%E5%AD%A60%E5%9F%BA%E7%A1%80%E8%AF%BE/3.01.%E5%87%BD%E6%95%B0%E4%B8%8E%E6%9E%81%E9%99%90%E7%AC%AC%E4%B8%80%E8%8A%82%20%20%E6%98%A0%E5%B0%84%E4%B8%8E%E5%87%BD%E6%95%B0%2002%28P3%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (72, '4.01.函数与极限第二节数列极限01（P4)', 'http://120.25.125.227:19000/yanmeng/video/%E8%80%83%E7%A0%94%E6%95%B0%E5%AD%A6%E6%AD%A6%E5%BF%A0%E7%A5%A5%20%E9%AB%98%E7%AD%89%E6%95%B0%E5%AD%A60%E5%9F%BA%E7%A1%80%E8%AF%BE/4.01.%E5%87%BD%E6%95%B0%E4%B8%8E%E6%9E%81%E9%99%90%E7%AC%AC%E4%BA%8C%E8%8A%82%20%E6%95%B0%E5%88%97%E6%9E%81%E9%99%9001%28P4%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (73, '5.01.函数与极限第二节数列的极限02（P5）', 'http://120.25.125.227:19000/yanmeng/video/%E8%80%83%E7%A0%94%E6%95%B0%E5%AD%A6%E6%AD%A6%E5%BF%A0%E7%A5%A5%20%E9%AB%98%E7%AD%89%E6%95%B0%E5%AD%A60%E5%9F%BA%E7%A1%80%E8%AF%BE/5.01.%E5%87%BD%E6%95%B0%E4%B8%8E%E6%9E%81%E9%99%90%E7%AC%AC%E4%BA%8C%E8%8A%82%20%E6%95%B0%E5%88%97%E7%9A%84%E6%9E%81%E9%99%9002%28P5%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (74, '6.01函数与极限第三节函数的极限01（P6）', 'http://120.25.125.227:19000/yanmeng/video/%E8%80%83%E7%A0%94%E6%95%B0%E5%AD%A6%E6%AD%A6%E5%BF%A0%E7%A5%A5%20%E9%AB%98%E7%AD%89%E6%95%B0%E5%AD%A60%E5%9F%BA%E7%A1%80%E8%AF%BE/6.01%E5%87%BD%E6%95%B0%E4%B8%8E%E6%9E%81%E9%99%90%E7%AC%AC%E4%B8%89%E8%8A%82%20%E5%87%BD%E6%95%B0%E7%9A%84%E6%9E%81%E9%99%9001%28P6%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (75, '7.01函数与极限第三节函数的极限02（P7）', 'http://120.25.125.227:19000/yanmeng/video/%E8%80%83%E7%A0%94%E6%95%B0%E5%AD%A6%E6%AD%A6%E5%BF%A0%E7%A5%A5%20%E9%AB%98%E7%AD%89%E6%95%B0%E5%AD%A60%E5%9F%BA%E7%A1%80%E8%AF%BE/7.01%E5%87%BD%E6%95%B0%E4%B8%8E%E6%9E%81%E9%99%90%E7%AC%AC%E4%B8%89%E8%8A%82%20%E5%87%BD%E6%95%B0%E7%9A%84%E6%9E%81%E9%99%9002%28P7%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (76, '8.01.函数与极限第四节无穷小与无穷大（P8）', 'http://120.25.125.227:19000/yanmeng/video/%E8%80%83%E7%A0%94%E6%95%B0%E5%AD%A6%E6%AD%A6%E5%BF%A0%E7%A5%A5%20%E9%AB%98%E7%AD%89%E6%95%B0%E5%AD%A60%E5%9F%BA%E7%A1%80%E8%AF%BE/8.01.%E5%87%BD%E6%95%B0%E4%B8%8E%E6%9E%81%E9%99%90%E7%AC%AC%E5%9B%9B%E8%8A%82%20%E6%97%A0%E7%A9%B7%E5%B0%8F%E4%B8%8E%E6%97%A0%E7%A9%B7%E5%A4%A7%28P8%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
INSERT INTO yanmeng.t_video (id, name, url, create_time, update_time) VALUES (77, '9.01.函数与极限第五节极限运算法则（P9）', 'http://120.25.125.227:19000/yanmeng/video/%E8%80%83%E7%A0%94%E6%95%B0%E5%AD%A6%E6%AD%A6%E5%BF%A0%E7%A5%A5%20%E9%AB%98%E7%AD%89%E6%95%B0%E5%AD%A60%E5%9F%BA%E7%A1%80%E8%AF%BE/9.01.%E5%87%BD%E6%95%B0%E4%B8%8E%E6%9E%81%E9%99%90%E7%AC%AC%E4%BA%94%E8%8A%82%20%E6%9E%81%E9%99%90%E8%BF%90%E7%AE%97%E6%B3%95%E5%88%99%28P9%29.mp4', '2024-08-16 22:55:21', '2024-08-16 22:55:21');
