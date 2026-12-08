---
name: goety-tag-library-addon-conventions
description: Goety 标签库对附加模组的四条硬规则:路径在 data/goety/tags/entity_types/ 下、角色标签(focuses/staffs)必须自补、联动条目一律 required:false、tesseract 尺寸靠运行时注入
metadata: 
  node_type: memory
  type: reference
  originSessionId: 0ec0e026-2f02-4920-8426-00e404bdbacf
  modified: 2026-11-09T16:57:15.333Z
---

2026-11-09 对 Goety 2.5.59 标签库(`ModTags.java` + 解包 jar 的 `data/goety/tags`)做了全量审计,附加模组(goetyominous)必须遵守:

1. **路径**:实体标签在 `data/goety/tags/entity_types/`,物品在 `data/goety/tags/items/`。嵌套的特殊标签也要带 `entity_types`,例如死灵法师的是 `entity_types/necromancer/hostile.json`,**不是** `tags/necromancer/hostile.json`。本项目曾把两个文件放在错误路径,整包静默不加载(不报错),导致 `forge:spirit`、Alex's Mobs 的 `ignores_kimono`/`sunbird_scorch_targets` 都认不到风暴死灵法师。
2. **角色标签必须自补**:Goety 的 `ModItemTagsProvider` 数据生成只会给自家 `ModItems` 里 `item instanceof MagicFocus` / `DarkStaff` 的物品打 `goety:focuses` `goety:staffs` `goety:robes` `goety:crowns` `goety:capes`,**附加模组的物品永远不会被自动加入**。凡是聚晶/法杖都要自己写 `data/goety/tags/items/focuses.json`(replace:false 追加)。
3. **联动条目一律 `{"id": "...", "required": false}`**:AC/AM/LM/MM/OF/SAR/UA 的实体与物品是门控注册,模组缺席时 id 不存在,写死会让整条 tag 加载失败并沿引用链级联(见 [[goety-powerful-servants-tag]])。
4. **tesseract 尺寸不进 json**:`goety:tesseract_small/medium/large` 由 `TesseractTagHandler.onTagsUpdated` 在运行时用 `Holder.Reference.bindTags` 注入(本包自建实体都走这条路,不要另建 json)。

**Why:** Goety 把"仆从家族/免疫/治疗/驯服/道具角色"全部做成数据标签,附加模组漏一条不会崩,但对应机制静默失效(长袍治疗、圣骑士复活、宝库收纳、聚晶被法杖识别等)。

**How to apply:** 新增任何 Goety 阵营实体/物品后,对照 Goety 解包数据的家族标签补一条:实体至少看 `zombie/skeleton/spider/slime/raider/golem_servants`、`powerful_servants`、`void_touched_immune`、`necromancer/*`;物品看 `focuses`/`staffs`。核对脚本:解析标签里每个 `goetyominous:` id 回 Java 源码找注册名,并反向比对聚晶注册数(2026-11-09 已核对 68/68)。

相关:[[goety-powerful-servants-tag]] [[compat-pack-recipes-in-own-datapack]] [[goety-tesseract-capacity-tags]] [[api-must-be-empirically-verified]]
