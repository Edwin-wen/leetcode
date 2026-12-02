# ============================================================================
# 636. 函数的独占时间 - 方法一：栈 + 模拟
#
# 【算法思路】
# 函数调用具有后进先出的嵌套特性，用栈 stk 维护当前正在执行的函数调用链（栈顶为当前活跃函数），用 pre 记录上一次时间戳结算点（左闭边界）。
# 遇到 start（在 cur 时刻起始执行）：若栈非空，先将 [pre, cur) 这段 cur - pre 时长记入原栈顶函数，再压入新函数并将 pre 置为 cur；遇到 end（在 cur 时刻末尾结束）：将闭区间 [pre, cur] 即 cur - pre + 1 记入栈顶函数并弹栈，同时将下一段起点 pre 更新为 cur + 1。
#
# 【图示推演】
# n = 2, logs = [「0:start:0」, 「1:start:2」, 「1:end:5」, 「0:end:6」]
#   0:start:0 -> 栈空, 压入 0, pre=0,           stk=[0],   ans=[0, 0]
#   1:start:2 -> ans[0] += 2-0=2, 压 1, pre=2, stk=[0,1], ans=[2, 0]
#   1:end:5   -> ans[1] += 5-2+1=4, 弹1,pre=6, stk=[0],   ans=[2, 4]
#   0:end:6   -> ans[0] += 6-6+1=1, 弹0,pre=7, stk=[],    ans=[3, 4]
#
# 【复杂度分析】
# 时间复杂度 O(m)，空间复杂度 O(m)，其中 m 为日志条数。
# ============================================================================

class Solution:
    def exclusiveTime(self, n: int, logs: list[str]) -> list[int]:
        stk = []
        ans = [0] * n
        pre = 0
        for log in logs:
            # 拆解日志中的函数编号、起止标志与时间戳
            i, op, t = log.split(":")
            i, cur = int(i), int(t)
            if op[0] == "s":
                # 遇到 start 时，先结算栈顶函数在 cur 之前的半开区间耗时
                if stk:
                    ans[stk[-1]] += cur - pre
                stk.append(i)
                pre = cur
            else:
                # 遇到 end 时，弹出栈顶并累计含端点的 cur - pre + 1 时长，同时重置 pre
                ans[stk.pop()] += cur - pre + 1
                pre = cur + 1
        return ans
