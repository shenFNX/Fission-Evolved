# 更新日志 / Changelog

## 1.0.3

**支持 GTNH 2.9.X**，已在 2.9.2 和 2.9.3 正式版验证客户端进档与独立服务端运行。

- 修复普通堆在高并行下少给回收流体的问题。超过单份 2,147,483,647 L 时自动拆分。旧存档中仍在运行且可确认被截断的固定产物会自动修复。
- 普通堆面板的「销毁模式」按钮现在可以切换四档。默认销毁过量物品和流体，也可以全部保护，或只销毁其中一类的余量。设置按机器保存。
- 受保护的产物无处可放时，机器先等空位再扣燃料。本轮没送完的受保护产物会随存档保留并分批补送。升级时，上一版测试包已有积压的机器会自动开启双保护。
- 修复同款棒带有不同物品数据时可能扣棒却不开工的问题。批量进料不再逐叠重复扫描所有总线。
- 修复终极机正常向无线电网供电时误报缓存已满的问题。真正因缓存阻塞时显示 0 EU/t，恢复后显示实际功率。
- 减少重复的大整数计算、数值格式化和面板同步。精简中英文控制器提示与 NEI，README 加入燃料、线圈、冷却液的选型实例。
- 超新星余烬、炼狱钚芯、硅岩星髓、裂界奇点和泰伯利亚天灾可用于细菌培养缸的放射仓。每根持续 24～336 小时，覆盖湿件、生物和异氙线所需的辐射档位。
- 燃料棒提示和 NEI 放射仓材料列表显示实际强度与时长。支持正面自动输入、连续换棒和原有闸门调节。
- 仅为这五种燃料棒设置放射仓时长。GT 原有放射源、反应堆燃烧时间、发电量和回收配方保持不变。

**Supports GTNH 2.9.X.** Tested in client worlds and on dedicated servers with GTNH 2.9.2 and 2.9.3.

- Fixed fluid recovery above 2,147,483,647 L per stack. The reactor also restores identifiable clipped outputs from deterministic recipes still in progress in older saves.
- Enabled all four GT voiding modes on the Large Fission Reactor. Each controller defaults to voiding excess items and fluids and saves its own setting.
- The reactor waits before consuming fuel when a protected product has nowhere to go. Protected leftovers are saved and retried in batches. Controllers with pending products from the previous test build start with both protections enabled.
- Fixed fuel loss when stacks of the same rod had different item data. Starting a large batch no longer scans all preceding bus slots for each stack.
- Fixed a false buffer-full warning during normal wireless generation. The panel reports 0 EU/t when blocked and actual generation after resuming.
- Reduced repeated large-number calculations, formatting and panel synchronization. Shortened controller tooltips and NEI notes in both languages. Added practical fuel, coil and coolant examples to the README.
- Added Radio Hatch support for the first five Fission Evolved rods. Each supplies 24–336 hours of radiation for wetware, bio and Xenoxene recipes.
- Item tooltips and the NEI Radio Hatch material list show dose and duration. The hatch retains its front-side automation, automatic refueling and shutter controls.
- Existing GT radiation sources, reactor burn times, energy output and recovery recipes are unchanged.

## 1.0.2

**继续支持 GTNH 2.9.2 正式版**（Minecraft 1.7.10，GT5U 5.09.54.277）。

- 为九种自定义燃料棒加入循环动态贴图，重新绘制五种枯竭燃料棒贴图。
- README 首页新增燃料棒动画预览。
- 本次更新调整视觉资源，不改变配方、发电数值或服务器逻辑。

**GTNH 2.9.2 remains supported** with Minecraft 1.7.10 and GT5U 5.09.54.277.

- Added looping animated textures for all nine custom active fuel rods and redesigned textures for all five depleted rods.
- Added an animated fuel rod preview to the README.
- This release changes visual assets only. Recipes, power values, and server behavior are unchanged.

## 1.0.1

**支持 GTNH 2.9.2 正式版**（Minecraft 1.7.10，GT5U 5.09.54.277）。

- 修复独立服务端在启动时因过早读取 GregTech 燃料棒而崩溃的问题。燃料棒现在在初始化阶段、注册燃料配方之前加载。[#3](https://github.com/shenFNX/Fission-Evolved/issues/3)
- 两台控制器均已适配新版 GT5U 的结构提示 API。感谢 denman3121 提交 2.9.0 适配方案。[PR #5](https://github.com/shenFNX/Fission-Evolved/pull/5)
- 新增全局发电倍率。在 `config/fissionevolved.cfg` 的 `balance` 分类设置 `I:powerOutputMultiplier=1`，支持 1～10000 的整数，重启生效。两台机器的最终 EU/t 和控制器面板同步应用该倍率。联机以服务端配置为准。
- 在隔离的 2.9.2 客户端验证了进存档，并在独立服务端验证了两台机器的 1 倍和 10000 倍发电。测试环境包含 TST 0.8.5、GT Not Leisure 0.2.7、GTNLLib 1.1.6 和 NH Utilities 1.7.0。

**GTNH 2.9.2 is supported** with Minecraft 1.7.10 and GT5U 5.09.54.277.

- Fixed the dedicated-server startup crash caused by looking up GregTech fuel rods too early. Both controllers now use the updated GT5U tooltip API.
- Added a server-controlled final EU/t multiplier for both generators. Set `powerOutputMultiplier` under `balance` to an integer from 1 to 10000 (default 1) and restart. Fuel duration and recovery outputs stay the same.
- Verified client world entry and dedicated-server generation at both multiplier limits with the optional addon versions listed above.
