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
public:
    int numSubmat(vector<vector<int>>& mat) {
        int m = mat.size(), n = mat[0].size();
        vector<vector<int>> g(m, vector<int>(n));
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (mat[i][j] == 1) {
                    g[i][j] = j == 0 ? 1 : 1 + g[i][j - 1];
                }
            }
        }
        int ans = 0;
        for (int j = 0; j < n; ++j) {
            vector<array<int, 3>> stk;
            for (int i = 0; i < m; ++i) {
                int cur = g[i][j];
                // 弹出栈顶宽度 >= cur 的记录，找到上方最近更窄的行
                while (!stk.empty() && stk.back()[0] >= cur) {
                    stk.pop_back();
                }
                int cnt = cur * (i + 1);
                if (!stk.empty()) {
                    // 复用栈顶行及以上的答案，并加上中间区间 (r, i] 的贡献
                    cnt = stk.back()[2] + cur * (i - stk.back()[1]);
                }
                ans += cnt;
                // 将当前 (宽度, 行号, 子矩形总数) 压入单调栈
                stk.push_back({cur, i, cnt});
            }
        }
        return ans;
    }
};
