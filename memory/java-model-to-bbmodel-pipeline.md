---
name: java-model-to-bbmodel-pipeline
description: 把仓库里的 Java 实体模型转成 Blockbench .bbmodel 的现成脚本、坐标公式与三个必踩的坑
metadata: 
  node_type: memory
  type: project
  originSessionId: e1cb9e35-861a-4235-ac76-275575d983d1
  modified: 2026-11-28T13:41:34.719Z
---

把 `ConquillagerServantModel` 这类 Java 实体模型转 `.bbmodel` 的流程（2026-11-22 跑通，骷髅征服者）：

**脚本**（都在 `D:\ark\java\.scratch\_texref\`，未入库）
- `gen_bbmodel.mjs` — `PARTS` 手写表 + 生成器，产出 `C:\Users\TangJinbo\Downloads\<name>.bbmodel` 和 `_texref` 副本
- `check_bbmodel.mjs` — 按 Java PartPose 重算 cube 世界角点，与 bbmodel 比对（应 0 误差）
- `render_bbmodel.mjs` — 自己渲染 bbmodel 成 PNG，与参考图逐像素比
- 换模型只需改 `PARTS` 表（pivot/rot/cube 的 texOffs+box 从 Java `addBox` 逐个抄）

**坐标换算**（`modded_entity_flip_y:true`，与 Blockbench 导出器 bundle.js 逐行对应）
- 骨骼 origin（BB 绝对坐标）= `[-absX, 24-absY, absZ]`，abs 为父系 pivot 累加
- 骨骼 rotation = `[-rx, -ry, +rz]` 度
- cube from = `[-(absX+bx+w), 24-(absY+by+h), absZ+bz]`，to = `[-(absX+bx), 24-(absY+by), absZ+bz+d]`

**必踩的坑**
1. 每个 cube 必须写 `uv_offset:[u,v]`。Blockbench 对 box_uv cube 的六面 UV 是从 uv_offset+尺寸重算的（`Canvas` 的 `updateUV`），缺省 [0,0] 会让所有面挤到贴图左上角。
2. mirror UV 语义是：逐面 `from[0]+=size[0]; size[0]*=-1`，然后**只交换 east/west 的 from/size 值**（面标签留在原位）。照别的顺序算会和 Blockbench 重算结果对不上。
3. 根结构要同时有 `groups` 数组和 `outliner`（`{uuid,isOpen,children}` 嵌套），Blockbench 自己 save 也是两份都写。
4. `meta.format_version:"5.0"`、`model_format:"modded_entity"`、根级 `modded_entity_flip_y:true`、纹理用 `source:"data:image/png;base64,..."` 内嵌。
5. `.mirror()` 在 `CubeListBuilder` 里是 addBox 时快照的，末尾的 `.mirror(false)` 无效 → 左侧 arm/leg/beard 全部 mirror=true。

**方块实体模型**（如 Goety `PlushieModel`，BE 渲染器 `translate(0.5,0,0.5)`+`scale(-1,-1,1)`）：同一公式转换后整体比 BB 地面高 24px——BE 的 MC y=0 是地面，而插件公式假设实体式 y=24 是地面（2026-11-28 按 `PlushieBlockEntityRenderer` 代码推导，未在 BB 里目视确认）。

**Why:** 这些格式细节全在 minify 过的 Blockbench bundle 里，不看源码靠猜会生成"能打开但 UV 全错"的文件。

**How to apply:** 新模型转换照上面流程跑三个脚本，三关（几何 0 误差 / UV 公式一致 / 渲染 0 diff）都过再交付。相关：[[goety-model-reuse-private-fields]]
