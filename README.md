# 裂变进化 / Fission Evolved

[![Build](https://github.com/shenFNX/Fission-Evolved/actions/workflows/build-and-test.yml/badge.svg)](https://github.com/shenFNX/Fission-Evolved/actions/workflows/build-and-test.yml)
[![GTNH 2.9.X](https://img.shields.io/badge/GTNH-2.9.X-2364AA)](https://github.com/shenFNX/Fission-Evolved/releases/latest)
[![Minecraft](https://img.shields.io/badge/Minecraft-1.7.10-62B47A)](https://github.com/GTNewHorizons/GT-New-Horizons-Modpack)
[![License](https://img.shields.io/badge/License-MIT-6C63FF)](LICENSE)

**把核燃料一路烧到宇宙尽头。**

**支持 GTNH 2.9.X** · [下载最新版](https://github.com/shenFNX/Fission-Evolved/releases/latest) · [更新日志](CHANGELOG.md) · [English](#english)

<p align="center">
  <img src="docs/images/fuel-rod-animations.gif" alt="燃料棒动态贴图预览 / Animated fuel rod texture preview" width="720">
</p>

裂变进化是面向 **GregTech: New Horizons** 的高功率核能附属。它从九种可实际使用的 GT 核燃料棒起步，提供一座简单直接的 7×7×7 大型发电设备，并在 UMV 阶段解锁真正以区块计量的 48×48×32 终局发电结构。

用多方块投影仪搭好机器，选一根能持续生产的燃料棒，在 NEI 查单根功率、时长和回收物。第一次开机可以直接照着下面的例子试。

## 主要内容

### 大型裂变反应堆

- 7×7×7 结构，控制器从 IV 阶段开始制作。
- 接受 GTNH 原生 GT 核燃料棒、本模组九种燃料，以及已适配的附属燃料。
- 外壳提供 64～8192 并行。线圈每升一级，整机功率翻倍。
- 六档可选冷却液提供 ×1.25～×16 发电增幅。
- 本轮燃料在启动时一次性消耗，结束后直接输出枯竭燃料的后处理产物。
- 动力仓送不走的电会暂存在控制器里。缓存放不下下一刻的电量时暂停发电，腾出空间后自动继续。
- 支持普通、多安、无线与激光动力仓。默认有线，也可以用面板或螺丝刀切换无线输出。

#### 第一次开机

先接好物品输入总线、物品输出总线和流体输出仓。用动力仓送电，或者用螺丝刀开启无线输出，直接把电送进队伍电网。用白铜线圈，不加冷却液，往输入总线只放 **1 根超新星余烬**。

在默认整包、20 TPS 下，面板应显示 **21,600,000,000 EU/t**。20 秒后产出 **32 个钨钢粉和 32,000 L 氦**。想把氦收齐，准备至少 32,000 L 空间，或者在投棒前开启流体保护。

#### 输出满了还想继续发电，怎么设

普通堆默认**销毁过量物品与流体**。能装下的照常入仓，只销毁装不下的部分。想保住全部产物，从默认档左键点一次面板的「销毁模式」按钮。左键按下表顺序循环，右键反向切换，每台堆单独保存。

| 档位 | 物品装不下时 | 流体装不下时 |
| --- | --- | --- |
| 销毁过量物品与流体（默认） | 销毁余量 | 销毁余量 |
| 不销毁任何物品或流体 | 保留，等空位 | 保留，等空位 |
| 销毁过量物品 | 销毁余量 | 保留，等空位 |
| 销毁过量流体 | 保留，等空位 | 销毁余量 |

例如用一个空的 **16,000 L** 输出仓收上面那轮氦。默认档会装入 16,000 L，另外 16,000 L 会被销毁。开启流体保护后，抽走第一批，机器会补送剩下的 16,000 L。

受保护的产物完全无处可放时，机器等空位，不扣下一轮燃料。没装流体输出仓时，保护流体会阻止有流体产物的配方启动。已经留下的余量会随存档保存。等待时改成允许销毁，机器会先尝试送出，再销毁该类产物中仍装不下的部分。

#### 想把功率翻倍，先看手头缺什么

下面三种搭配都能达到 **43,200,000,000 EU/t**，每轮都是 20 秒。

| 现有条件 | 每轮投入 | 需要准备 | 一轮回收的氦 |
| --- | --- | --- | ---: |
| 棒产得慢，打算长期运行 | 超新星余烬 ×1 | 把 27 个白铜线圈换成坎塔尔合金线圈，无需冷却液 | 32,000 L |
| 暂时做不起线圈，已有冷却液产线 | 超新星余烬 ×1 | 保留白铜线圈，持续供应 IC2 冷却液 1,000 L/s | 32,000 L |
| 棒有富余，也需要更多氦 | 超新星余烬 ×2 | 保留白铜线圈，开 2 并行，无需冷却液 | 64,000 L |

#### 需要持续供应 1,000 亿 EU/t，怎么选

先在 NEI 看燃烧时间，把一轮投入换算成每分钟需要的棒数，再看自己想收哪种产物。下表按 20 TPS 连续运行、供料和输出都跟得上计算。

| 我想要 | 每轮燃料 | 每分钟供棒 | 线圈与冷却液 | 实际功率 | 每轮流体回收 |
| --- | --- | ---: | --- | ---: | ---: |
| 顺便产氡 | 1 根炼狱钚芯，10 秒 | 6 根 | 白铜，不加液 | 1,073.52 亿 EU/t | 64,000 L 氡 |
| 尽量多产氦 | 5 根超新星余烬，20 秒 | 15 根 | 白铜，不加液 | 1,080 亿 EU/t | 160,000 L 氦 |
| 余烬只够每 20 秒做一根 | 1 根超新星余烬，20 秒 | 3 根 | 镍铬合金，水 1,000 L/s | 1,080 亿 EU/t | 32,000 L 氦 |

**线圈决定每根棒能发多少电。** 白铜、坎塔尔合金、镍铬合金分别为 ×1、×2、×4。棒供应紧张时，先升线圈。外壳提高并行上限，投入的棒数不变时功率不变。接入大库存前，先在功率面板关闭自动最大并行，设好每轮最多愿意消耗的根数。

#### 冷却液该用哪一档

刚开机想多发一点就用水。已有稳定的 IC2 冷却液产线，可以直接把功率翻倍。高档冷却液有限时，优先供给并行多、基础功率高的堆。**整机按秒消耗，和棒数无关。** 超新星余烬跑满 20 秒，1 并行和 64 并行都只用 20,000 L IC2 冷却液。

每运行一秒，机器优先选能供足一整秒的最高档冷却液。供不上时自动降档，全部断供时按无冷却液运行。只想用水时，就只给这台堆供水。

| 冷却液 | 消耗 | 发电倍率 |
| --- | ---: | ---: |
| 水 | 1000 L/s | ×1.25 |
| 蒸馏水 | 1000 L/s | ×1.50 |
| IC2 冷却液 | 1000 L/s | ×2 |
| 超级冷却液 | 1000 L/s | ×4 |
| 极寒之凛冰 | 1000 L/s | ×8 |
| 富快子时间流体 | 20 L/s | ×16 |

**功率够却供不上电时**，先看面板。显示「物品输出空间不足」或「流体输出空间不足」，检查对应的保护档位和下游管线。电力缓存一直上涨，先提高送电能力或切换无线。销毁过量只影响物品和流体，电力缓存满了仍会暂停发电。

### 终极宇宙毁灭发电机

- 48×48×32 的独立终局结构，控制器通过 UMV 装配线制作。
- 只使用永恒熵烬、万宇星核、时空吞噬者与原初神灾四种终极燃料。
- 四种燃料的单根基础功率依次为 `10^30`、`10^40`、`10^50`、`10^60 EU/t`。
- 三套场发生结构统一使用 3、6 或 9 级，对最终功率分别提供 ×1、×5、×10。
- 最大并行固定为 1,048,576，不受结构等级限制。
- 每轮默认持续 1 小时；安装 TST 后，可在控制器槽放置不消耗的“英雄の証”，把本轮延长至 24 小时。
- 不需要动力仓，电力直接进入所有者队伍的无线电网；不产生任何物品或流体输出。
- 未标记的内部空间不参与结构检查，可自由布置自动化。

## 九种燃料

前五种燃料负责从中后期一路推到终局门口，后四种进入装配线、精密组装机、太空组装机和等离子锻炉的终极路线。安装 TST 或 GTNL 时，部分终极配方会自动采用对应附属的真实物品；没有这些附属时始终保留纯 GTNH 材料路线。

普通堆每烧完一根自定义燃料棒，会直接给出对应枯竭棒的离心产物。下表为单根的固定产量。终极发电机不回收产物。

| 燃料棒 | 固定物品回收 | 固定流体回收 |
| --- | ---: | ---: |
| 超新星余烬 | 32× 钨钢粉 | 32,000 L 氦 |
| 炼狱钚芯 | 32× 铱锇合金粉 | 64,000 L 氡 |
| 硅岩星髓 | 32× 三元金属粉 | 128,000 L 氦-3 |
| 裂界奇点 | 32× 中子粉 | 256,000 L 氚 |
| 泰伯利亚天灾 | 32× 宇宙中子态素粉 | 512,000 L 激发的光辉超维度催化剂 |
| 永恒熵烬 | 32× 无尽粉 | 1,024,000 L 激发的异星超维度催化剂 |
| 万宇星核 | 32× 宇宙素粉 | 2,048,000 L 浓缩原始恒星等离子体混合物 |
| 时空吞噬者 | 32× 时空粉 | 4,096,000 L 熔融时空 |
| 原初神灾 | 32× 永恒粉 | 8,192,000 L 流体本源物质 |

## 细菌培养缸的放射仓

前五种燃料棒可以直接放入 GTNH 的放射仓。下表按辐射闸门抑制率为 0% 计算，单根时长按 20 TPS 折算。

| 燃料棒 | 辐射强度 | 单根时长 | 适用配方举例 |
| --- | ---: | ---: | --- |
| 超新星余烬 | 92 Sv | 24 小时 | 湿件线的基础培养基原液 |
| 炼狱钚芯 | 94 Sv | 48 小时 | 生物培养基原液、诱变剂的精确 94 Sv 配方 |
| 硅岩星髓 | 140 Sv | 72 小时 | 培养基原液、生物培养基原液的精确 140 Sv 配方 |
| 裂界奇点 | 150 Sv | 168 小时（7 天） | 生物培养基原液的精确 150 Sv 配方 |
| 泰伯利亚天灾 | 140 Sv | 336 小时（14 天） | 异氙、精确 140 Sv 的培养基配方 |

**选棒时先看 NEI 写的是最低剂量还是精确剂量。** 湿件线的三档培养基原液需要 ≥92、≥94、精确 140 Sv。生物线的三档生物培养基原液分别需要精确 94、140、150 Sv，海藻基质需要 ≥100 Sv。异氙需要 ≥140 Sv。裂界奇点可直接用于异氙，精确 140 Sv 的配方建议用硅岩星髓或泰伯利亚天灾。

放射仓装填时消耗一根，后续燃料排队等候，强度不叠加。区块正常加载时，培养缸停机也会消耗放射时间。放射仓不返还枯竭棒。燃料棒提示显示小时数，NEI 放射仓材料列表显示秒数。此计时独立于发电倍率和反应堆燃烧时间。

## NEI 与操作

- 在 NEI 搜索“裂变进化”或 `Fission Evolved` 可找到全部物品和控制器。
- 右击燃料棒可查看反应堆配方、基础功率、工作时间与直接回收结果。
- 九种自定义燃料棒及其枯竭版本均带有独立的彩色风味文本。
- 使用多方块全息投影仪搭建，悬停控制器并按住 `LSHIFT` 可查舱室要求和投影子信道。
- 面板优先显示实际功率、剩余时间和当前并行。全程发电预估按当前工况计算，冷却液变化会影响预估值。
- 强制中断或拆除结构会损失正在燃烧的燃料和本轮产物。换线圈前先停供，等这一轮完成并收齐产物。

## 安装与兼容

| 项目 | 支持情况 |
| --- | --- |
| Minecraft | 1.7.10 |
| GTNH | **2.9.X** |
| 1.0.3 实测版本 | GTNH 2.9.2 和 2.9.3 正式版，均验证了客户端进档和独立服务端运行 |
| Java | 客户端实测 Java 25，服务端实测 Java 17、21、25 |
| 必需模组 | GregTech 5 Unofficial / GTNH 运行环境 |
| 可选联动 | NH Utilities、Twist Space Technology、GT Not Leisure |

1. 从 [Releases](https://github.com/shenFNX/Fission-Evolved/releases/latest) 下载游戏用 JAR。1.0.3 的文件名为 `fissionevolved-1.0.3.jar`。
2. 将 JAR 放进 GTNH 实例的 `mods` 文件夹，并删除旧版本。联机时客户端和服务端使用同一份 JAR。
3. 不要安装名称带 `-dev`、`-sources`、`-predowngrade` 或 `-api` 的开发产物。
4. 首次进入世界后在 NEI 中确认结构与配方。

附属兼容说明：

- **NH Utilities**：大型裂变反应堆额外识别“燃料棒(激发态铀基闪耀之辉燃料棒)”与“燃料棒(超激发态钚基元始珍珠燃料棒)”两个系列的单联、二联和四联版本，并读取对应回收路线。
- **TST**：终极燃料配方可采用“反物质燃料棒”“恒星结构框架材料”“空间翘曲器”和“奇异湮灭燃料棒”；“英雄の証”可作为终极发电机的不消耗催化剂。
- **GTNL**：终极燃料配方可采用“激发的混合硅岩燃料棒”。
- **无附属环境**：所有本模组内容仍可使用 GTNH 自带材料制作，不会因为缺少 TST、GTNL 或 NHU 而失去主线配方。

两台机器共用一个最终发电倍率。在 `config/fissionevolved.cfg` 的 `balance` 分类设置 `I:powerOutputMultiplier=1`，可填 1～10000 的整数。修改后重启游戏或服务端。联机使用服务端的倍率。此设置只调整本模组的最终 EU/t，燃烧时间和回收产物保持原值。

## 客户端效果

工作中的控制器带有动态核心贴图、电弧粒子与循环声效。九种自定义燃料棒也有循环动画，五种枯竭燃料棒使用与材质相配的静态贴图。可在 `config/fissionevolved.cfg` 的 `client` 分类关闭控制器特效，不影响服务器逻辑和发电数据。

## 社区项目说明

裂变进化是玩家制作的非官方 GTNH 附属，不代表 GTNH、GT5U、TST、GTNL 或 NH Utilities 官方。请把本模组自身的问题提交到本仓库，而不是 GTNH 官方问题区。

源码采用 [MIT License](LICENSE)。上游项目、API 与衍生视觉素材的署名见 [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md)。

---

## English

**Fission Evolved** is a high-output nuclear power addon for GregTech: New Horizons. It adds nine usable GT fuel rods, a straightforward 7×7×7 Large Fission Reactor, and a separate 48×48×32 Ultimate Universe-Destroying Generator for UMV-and-beyond power networks.

### Highlights

- The Large Fission Reactor accepts native GTNH rods, all nine Fission Evolved rods, and supported addon rods. Casing tiers provide 64–8192 parallel, coils double output per tier, and six coolants scale generation from ×1.25 to ×16.
- Controller-side arbitrary-precision storage prevents insufficient dynamo throughput from causing explosions. A full buffer safely pauses the machine.
- The Ultimate Universe-Destroying Generator accepts only the final four custom fuels, produces `10^30` to `10^60 EU/t` per rod before structure and parallel multipliers, and sends power directly to the wireless grid.
- Tier 3/6/9 field structures give ×1/×5/×10 final output. Maximum parallel is fixed at 1,048,576.
- Ultimate cycles last one hour. With TST installed, a non-consumed Proof of Heroes in the controller extends a cycle to 24 hours.
- Every custom depleted-rod centrifuge recipe has deterministic item and fluid outputs. There are no recovery chances.
- Every custom fuel rod and depleted counterpart has unique colored flavor text.
- All nine active custom fuel rods have animated textures, and five depleted rods have matching redesigned textures.
- NEI shows fuel, base generation, duration and recovery. Hold Left Shift on a controller for hatch requirements and projector channels.

### Choosing fuel, coils and coolant

Try one Supernova Ember with Cupronickel coils and no coolant. With the default pack at 20 TPS, expect 21,600,000,000 EU/t for 20 seconds, 32 Tungstensteel Dust and 32,000 L of helium. Connect an output bus and a fluid output hatch. Use dynamos with enough throughput or enable wireless output.

Three setups give **43,200,000,000 EU/t** for the same 20 seconds. Upgrade to Kanthal to save fuel on a long-running line, keep Cupronickel and supply 20,000 L of IC2 Coolant if you already make it, or run two Embers in parallel for twice the dust and helium.

For a continuous 100 billion EU/t load, one Infernal Plutonium Core every 10 seconds provides 107.352 billion EU/t and radon. For helium, run five Embers every 20 seconds at 108 billion EU/t. One Ember with Nichrome and water also reaches 108 billion EU/t.

Casings raise the parallel limit. Set a cap in the power panel before connecting bulk storage. Each coil tier doubles power. Coolant use is fixed per machine, so a 20-second cycle uses the same 20,000 L of IC2 Coolant at 1 or 64 parallel. The reactor picks the strongest available coolant each second and runs unboosted if none is available.

The Large Fission Reactor fills available space first and **voids excess items and fluids by default**. Left-click the GT voiding button once to protect both. Further clicks cycle through voiding only items, only fluids, then both. Right-click cycles backwards. Each controller saves its setting.

With one empty 16,000 L hatch, the example above recovers 16,000 L of helium by default. Enable fluid protection before loading the rod to collect the other 16,000 L after draining the hatch. Protected leftovers survive a normal restart and block the next batch. If a protected product has nowhere to go, including a missing fluid hatch, the reactor waits before consuming fuel. Enabling voiding while it waits delivers what fits and discards the remaining excess of that type. A full energy buffer still pauses generation in every mode.

### Radio Hatch support

The first five rods work in the Bacterial Vat's Radio Hatch. With the shutter at 0%, Supernova Ember supplies 92 Sv for 24 hours, Infernal Plutonium Core 94 Sv for 48 hours, Naquadah Starheart 140 Sv for 72 hours, Rift Singularity 150 Sv for 7 days and Tiberium Cataclysm 140 Sv for 14 days.

Check the exact or minimum dose in NEI. The three growth medium routes require ≥92, ≥94 and exactly 140 Sv. The three bio medium routes require exactly 94, 140 and 150 Sv. Xenoxene requires ≥140 Sv. The hatch consumes one rod at a time and returns no depleted rod. Its timer advances while the hatch is ticking, even when the vat is idle. Durations assume 20 TPS.

### Requirements

- Minecraft 1.7.10 and a GTNH / GT5U runtime.
- Fission Evolved supports **GTNH 2.9.X**. Version 1.0.3 was tested in client worlds and on dedicated servers with GTNH 2.9.2 and 2.9.3.
- Client tests used Java 25. Dedicated server tests covered Java 17, 21 and 25.
- NH Utilities, TST, and GTNL are optional. GTNH-only fallback recipes keep the full progression usable without them.

Both generators use `balance.powerOutputMultiplier` in `config/fissionevolved.cfg`. Set it to an integer from 1 to 10000 (default 1) and restart. In multiplayer, the server controls the multiplier. It scales final EU/t while preserving burn time and recovery outputs.

Download the game JAR from [Releases](https://github.com/shenFNX/Fission-Evolved/releases/latest) and replace older copies in the `mods` folder on both client and server. For 1.0.3, choose `fissionevolved-1.0.3.jar`. Skip the `-dev`, `-sources`, `-predowngrade` and `-api` artifacts.

This is an unofficial community addon. Please report Fission Evolved issues here rather than to the GTNH project.
