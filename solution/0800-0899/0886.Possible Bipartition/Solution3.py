# ============================================================================
# 886. 可能的二分法 - 方法三：显式栈迭代染色
#
# 【算法思路】
# 核心二分图染色逻辑与方法一完全一致，但使用显式栈（迭代 DFS）替代递归调用，避免当嫌恶关系形成长链时触发递归深度上限（如 Python 默认递归栈限制）。
# 遍历所有节点，遇到未染色节点 start 则染为 1 并入栈；每次弹出节点 i，检查其所有邻居 j：若与 i 同色则返回 false，若未染色则染为 3 - color[i] 并压栈。
#
# 【图示推演】
# 示例：n = 4, dislikes = [[1, 2], [1, 3], [2, 4]]（转为 0-based）
# start=0: color[0]=1, stk=[0]
# 弹 0: 邻居 1, 2 染 2, stk=[1, 2]
# 弹 2: 邻居 0(色1!=2), stk=[1]
# 弹 1: 邻居 0(色1!=2), 邻居 3 染 1, stk=[3]
# 弹 3: 邻居 1(色2!=1), 栈空 -> 无冲突返回 true
#
# 【复杂度分析】
# - 时间复杂度：O(n + m)，每个节点与每条边均访问常数次。
# - 空间复杂度：O(n + m)，邻接表、颜色数组与显式栈空间。
# ============================================================================

class Solution:
    def possibleBipartition(self, n: int, dislikes: list[list[int]]) -> bool:
        g = defaultdict(list)
        for a, b in dislikes:
            a, b = a - 1, b - 1
            g[a].append(b)
            g[b].append(a)
        color = [0] * n
        for start in range(n):
            if color[start]:
                continue
            color[start] = 1
            # 显式栈迭代染色，避免长链超出 Python 递归深度限制
            stk = [start]
            while stk:
                i = stk.pop()
                for j in g[i]:
                    # 发现同色邻居说明图非二分图
                    if color[j] == color[i]:
                        return False
                    if color[j] == 0:
                        # 给未染色邻居染相反颜色并压栈
                        color[j] = 3 - color[i]
                        stk.append(j)
        return True
