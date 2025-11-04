# Trae AI IDE 代码管理操作指南

## 1. 初始化Git仓库

在Trae IDE中初始化一个新的Git仓库：

```bash
# 进入项目目录
cd 项目路径

# 初始化Git仓库
git init

# 设置用户信息（全局或项目级别）
git config --global user.name "Your Name"
git config --global user.email "your.email@example.com"

# 项目级别设置
git config user.name "Your Name"
git config user.email "your.email@example.com"
```

## 2. 添加和提交文件

```bash
# 查看当前状态
git status

# 添加特定文件到暂存区
git add 文件名1 文件名2

# 添加所有文件到暂存区
git add .

# 提交更改
git commit -m "提交信息"

# 查看提交历史
git log
```

## 3. 远程仓库操作

```bash
# 添加远程仓库
git remote add origin 仓库URL

# 查看远程仓库配置
git remote -v

# 推送到远程仓库
git push -u origin master

# 拉取远程更新
git pull origin master

# 克隆远程仓库
git clone 仓库URL 目标目录
```

## 4. 分支管理

```bash
# 查看本地分支
git branch

# 查看所有分支（包括远程）
git branch -a

# 创建新分支
git branch 分支名

# 切换分支
git checkout 分支名

# 创建并切换到新分支
git checkout -b 分支名

# 合并分支
git merge 分支名

# 删除本地分支
git branch -d 分支名
```

## 5. Trae IDE中的代码管理功能

Trae AI IDE集成了完整的Git版本控制功能，您可以通过以下方式进行代码管理：

1. **直接在IDE界面中操作**：
   - 初始化仓库
   - 克隆远程仓库
   - 提交代码
   - 推送和拉取代码
   - 创建和切换分支
   - 合并分支

2. **命令行操作**：
   - 使用Trae内置的终端执行Git命令
   - 支持SSH协议进行安全连接

## 6. SSH密钥配置（安全访问）

```bash
# 生成SSH密钥
ssh-keygen -t rsa -b 4096 -C "your.email@example.com"

# 查看公钥内容
cat ~/.ssh/id_rsa.pub
```

将公钥添加到GitHub/GitLab等平台的SSH密钥设置中，实现无密码访问。

## 7. 常见问题解决

- **推送失败**：检查远程仓库URL是否正确，以及是否有访问权限
- **合并冲突**：使用`git status`查看冲突文件，手动解决冲突后提交
- **忘记提交信息**：使用`git commit --amend`修改最近的提交信息

---

本指南演示了在Trae AI IDE中进行代码管理的基本操作，包括仓库初始化、添加提交、远程操作和分支管理等核心功能。