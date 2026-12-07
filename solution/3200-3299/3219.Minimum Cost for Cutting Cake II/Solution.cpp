// clang-format off
// ============================================================================
// 3219. 切蛋糕的最小总开销 II - 方法一：贪心 + 双指针
// 【题目描述】
// 有一个 m x n 大小的矩形蛋糕，需要切成 1 x 1 的小块。
//
// 给你整数 m ，n 和两个数组：
//
// - horizontalCut 的大小为 m - 1 ，其中 horizontalCut[i] 表示沿着水平线 i 切蛋糕的开销。
//
// - verticalCut 的大小为 n - 1 ，其中 verticalCut[j] 表示沿着垂直线 j 切蛋糕的开销。
//
// 一次操作中，你可以选择任意不是 1 x 1 大小的矩形蛋糕并执行以下操作之一：
//
// - 沿着水平线 i 切开蛋糕，开销为 horizontalCut[i] 。
//
// - 沿着垂直线 j 切开蛋糕，开销为 verticalCut[j] 。
//
// 每次操作后，这块蛋糕都被切成两个独立的小蛋糕。
//
// 每次操作的开销都为最开始对应切割线的开销，并且不会改变。
//
// 请你返回将蛋糕全部切成 1 x 1 的蛋糕块的 最小 总开销。
//
// 示例 1：
//
// 输入：m = 3, n = 2, horizontalCut = [1,3], verticalCut = [5]
//
// 输出：13
//
// 解释：
//
// [图示见题面]
//
// - 沿着垂直线 0 切开蛋糕，开销为 5 。
//
// - 沿着水平线 0 切开 3 x 1 的蛋糕块，开销为 1 。
//
// - 沿着水平线 0 切开 3 x 1 的蛋糕块，开销为 1 。
//
// - 沿着水平线 1 切开 2 x 1 的蛋糕块，开销为 3 。
//
// - 沿着水平线 1 切开 2 x 1 的蛋糕块，开销为 3 。
//
// 总开销为 5 + 1 + 1 + 3 + 3 = 13 。
//
// 示例 2：
//
// 输入：m = 2, n = 2, horizontalCut = [7], verticalCut = [4]
//
// 输出：15
//
// 解释：
//
// - 沿着水平线 0 切开蛋糕，开销为 7 。
//
// - 沿着垂直线 0 切开 1 x 2 的蛋糕块，开销为 4 。
//
// - 沿着垂直线 0 切开 1 x 2 的蛋糕块，开销为 4 。
//
// 总开销为 7 + 4 + 4 = 15 。
//
// 提示：
//
// - 1 <= m, n <= 10^5
//
// - horizontalCut.length == m - 1
//
// - verticalCut.length == n - 1
//
// - 1 <= horizontalCut[i], verticalCut[i] <= 10^3
//
// 【算法思路】
// 与「切蛋糕 I」策略完全相同，但数据规模扩大至 m, n <= 10^5，总开销可能超过 32 位整数范围，需使用 64 位整数累加。
// 将 horizontalCut 与 verticalCut 降序排列，双指针每次贪心选择当前开销更大的切割线：横切乘以当前竖直块数 v 并令 h++，纵切乘以当前水平块数 h 并令 v++。
// 【图示推演】
// 以 m=3, n=2, H=[3,1], V=[5]（已降序）为例，初始 h=1, v=1：
// 1) 选 V[0]=5 纵切：ans += 5*1 = 5, v=2
// 2) 选 H[0]=3 横切：ans += 3*2 = 11, h=2
// 3) 选 H[1]=1 横切：ans += 1*2 = 13, h=3，最终总开销 13。
// 【复杂度分析】
// 时间复杂度 O(m log m + n log n)，空间复杂度 O(log m + log n)。
// ============================================================================
// clang-format on

class Solution {
public:
    long long minimumCost(int m, int n, vector<int>& horizontalCut, vector<int>& verticalCut) {
        // 降序排列横纵切割开销，大费用优先切
        sort(horizontalCut.rbegin(), horizontalCut.rend());
        sort(verticalCut.rbegin(), verticalCut.rend());
        long long ans = 0;
        int i = 0, j = 0;
        int h = 1, v = 1;
        while (i < m - 1 || j < n - 1) {
            // 双指针比较当前最大横切与纵切开销
            if (j == n - 1 || (i < m - 1 && horizontalCut[i] > verticalCut[j])) {
                // 使用 1LL 转 64 位防乘法溢出，累加横切开销
                ans += 1LL * horizontalCut[i++] * v;
                h++;
            } else {
                ans += 1LL * verticalCut[j++] * h;
                v++;
            }
        }
        return ans;
    }
};