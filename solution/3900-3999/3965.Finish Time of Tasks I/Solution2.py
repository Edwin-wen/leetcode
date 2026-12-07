# ============================================================================
# 3965. 任务完成时间 I - 方法二：显式栈
#
# 【算法思路】
# 当树退化为长链时递归深度可达 10^5，使用显式栈模拟后序遍历可避免栈溢出。
# 栈中保存 (节点, 状态)：状态 0 表示首次访问，若是叶子直接记录 baseTime[i]，否则压入 (i, 1) 再压入所有子节点 (j, 0)；状态 1 表示子节点已全部算完，汇总 earliest 与 latest 计算 fin[i]。
#
# 【图示推演】
# 示例：0(9) -> 1(5) -> 2(3)
# 入栈/出栈模拟后序：
#   弹出 (0,0) -> 压入 (0,1), (1,0)
#   弹出 (1,0) -> 压入 (1,1), (2,0)
#   弹出 (2,0) -> 叶子, fin[2] = 3
#   弹出 (1,1) -> fin[1] = 3 + (3-3+5) = 8
#   弹出 (0,1) -> fin[0] = 8 + (8-8+9) = 17
#
# 【复杂度分析】
# - 时间复杂度：O(n)，每个节点最多入栈出栈两次。
# - 空间复杂度：O(n)，邻接表、完成时间数组及显式栈共占用 O(n) 空间。
# ============================================================================

class Solution:
    def finishTime(self, n: int, edges: list[list[int]], baseTime: list[int]) -> int:
        g = [[] for _ in range(n)]
        for u, v in edges:
            g[u].append(v)
        fin = [0] * n
        # 显式栈保存 (节点, 状态) 模拟后序遍历
        stk = [(0, 0)]
        while stk:
            i, state = stk.pop()
            if state == 0:
                if not g[i]:
                    fin[i] = baseTime[i]
                else:
                    # 非叶节点先压入退出标记 (i, 1)，再压入各子节点
                    stk.append((i, 1))
                    for j in g[i]:
                        stk.append((j, 0))
            else:
                earliest, latest = inf, -inf
                for j in g[i]:
                    a = fin[j]
                    earliest = min(earliest, a)
                    latest = max(latest, a)
                # 子节点均已结算，计算当前节点的完成时间
                own = (latest - earliest) + baseTime[i]
                fin[i] = latest + own
        return fin[0]
