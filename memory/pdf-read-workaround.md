---
name: pdf-read-workaround
description: 本机 Read 工具读 PDF 会 400，改用 poppler pdftotext + node pdf-to-img 提取
metadata: 
  node_type: memory
  type: reference
  originSessionId: a1aca88d-4262-40df-9e0c-0e8aa74c1736
  modified: 2026-12-01T23:16:43.333Z
---

Read 工具直接读 PDF 会报 API 400（"only file and text document sources are supported"）——当前模型不接受 PDF 附件，多页分批读也一样。

可用替代：
- 文字：`/mingw64/bin/pdftotext -layout in.pdf out.txt`（本机 pdftotext/pdftoppm 在 mingw64/bin，pdftoppm 实际不存在，只有 pdftotext）
- 版式/数学符号：pdftotext 会丢 LaTeX 数学字体的字形（∧∨→¬ 变空或 U+FFFD）。用 `npm i pdf-to-img`（纯预编译依赖，几秒装完）+ ESM 脚本逐页转 PNG，再用 Read 看图片；高倍渲染后用 `@napi-rs/canvas` 裁剪局部放大。

**How to apply:** 遇到用户给 PDF 时直接用管道替代，不要先用 Read 试。

相关：[[java-toolchain-location]]、[[gitbash-grep-crash-false-negative]]
