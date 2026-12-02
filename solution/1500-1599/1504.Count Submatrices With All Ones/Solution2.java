// clang-format off
// ============================================================================
// 1504. 统计全 1 子矩形 - 方法二：单调栈
// 【算法思路】
// 在预处理每行向左连续 1 宽度 g[i][j] 的基础上，按列从上到下扫描，用单调递增栈保存三元组 (宽度 w, 行号 r, 以 (r,j) 为右下角的矩形数 c)。
// 弹出栈顶所有宽度 >= cur 的元素后：若栈空则 0..i 行最小宽度均为 cur，贡献 cur * (i + 1)；否则栈顶 r 及以上贡献直接复用 c，r+1..i 行贡献 cur * (i - r)，将每格向上扫描优化为摊还 O(1)。
// 【图示推演】
// 某列宽度序列 g[*][j] = [1, 2, 2]
// i=0(cur=1): 栈空, cnt=1*1=1, 入栈 (1, 0, 1)
// i=1(cur=2): 栈顶(1,0,1)<2, cnt=1+2*(1-0)=3, 入栈 (2, 1, 3)
// i=2(cur=2): 弹出(2,1,3), 栈顶(1,0,1), cnt=1+2*(2-0)=5
// 【复杂度分析】
// 时间复杂度：O(m * n)，空间复杂度：O(m * n)，其中 m、n 为矩阵行列数。
// ============================================================================
// clang-format on

class Solution {
    public int numSubmat(int[][] mat) {
        int m = mat.length, n = mat[0].length;
        int[][] g = new int[m][n];
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (mat[i][j] == 1) {
                    g[i][j] = j == 0 ? 1 : 1 + g[i][j - 1];
                }
            }
        }
        int ans = 0;
        for (int j = 0; j < n; ++j) {
            List<int[]> stk = new ArrayList<>();
            for (int i = 0; i < m; ++i) {
                int cur = g[i][j];
                // 弹出宽度不小于 cur 的栈顶元素
                while (!stk.isEmpty() && stk.get(stk.size() - 1)[0] >= cur) {
                    stk.remove(stk.size() - 1);
                }
                int cnt = cur * (i + 1);
                if (!stk.isEmpty()) {
                    int[] t = stk.get(stk.size() - 1);
                    // 复用栈顶累计值 t[2]，加上 (t[1], i] 区间内宽度为 cur 的贡献
                    cnt = t[2] + cur * (i - t[1]);
                }
                ans += cnt;
                // 将当前状态 (宽度, 行号, 贡献数) 压入栈中
                stk.add(new int[] {cur, i, cnt});
            }
        }
        return ans;
    }
}
