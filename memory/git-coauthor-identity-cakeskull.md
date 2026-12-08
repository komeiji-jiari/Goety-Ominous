---
name: git-coauthor-identity-cakeskull
description: "本仓库提交/推送一律用 cakeskull <tv26p4vkj8@privaterelay.appleid.com>，不许出现 Claude/noreply@anthropic.com"
metadata: 
  node_type: memory
  type: feedback
  originSessionId: 0b49fc75-b261-4ac9-93aa-05684d81fc3a
  modified: 2026-11-12T13:01:02.325Z
---

2026-11-12 用户要求：以后在本仓库提交/推送都用账号 `cakeskull`（邮箱 `tv26p4vkj8@privaterelay.appleid.com`，GitHub 已能正确归属）。已把仓库本地 `git config` 的 `user.name`/`user.email` 从 `komeiji-jiari <shuijingkulou@gmail.com>` 改成 cakeskull。手工写 co-author trailer 时也统一写成：

```
Co-Authored-By: cakeskull <tv26p4vkj8@privaterelay.appleid.com>
```

**Why:** Claude Code 默认会追加 `Co-Authored-By: Claude ... <noreply@anthropic.com>`，GitHub 的 Insights → Contributors 图谱会把 co-author 算进去，导致图谱出现 claude（曾 77 commits）。

**How to apply:** 提交信息、author、committer、co-author trailer 任何位置都不许出现 claude（2026-11-12 用户明确强调）。每次 commit 检查 author/committer 是 cakeskull。本机 `~/.claude/settings.json` 已设 `"includeCoAuthoredBy": false`，不会自动加。2026-11-12 已把 master 上 77 条旧 trailer 全量改写成 cakeskull 并 force-push（旧 tip 94321fa9 → 新 tip 40ff5b68，树内容不变）。注意 `origin/lunarings-room` 和本地 `backup-before-pull-20261108` / `backup-pre-goetyominous-rename` 仍指向旧历史，别把它们推/合回去，否则 claude 会重新出现在图谱。SSH 推送配置见 [[github-ssh-setup]]。
