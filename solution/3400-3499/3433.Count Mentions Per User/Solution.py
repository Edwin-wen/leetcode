# ============================================================================
# 3433. 统计用户被提及情况 - 方法一：排序 + 模拟
#
# 【算法思路】
# 先将所有事件按时间戳升序排序；时间戳相同时，因为状态变更需先于消息生效，利用 「OFFLINE」 与 「MESSAGE」 第 3 个字符 ('F' < 'S') 使 OFFLINE 排在 MESSAGE 之前。
# 维护数组 online_t[i] 记录用户 i 下一次在线的时刻（初始为 0），并用懒标记 lazy 统一累计 ALL 事件次数，避免每次 ALL 都遍历全部用户。
# 顺序模拟：OFFLINE 更新 online_t[uid] = cur + 60；ALL 令 lazy++；HERE 遍历所有满足 online_t[i] <= cur 的在线用户加一；具名提及解析 id 后逐个加一；最后将 lazy 统一加到每个用户。
#
# 【图示推演】
# 排序与模拟流程:
#   events 按 (int(timestamp), etype[2]) 排序 -> 同刻 OFFLINE 先于 MESSAGE
#   OFFLINE(t, u) -> online_t[u] = t + 60
#   MESSAGE(t, ALL) -> lazy += 1（末尾统一叠加）
#   MESSAGE(t, HERE) -> 对所有 online_t[i] <= t 的用户 ans[i] += 1
#   MESSAGE(t, id...) -> 解析每个 id 累加 ans[uid] += 1
#
# 【复杂度分析】
# 时间复杂度：O(m log m + m * n + L)，其中 m 为事件数，n 为用户数，L 为提及字符串总长度。
# 空间复杂度：O(n)，用于存储结果数组与在线时间数组。
# ============================================================================

class Solution:
    def countMentions(self, numberOfUsers: int, events: list[list[str]]) -> list[int]:
        # 按时间戳升序排序，同刻利用 e[0][2] ('F'<'S') 使 OFFLINE 先于 MESSAGE
        events.sort(key=lambda e: (int(e[1]), e[0][2]))
        ans = [0] * numberOfUsers
        online_t = [0] * numberOfUsers
        lazy = 0
        for etype, ts, s in events:
            cur = int(ts)
            if etype[0] == "O":
                # 离线事件：记录该用户重新上线时刻为 cur + 60
                online_t[int(s)] = cur + 60
            elif s[0] == "A":
                # ALL 提及使用懒标记累加，末尾统一加到所有用户
                lazy += 1
            elif s[0] == "H":
                for i, t in enumerate(online_t):
                    # HERE 提及：遍历并累加当前已上线用户的提及次数
                    if t <= cur:
                        ans[i] += 1
            else:
                for a in s.split():
                    ans[int(a[2:])] += 1
        if lazy:
            for i in range(numberOfUsers):
                ans[i] += lazy
        return ans
