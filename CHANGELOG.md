# 更新日志 / Changelog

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
