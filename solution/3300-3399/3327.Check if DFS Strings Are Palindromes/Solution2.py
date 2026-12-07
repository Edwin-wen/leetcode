# ============================================================================
# 3327. 判断 DFS 字符串是否是回文串 - 方法二：显式栈 + 字符串哈希
#
# 【算法思路】
# 当树退化为长度为 10^5 的链时，递归 DFS 可能触发栈溢出。改用显式栈模拟后序遍历：栈中保存 (节点 i, 状态 state)。
# 首次弹出 (i, 0) 时记录子树左端点 l = len(dfsStr) + 1，先压入出栈标记 (i, 1)，再逆序压入所有子节点 (child, 0)，确保子节点按编号升序被访问；再次弹出 (i, 1) 时追加 s[i] 并记录右端点 r。
# 随后对正串 dfsStr 与反转串分别建立滚动哈希，O(1) 校验每个节点区间 [l, r] 的前半与反串对应前半是否一致。
#
# 【图示推演】
# 显式栈模拟后序遍历（以节点 0 的孩子 [1, 2] 为例）：
#   弹出 (0,0) -> 记录 l[0]=1，压入 (0,1)、(2,0)、(1,0)
#   先处理完子树 1，再处理完子树 2
#   弹出 (0,1) -> 追加 s[0]，记录 r[0]=len(dfsStr)，与递归后序完全一致。
#
# 【复杂度分析】
# 时间复杂度：O(n)，每个节点入栈出栈各两次，哈希构建与查询均为 O(n)。
# 空间复杂度：O(n)，显式栈、邻接表及哈希数组均占用线性空间。
# ============================================================================

class Hashing:
    __slots__ = ["mod", "h", "p"]

    def __init__(self, s: list[str], base: int, mod: int):
        self.mod = mod
        self.h = [0] * (len(s) + 1)
        self.p = [1] * (len(s) + 1)
        for i in range(1, len(s) + 1):
            self.h[i] = (self.h[i - 1] * base + ord(s[i - 1])) % mod
            self.p[i] = (self.p[i - 1] * base) % mod

    def query(self, l: int, r: int) -> int:
        # O(1) 计算子串 [l, r] 的滚动哈希值
        return (self.h[r] - self.h[l - 1] * self.p[r - l + 1]) % self.mod


class Solution:
    def findAnswer(self, parent: list[int], s: str) -> list[bool]:
        n = len(s)
        g = [[] for _ in range(n)]
        for i in range(1, n):
            g[parent[i]].append(i)
        dfsStr = []
        pos = [(0, 0)] * n
        stk = [(0, 0)]
        while stk:
            i, state = stk.pop()
            if state == 0:
                pos[i] = (len(dfsStr) + 1, 0)
                stk.append((i, 1))
                # 逆序压入子节点，保证出栈顺序按节点编号升序遍历
                for j in reversed(g[i]):
                    stk.append((j, 0))
            else:
                dfsStr.append(s[i])
                l, _ = pos[i]
                pos[i] = (l, len(dfsStr))

        base, mod = 13331, 998244353
        h1 = Hashing(dfsStr, base, mod)
        h2 = Hashing(dfsStr[::-1], base, mod)
        ans = []
        for i in range(n):
            l, r = pos[i]
            k = r - l + 1
            # 比较区间前半段与反转串对应前半段的哈希值判断是否回文
            v1 = h1.query(l, l + k // 2 - 1)
            v2 = h2.query(n - r + 1, n - r + 1 + k // 2 - 1)
            ans.append(v1 == v2)
        return ans
