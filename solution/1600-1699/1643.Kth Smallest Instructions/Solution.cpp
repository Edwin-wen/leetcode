// clang-format off
// ============================================================================
// 1643. 第 K 条最小指令 - 方法一：组合计数 + 逐位决策
// 【题目描述】
// Bob 站在单元格 (0, 0) ，想要前往目的地 destination ：(row, column) 。他只能向 右 或向 下 走。你可以为 Bob 提供导航 指令 来帮助他到达目的地 destination 。
//
// 指令 用字符串表示，其中每个字符：
//
// - 'H' ，意味着水平向右移动
//
// - 'V' ，意味着竖直向下移动
//
// 能够为 Bob 导航到目的地 destination 的指令可以有多种，例如，如果目的地 destination 是 (2, 3)，"HHHVV" 和 "HVHVH" 都是有效 指令 。
//
// 然而，Bob 很挑剔。因为他的幸运数字是 k，他想要遵循 按字典序排列后的第 k 条最小指令 的导航前往目的地 destination 。k 的编号 从 1 开始 。
//
// 给你一个整数数组 destination 和一个整数 k ，请你返回可以为 Bob 提供前往目的地 destination 导航的 按字典序排列后的第 k 条最小指令 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：destination = [2,3], k = 1
// 输出："HHHVV"
// 解释：能前往 (2, 3) 的所有导航指令 按字典序排列后 如下所示：
// ["HHHVV", "HHVHV", "HHVVH", "HVHHV", "HVHVH", "HVVHH", "VHHHV", "VHHVH", "VHVHH", "VVHHH"].
//
// 示例 2：
//
// [图示见题面]
//
// 输入：destination = [2,3], k = 2
// 输出："HHVHV"
//
// 示例 3：
//
// [图示见题面]
//
// 输入：destination = [2,3], k = 3
// 输出："HHVVH"
//
// 提示：
//
// - destination.length == 2
//
// - 1
//
// - 1 ，其中 nCr(a, b) 表示组合数，即从 a 个物品中选 b 个物品的不同方案数。
//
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