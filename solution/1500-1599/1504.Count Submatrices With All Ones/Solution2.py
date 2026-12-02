# ============================================================================
# 1504. 统计全 1 子矩形 - 方法二：单调栈
# 【算法思路】
# 在预处理每行向左连续 1 宽度 g[i][j] 的基础上，按列从上到下扫描，用单调递增栈保存三元组 (宽度 w, 行号 r, 以 (r,j) 为右下角的矩形数 c)。
# 弹出栈顶所有宽度 >= cur 的元素后：若栈空则 0..i 行最小宽度均为 cur，贡献 cur * (i + 1)；否则栈顶 r 及以上贡献直接复用 c，r+1..i 行贡献 cur * (i - r)，将每格向上扫描优化为摊还 O(1)。
# 【图示推演】
# 某列宽度序列 g[*][j] = [1, 2, 2]
# i=0(cur=1): 栈空, cnt=1*1=1, 入栈 (1, 0, 1)
# i=1(cur=2): 栈顶(1,0,1)<2, cnt=1+2*(1-0)=3, 入栈 (2, 1, 3)
# i=2(cur=2): 弹出(2,1,3), 栈顶(1,0,1), cnt=1+2*(2-0)=5
# 【复杂度分析】
# 时间复杂度：O(m * n)，空间复杂度：O(m * n)，其中 m、n 为矩阵行列数。
# ============================================================================

class Solution:
    def numSubmat(self, mat: list[list[int]]) -> int:
        m, n = len(mat), len(mat[0])
        g = [[0] * n for _ in range(m)]
        for i in range(m):
            for j in range(n):
                if mat[i][j]:
                    g[i][j] = 1 if j == 0 else 1 + g[i][j - 1]
        ans = 0
        for j in range(n):
            stk = []
            for i in range(m):
                cur = g[i][j]
                # 弹出宽度 >= cur 的栈顶，维持单调递增栈
                while stk and stk[-1][0] >= cur:
                    stk.pop()
                cnt = cur * (i + 1)
                if stk:
                    # 复用栈顶累计矩形数并叠加 (r, i] 区间贡献
                    cnt = stk[-1][2] + cur * (i - stk[-1][1])
                ans += cnt
                # 将当前三元组 (cur, i, cnt) 入栈
                stk.append((cur, i, cnt))
        return ans
