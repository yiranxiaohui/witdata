use witdata;

drop table if exists t_user;
create table t_user (
    id bigint not null auto_increment primary key comment '用户ID',
    username varchar(32) comment '用户名',
    password varchar(65) comment '密码',
    nickname varchar(32) comment '昵称',
    sex varchar(2) default '未知' comment '性别',
    avatar varchar(128) comment '头像路径',
    phone varchar(32) comment '电话',
    email varchar(32) comment '邮箱',
    status int1 default 1 not null comment '账号状态（1启用、0停用）',
    deleted int1 default 0 not null comment '删除标志（0存在、1删除）',
    last_login_ip varchar(128) default '' comment '最后登录IP',
    last_login_time datetime comment '最后登录时间',
    create_time datetime comment '创建时间',
    create_by bigint comment '创建者ID',
    remark varchar(500) default null comment '备注'
) engine InnoDB default charset = utf8mb4 comment '用户表';

insert into t_user values (null,'xiaoming','fcd92f52d5134f33bb60f6032255c5f8$aae7ed27d74de818a26d6e4f571fdbd3','小明',null,null,null,null, 1 , 0,null,now(), now(),  null, null);
insert into t_user values (null,'admin','2744504e3828528d0daad470ef6e0af8','管理员',null,null,null,null, 1 , 0,null,now(),now(), null,null);

drop table if exists t_role;
create table t_role (
    id bigint not null auto_increment primary key comment '角色ID',
    name varchar(32) comment '角色名称',
    code varchar(32) comment '角色编码',
    status boolean default true comment '角色状态（true正常、false停用）',
    del_flag boolean default false comment '删除标志（false存在、true删除）',
    create_time datetime comment '创建时间',
    create_by bigint comment '创建者ID',
    remark varchar(500) default null comment '备注'
) engine InnoDB default charset = utf8mb4 comment '角色表';

insert into t_role values (null, '管理员', 'ADMIN',null, null, now(), null, null);
insert into t_role values (null, '用户','USER', null, null, now(), null, null);

drop table if exists t_perm;
create table t_perm (
    id bigint not null auto_increment primary key comment '权限ID',
    name varchar(64) comment '权限名称',
    code varchar(32) comment '权限编码',
    path varchar(64) comment '路径',
    level int comment '权限级别',
    status boolean default true comment '权限状态（true正常、false停用）',
    del_flag boolean default false comment '删除标志（false存在、true删除）',
    create_time datetime comment '创建时间',
    create_by bigint comment '创建者ID',
    remark varchar(500) default null comment '备注'
) engine InnoDB default charset = utf8mb4 comment '权限表';

drop table if exists t_role_perm;
create table t_role_perm (
    id bigint auto_increment primary key comment 'ID',
    role_id bigint comment '角色ID',
    perm_id bigint comment '权限ID'
) engine InnoDB default charset = utf8mb4 comment '角色权限表';

drop table if exists t_user_perm;
create table t_user_perm (
    id bigint auto_increment primary key comment 'ID',
    user_id bigint comment '用户ID',
    perm_id bigint comment '权限ID'
) engine InnoDB default charset = utf8mb4 comment '用户权限表';

drop table if exists t_user_role;
create table t_user_role (
    id bigint auto_increment primary key comment 'ID',
    user_id bigint comment '用户ID',
    role_id bigint comment '角色ID'
) engine InnoDB default charset = utf8mb4 comment '用户角色表';

drop table if exists t_user_follow;
create table t_user_follow (
    id bigint primary key auto_increment comment '关注ID',
    user_id bigint comment '用户ID',
    followee_id bigint comment '被关注者ID',
    is_del boolean default false comment '是否删除'
) engine = InnoDB charset = utf8mb4 comment '用户关注表';

drop table if exists t_session_message;
create table t_session_message (
    id bigint primary key auto_increment comment '会话消息ID',
    session_id bigint comment '会话ID',
    sender_id bigint comment '发送人ID',
    content text comment '消息内容',
    send_time datetime comment '发送时间',
    read_state boolean not null default false comment '阅读状态：0未读，1已读'
) engine = InnoDB charset = utf8mb4 comment '会话消息表';

drop table if exists t_user_session;
create table t_user_session (
    id bigint primary key auto_increment comment '会话ID',
    sender_id bigint comment '发送者ID',
    receiver_id bigint comment '接收者ID',
    create_time datetime comment '创建时间'
) engine = InnoDB charset = utf8mb4 comment '用户会话表';

drop table if exists t_user_instance;
create table t_user_instance (
    id bigint primary key auto_increment comment 'ID',
    instance_id bigint comment '实例ID',
    container_id varchar(255) comment '容器ID',
    user_id bigint comment '用户ID',
    del_flag boolean comment '是否删除',
    created datetime comment '创建时间',
    updated datetime comment '更新时间'
) engine = InnoDB charset = utf8mb4 comment '用户实例表';

drop table if exists t_docker_execute;
create table t_docker_execute (
    id varchar(255) primary key comment '终端ID',
    instance_id bigint comment '实例ID',
    container_id varchar(255) comment '容器ID',
    created datetime comment '创建时间'
) engine = InnoDB charset = utf8mb4 comment 'Docker终端表';

drop table if exists t_instance;
create table t_instance (
    id bigint primary key comment '实例ID',
    name varchar(255) comment '实例名字',
    ip varchar(255) comment 'IP',
    status varchar(255) comment '状态',
    total_memory bigint comment '总内存',
    used_memory bigint comment '已用内存',
    memoryUsage int comment '内存占用率',
    created datetime comment '创建时间',
    updated datetime comment '更新时间'
) engine = InnoDB charset = utf8mb4 comment '实例表';

drop table if exists t_environment;
create table t_environment (
    id bigint primary key comment '环境ID',
    name varchar(255) comment '环境名',
    type varchar(255) comment '环境类型',
    image_name varchar(255) comment '镜像名',
    container_env text comment '容器环境',
    prefix_command text comment '前置命令',
    suffix_command text comment '后置命令'
) engine = InnoDB charset = utf8mb4 comment '环境表';

drop table if exists t_user_code;
create table t_user_code (
    id bigint primary key comment 'ID',
    name varchar(255) comment '编码环境名',
    user_id bigint comment '用户ID',
    instance_id bigint comment '实例ID',
    environment_id bigint comment '环境ID',
    container_id varchar(255) comment '容器ID'
) engine = InnoDB charset = utf8mb4 comment '用户编码表';

drop table if exists t_code_content;
create table t_code_content (
    id bigint primary key comment 'ID',
    code_id bigint comment '编码环境ID',
    content text comment '内容',
    created datetime comment '创建时间',
    updated datetime comment '更新时间'
) engine = InnoDB charset = utf8mb4 comment '编码内容表';

drop table if exists t_version;
create table t_version (
    id bigint primary key comment '版本ID',
    name varchar(255) comment '版本名',
    url varchar(255) comment '版本地址',
    content text not null comment '更新内容',
    upload_time datetime comment '上传时间'
) engine = InnoDB charset = utf8mb4 comment '应用版本表';

drop table if exists t_community;
create table t_community (
    id bigint not null primary key comment '社区ID',
    name varchar(255) not null comment '社区名',
    url varchar(255) comment '社区图片地址',
    description text comment '社区介绍',
    title varchar(255) comment '成员称号',
    del_flag boolean default 0 comment '删除标志（0存在、1删除）',
    create_time datetime comment '创建时间',
    creator bigint comment '创建者',
    remark varchar(500) default null comment '备注'
) engine InnoDB default charset = utf8mb4 comment '社区表';

drop table if exists t_community_member;
create table t_community_member (
    id bigint primary key comment 'ID',
    community_id bigint comment '社区ID',
    user_id bigint comment '用户ID',
    join_date datetime comment '加入时间'
) engine InnoDB default charset = utf8mb4 comment '社区成员表';

drop table if exists t_log;
create table t_log (
    id bigint primary key comment '日志ID',
    user_id bigint comment '用户ID',
    ip varchar(255) comment 'IP',
    platform varchar(255) comment '平台',
    type varchar(255) comment '操作类型',
    content varchar(255) comment '内容',
    created datetime comment '创建时间'
) engine InnoDB default charset = utf8mb4 comment '日志表';

drop table if exists t_tag;
create table t_tag (
    id bigint primary key comment '标签ID',
    name varchar(255) comment '标签名',
    type varchar(255) comment '标签类型',
    created datetime comment '创建时间',
    updated datetime comment '更新时间'
) engine InnoDB default charset = utf8mb4 comment '标签表';

drop table if exists t_community_tag;
create table t_community_tag (
    id bigint primary key comment 'ID',
    community_id bigint comment '社区ID',
    tag_id bigint comment '标签ID',
    created datetime comment '创建时间',
    updated datetime comment '更新时间'
) engine InnoDB default charset = utf8mb4 comment '社区标签表';

drop table if exists t_community_article;
create table t_community_article (
    id bigint primary key comment '文章ID',
    community_id bigint comment '社区ID',
    tag_id bigint comment '标签ID',
    content varchar(255) comment '内容',
    author_id bigint comment '作者',
    created datetime comment '创建时间',
    updated datetime comment '更新时间'
) engine InnoDB default charset = utf8mb4 comment '社区文章表';

drop table if exists t_article_like;
create table t_article_like (
    id bigint primary key comment '喜欢ID',
    article_id bigint comment '文章ID',
    user_id bigint comment '用户ID',
    created datetime comment '创建时间'
) engine InnoDB default charset = utf8mb4 comment '文章喜欢表';

drop table if exists t_comment_like;
CREATE TABLE t_comment_like
(
    id BIGINT NOT NULL COMMENT '喜欢ID'
        PRIMARY KEY,
    comment_id BIGINT NOT NULL COMMENT '评论ID，关联t_article_comment.id',
    user_id BIGINT NOT NULL COMMENT '用户ID',
    created DATETIME NULL COMMENT '创建时间'
)engine InnoDB default charset = utf8mb4 comment '评论喜欢表';

drop table if exists t_article_share;
create table t_article_share (
    id bigint primary key comment '转发ID',
    article_id bigint comment '文章ID',
    user_id bigint comment '用户ID',
    created datetime comment '创建时间'
) engine InnoDB default charset = utf8mb4 comment '文章转发表';

drop table if exists t_article_comment;
create table t_article_comment (
    id bigint primary key comment '评论ID',
    article_id bigint comment '文章ID',
    user_id bigint comment '用户ID',
    content text comment '评论内容',
    created datetime comment '创建时间'
) engine InnoDB default charset = utf8mb4 comment '文章评论表';

drop table if exists t_article_sub_comment;
CREATE TABLE t_article_sub_comment
(
    id BIGINT NOT NULL COMMENT '二级评论ID' PRIMARY KEY,
    parent_comment_id BIGINT NOT NULL COMMENT '父评论ID，关联t_article_comment.id',
    article_id BIGINT NULL COMMENT '文章ID',
    user_id BIGINT NULL COMMENT '用户ID',
    content TEXT NULL COMMENT '评论内容',
    created DATETIME NULL COMMENT '创建时间'
) engine InnoDB default charset = utf8mb4 comment '文章二级评论表';

drop table if exists t_subject;
create table t_subject (
    id bigint primary key comment '题单ID',
    name varchar(255) comment '题单名',
    avatar varchar(255) comment '题单图片',
    creator bigint comment '创建者',
    created datetime comment '创建时间',
    updated datetime comment '更新时间'
) engine InnoDB default charset = utf8mb4 comment '题单表';

drop table if exists t_question;
create table t_question (
    id bigint auto_increment primary key comment '题目ID',
    title text comment '题目',
    type varchar(255) comment '题目类型',
    answer json comment '答案',
    score int comment '分数',
    created datetime comment '创建时间',
    updated datetime comment '更新时间'
) engine InnoDB default charset = utf8mb4 comment '题目表';

drop table if exists t_subject_question;
create table t_subject_question (
    id bigint primary key comment 'ID',
    subject_id bigint comment '题单ID',
    question_id bigint comment '题目ID',
    joined datetime comment '加入时间'
) engine InnoDB default charset = utf8mb4 comment '题单题目表';

drop table if exists t_exercise_records;
create table t_exercise_records (
    id bigint primary key comment 'ID',
    user_id bigint comment '用户ID',
    question_id bigint comment '题目ID',
    score float comment '得分',
    create_time datetime comment '创建时间',
    submit_time datetime comment '提交时间',
    user_answer json comment '用户答案',
    is_correct boolean comment '是否正确'
) engine InnoDB default charset = utf8mb4 comment '做题记录表';

drop table if exists t_sql_check;
create table t_sql_check (
    id bigint primary key comment 'ID',
    user_id bigint comment '用户ID',
    subject_id bigint comment '提单ID',
    question_id bigint comment '题目ID',
    content text comment 'SQL内容',
    multiplicity float comment '重复度',
    create_time datetime comment '创建时间'
) engine InnoDB default charset = utf8mb4 comment 'SQL语句检查表';

drop table if exists user_learning_session;
create table user_learning_session
(
    user_id bigint primary key,
    starttime bigint,
    totaltime bigint default 0,
    lastactivitytime bigint,
    status enum ('ACTIVE', 'INACTIVE') default 'ACTIVE',
    username varchar(32)
) engine InnoDB default charset = utf8mb4 comment '学情分析表';

-- 课程表
DROP TABLE IF EXISTS `t_courses`;
CREATE TABLE `t_courses` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '课程ID',
  `name` varchar(100) NOT NULL COMMENT '课程名称',
  `code` varchar(20) DEFAULT NULL COMMENT '课程代码',
  `term` tinyint(1) NOT NULL COMMENT '学期',
  `cover_image` varchar(255) DEFAULT NULL COMMENT '封面图片URL',
  `description` text NOT NULL COMMENT '课程描述',
  `requirements` text DEFAULT NULL COMMENT '学习要求',
  `allow_free_join` tinyint(1) NOT NULL DEFAULT 1 COMMENT '是否允许自由加入',
  `enable_assignment` tinyint(1) NOT NULL DEFAULT 1 COMMENT '是否开启作业功能',
  `enable_exam` tinyint(1) NOT NULL DEFAULT 1 COMMENT '是否开启考试功能',
  `join_code` varchar(6) DEFAULT NULL COMMENT '加课验证码',
  `max_students` int DEFAULT NULL COMMENT '人数上限',
  `status` tinyint(1) NOT NULL DEFAULT 1 COMMENT '课程状态：未启用0，已启用1',
  `creator_id` varchar(32) NOT NULL COMMENT '创建者ID',
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='课程表';


-- 课程时间表
DROP TABLE IF EXISTS `t_course_schedules`;
CREATE TABLE `t_course_schedules` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '课程时间ID',
  `course_id` bigint NOT NULL COMMENT '课程ID',
  `day_of_week` tinyint NOT NULL COMMENT '星期几(0-6)',
  `start_time` time NOT NULL COMMENT '开始时间',
  `end_time` time NOT NULL COMMENT '结束时间',
  `classroom` varchar(50) DEFAULT NULL COMMENT '教室',
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='课程时间表';

-- 课程成员表
DROP TABLE IF EXISTS `t_course_members`;
CREATE TABLE `t_course_members` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '课程成员ID',
  `course_id` bigint NOT NULL COMMENT '课程ID',
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `role` tinyint NOT NULL COMMENT '角色：教师0，助教1，学生2',
  `join_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '加入时间',
  `status` tinyint(1) NOT NULL DEFAULT 1 COMMENT '状态：未启用0，已启用1',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_course_user` (`course_id`,`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='课程成员表';

-- 课程题单表
DROP TABLE IF EXISTS `t_course_subjects`;
CREATE TABLE `t_course_subjects` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '课程题单ID',
  `course_id` bigint NOT NULL COMMENT '课程ID',
  `subject_id` bigint NOT NULL COMMENT '题单ID',
  `type` tinyint NOT NULL COMMENT '模式：考试0，作业1',
  `start_time` timestamp NOT NULL COMMENT '开始时间',
  `end_time` timestamp NOT NULL COMMENT '结束时间',
  `status` tinyint(1) NOT NULL DEFAULT 1 COMMENT '状态：未启用0，已启用1',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_course_user` (`course_id`,`subject_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='课程题单表';

create table t_course_video (
    id bigint primary key comment '课程视频ID',
    title varchar(255) comment '标题',
    teacher varchar(255) comment '教师名',
    url bigint comment '链接',
    create_time datetime comment '创建时间',
    update_time datetime comment '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='课程视频表';
