# ============================================================================
# 3812. 翻转树上最少边 - 方法二：显式栈
# 【算法思路】
# 当树退化为长度为 10^5 的长链时，递归 DFS 可能触发栈溢出，因此使用显式栈模拟后序遍历。
# 栈中存放三元组 (a, fa, state)：state=0 表示首次进入节点，先压回 (a, fa, 1) 作为离开标记，再将所有子节点以 state=0 压栈。
# state=1 表示子树已全部处理完毕，此时汇总各子节点的 need[b]：若为真则记录边下标并将当前需求 rev 取反，最终写入 need[a]。
# 【图示推演】
# 示例：0 -(e0)- 1 -(e1)- 2, start = 「010」, target = 「100」
#   入栈顺序：(0,-1,0) -> 展开为 (0,-1,1), (1,0,0) -> 展开为 (0,-1,1), (1,0,1), (2,1,0)
#   弹出 (2,1,0)->(2,1,1): need[2] = ('0'!='0') = false
#   弹出 (1,0,1): 子节点 2 无需翻转，need[1] = ('1'!='0') = true
#   弹出 (0,-1,1): need[1]=true -> 选边 e0，rev 由 true 取反为 false -> need[0]=false
# 根节点 need[0] 为假，排序后返回 [0]
# 【复杂度分析】
# 时间复杂度：O(n log n)，空间复杂度：O(n)，其中 n 为树中节点数。
# ============================================================================

class Solution:
    def minimumFlips(
        self, n: int, edges: list[list[int]], start: str, target: str
    ) -> list[int]:
        g = [[] for _ in range(n)]
        for i, (a, b) in enumerate(edges):
            g[a].append((b, i))
            g[b].append((a, i))
        ans = []
        need = [False] * n
        stk = [(0, -1, 0)]
        while stk:
            a, fa, state = stk.pop()
            if state == 0:
                # 先压入离开状态 1，再压入孩子节点以模拟后序遍历
                stk.append((a, fa, 1))
                for b, _ in g[a]:
                    if b != fa:
                        stk.append((b, a, 0))
            else:
                rev = start[a] != target[a]
                for b, i in g[a]:
                    # 汇总子节点 need[b]，记录必须翻转的边并取反 rev
                    if b != fa and need[b]:
                        ans.append(i)
                        rev = not rev
                need[a] = rev
        # 根节点 need[0] 为真表示无解
        if need[0]:
            return [-1]
        ans.sort()
        return ans
