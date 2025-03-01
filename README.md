# Witdata

#### 介绍
智慧数据库教育平台，分为手机端、电脑端，拥有完善的后台管理系统。

#### 软件架构

后端采用Maven进行项目管理，pom作为父依赖文件，各个模块下有子pom，
使用SpringBoot作为快速开发框架。

前端采用Tauri2.0

中后台管理系统采用Vue3

### 目录结构

bin 打包后的文件和运行脚本

config 系统配置文件

proto Grpc服务定义文件

sql 系统初始化的SQL脚本（创建表时，务必更新）

witdata-admin 后台管理系统的前端页面

witdata-api 后端接口模块，包含接口定义，后端程序启动

witdata-common 后端公共模块，包含各种组件

witdata-docker Rust编写的Docker调用，使用Grpc与后端通信

witdata-framework 后端服务模块

witdata-grpc 后端Grpc Server模块

witdata-security 后端安全模块，负责用户的鉴权

#### 安装教程

1. 检查是否安装Rust

如未安装，则请到官网先安装Rustup，管理Rust

https://www.rust-lang.org/zh-CN/tools/install

2. 检查是否安装Java和Maven

3. 检查是否安装Nodejs

请先下载nodejs后，执行
```bash
npm -g install yarn
```

进入witdata-admin、witdata-ui，即可运行后台管理端和前端

4. 安装Docker探针服务

需要进入安装有Docker的服务器运行以下命令
```bash
docker pull web.yunnet.top:12500/docksense:latest

docker run \
  -v /proc:/proc \
  -v /var/run/docker.sock:/var/run/docker.sock \
  --restart always \
  --network host -d \
  web.yunnet.top:12500/docksense:latest
```

#### 开发说明

1. 前端开发
前端使用图标，默认使用SVG格式，存至components/icons里面

### 部署教程
1. 后端服务部署（Docker方式）
```bash
docker pull web.yunnet.top:12500/witdata:latest
docker run -d \
  -e TZ=Asia/Shanghai \
  --restart always \
  -p 12888:12888 \
  web.yunnet.top:12500/witdata:latest
```

#### 参与贡献

1.  Fork 本仓库
2.  新建 Feat_xxx 分支
3.  提交代码
4.  新建 Pull Request


#### 特技

1.  使用 Readme\_XXX.md 来支持不同的语言，例如 Readme\_en.md, Readme\_zh.md
2.  Gitee 官方博客 [blog.gitee.com](https://blog.gitee.com)
3.  你可以 [https://gitee.com/explore](https://gitee.com/explore) 这个地址来了解 Gitee 上的优秀开源项目
4.  [GVP](https://gitee.com/gvp) 全称是 Gitee 最有价值开源项目，是综合评定出的优秀开源项目
5.  Gitee 官方提供的使用手册 [https://gitee.com/help](https://gitee.com/help)
6.  Gitee 封面人物是一档用来展示 Gitee 会员风采的栏目 [https://gitee.com/gitee-stars/](https://gitee.com/gitee-stars/)
