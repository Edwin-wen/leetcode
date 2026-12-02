// clang-format off
// ============================================================================
// 1643. 第 K 条最小指令 - 方法一：组合计数 + 逐位决策
// 【算法思路】
// 从 (0, 0) 到 (v, h) 的每条路径恰好由 v 个 'V' 和 h 个 'H' 组成。由于 'H' 的字典序小于 'V'，我们从高位到低位逐位确定字符。
// 若当前剩余 h > 0，则以 'H' 开头的合法后缀共有 x = C(v + h - 1, h - 1) 种（在剩余 v + h - 1 个位置中选 h - 1 个放 'H'）。
// 若 k <= x，说明第 k 条指令当前位必为 'H'，令 h 减 1；若 k > x，则当前位必为 'V'，跳过这 x 条以 'H' 开头的指令（令 k -= x, v -= 1）。当 h == 0 时剩余位全填 'V'。
// 【图示推演】
// destination = [2, 3] (v=2, h=3), k = 3
// 位1: x=C(4,2)=6, k=3<=6 -> 填 'H' (v=2, h=2, k=3)
// 位2: x=C(3,1)=3, k=3<=3 -> 填 'H' (v=2, h=1, k=3)
// 位3: x=C(2,0)=1, k=3>1  -> 填 'V' (v=1, h=1, k=2)
// 位4: x=C(1,0)=1, k=2>1  -> 填 'V' (v=0, h=1, k=1)
// 位5: x=C(0,0)=1, k=1<=1 -> 填 'H' -> 结果 「HHVVH」
// 【复杂度分析】
// 时间复杂度：O((h + v) * h)，用于预处理杨辉三角组合数表并逐位构造路径。
// 空间复杂度：O((h + v) * h)（Python 直接调用 comb 时为 O(h + v)）。
// ============================================================================
// clang-format on

class Solution {
public:
    string kthSmallestPath(vector<int>& destination, int k) {
        int v = destination[0], h = destination[1];
        int n = v + h;
        int c[n + 1][h + 1];
        memset(c, 0, sizeof(c));
        c[0][0] = 1;
        for (int i = 1; i <= n; ++i) {
            c[i][0] = 1;
            for (int j = 1; j <= h; ++j) {
                // 利用帕斯卡恒等式预处理组合数 C(i, j)
                c[i][j] = c[i - 1][j] + c[i - 1][j - 1];
            }
        }
        string ans;
        for (int i = 0; i < n; ++i) {
            if (h == 0) {
                ans.push_back('V');
            } else {
                // 计算当前位选 'H' 时对应的路径总数 x
                int x = c[v + h - 1][h - 1];
                // k 大于 x 说明第 k 条路径当前位必为 'V'，跳过以 'H' 开头的 x 条路径
                if (k > x) {
                    ans.push_back('V');
                    --v;
                    k -= x;
                } else {
                    ans.push_back('H');
                    --h;
                }
            }
        }
        return ans;
    }
};