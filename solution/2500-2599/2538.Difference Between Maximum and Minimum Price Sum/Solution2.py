# ============================================================================
# 2538. 最大价值和与最小价值和的差值 - 方法二：树形 DP + 显式栈
# 【算法思路】
# 与方法一的状态定义完全相同：对每个节点 i 维护不删远端端点的最大向下链 a 与删去远端端点的最大向下链 b，存储在数组 down[i] 中。
# 为避免链状树在 n = 10^5 时触发递归爆栈，改用显式栈 stk 模拟后序遍历：每个栈帧为 (i, fa, state)，state == 0 表示首次访问（先压回 state=1 的后序结算帧，再压入所有子节点），state == 1 表示所有子节点已结算完毕，用 down[j] 拼接更新 ans 并写回 down[i]。
# 【图示推演】
# 以 0-1-2 链（price=[1,1,1]）为例：
#   入栈 (0,-1,0) -> 展开为 (0,-1,1), (1,0,0) -> 展开为 (1,0,1), (2,1,0)
#   结算 2：down[2]=(1, 0)
#   结算 1：用 down[2] 更新 ans=1, down[1]=(2, 1)
#   结算 0：用 down[1] 更新 ans=2, down[0]=(3, 2) -> 返回 2。
# 【复杂度分析】
# 时间复杂度：O(n)；空间复杂度：O(n)。
# ============================================================================

class Solution:
    def maxOutput(self, n: int, edges: list[list[int]], price: list[int]) -> int:
        g = [[] for _ in range(n)]
        for a, b in edges:
            g[a].append(b)
            g[b].append(a)
        down = [(0, 0)] * n
        ans = 0
        stk = [(0, -1, 0)]
        while stk:
            i, fa, state = stk.pop()
            # 首次访问节点 i：压回后序结算标记，再将所有子节点入栈
            if state == 0:
                stk.append((i, fa, 1))
                for j in g[i]:
                    if j != fa:
                        stk.append((j, i, 0))
            else:
                a, b = price[i], 0
                for j in g[i]:
                    if j != fa:
                        c, d = down[j]
                        # 所有子节点已结算：拼接经过 i 且删去一个端点的路径更新答案
                        ans = max(ans, a + d, b + c)
                        a = max(a, price[i] + c)
                        b = max(b, price[i] + d)
                # 保存节点 i 的两条最大向下路径和供父节点使用
                down[i] = (a, b)
        return ans
