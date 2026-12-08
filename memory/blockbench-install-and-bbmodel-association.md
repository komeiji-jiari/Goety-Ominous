---
name: blockbench-install-and-bbmodel-association
description: 本机 Blockbench 实际在 D:\Blockbench；.bbmodel 关联已修到该路径；Desktop/AppData 快捷方式受策略禁写，需用户手改
metadata: 
  node_type: memory
  type: project
  originSessionId: 12eb5f2c-d786-4d5b-8916-ff8382dcae11
  modified: 2026-11-28T14:02:12.721Z
---

- Blockbench 实际安装：`D:\Blockbench\Blockbench.exe`（不是旧路径 `D:\ark\Blockbench`，该目录已不存在）
- `.bbmodel` 是用户级关联：`HKCU\Software\Classes\Blockbench Project\shell\open\command`，2026-11-28 已改为 `"D:\Blockbench\Blockbench.exe" "%1"`，`DefaultIcon` 同步改为 `D:\Blockbench\resources\bbmodel.ico`
- 桌面 `C:\Users\TangJinbo\Desktop\Blockbench.lnk` 和开始菜单同名 .lnk 仍指向旧路径；本环境策略禁止写 Desktop/AppData 敏感路径（`dangerouslyDisableSandbox` 也不放行），只能让用户右键改目标或重建
- `cmd` 的 `assoc`/`ftype` 只读机器级关联，看不到 HKCU 用户级关联属正常，不能拿它判断双击是否可用
- Blockbench bundle（`.scratch/_bbcheck/bundle.js`）支持的最高 `meta.format_version` 是 `"5.0"`（常量 A6），更高会弹 "Outdated client" 拒绝打开

**Why:** 双击 .bbmodel 失败曾被误判成模型文件问题，实际是关联程序路径失效；模型 JSON、uuid、outliner 引用本身已验证无误。

**How to apply:** 以后打不开 .bbmodel 先查 `HKCU\Software\Classes\Blockbench Project\shell\open\command` 指向的 exe 是否存在，再怀疑文件本身。相关：[[java-model-to-bbmodel-pipeline]]
