// clang-format off
// ============================================================================
// 1007. 行相等的最少多米诺旋转 - 方法一：贪心
// 【题目描述】
// 在一排多米诺骨牌中，tops[i] 和 bottoms[i] 分别代表第 i 个多米诺骨牌的上半部分和下半部分。（一个多米诺是两个从 1 到 6 的数字同列平铺形成的 —— 该平铺的每一半上都有一个数字。）
//
// 我们可以旋转第 i 张多米诺，使得 tops[i] 和 bottoms[i] 的值交换。
//
// 返回能使 tops 中所有值或者 bottoms 中所有值都相同的最小旋转次数。
//
// 如果无法做到，返回 -1.
//
// 示例 1：
//
// [图示见题面]
//
// 输入：tops = [2,1,2,4,2,2], bottoms = [5,2,6,2,3,2]
// 输出：2
// 解释：
// 图一表示：在我们旋转之前， tops 和 bottoms 给出的多米诺牌。
// 如果我们旋转第二个和第四个多米诺骨牌，我们可以使上面一行中的每个值都等于 2，如图二所示。
//
// 示例 2：
//
// 输入：tops = [3,5,1,2,3], bottoms = [3,6,3,3,4]
// 输出：-1
// 解释： 在这种情况下，不可能旋转多米诺牌使一行的值相等。
//
// 提示：
//
// - 2 <= tops.length <= 2 * 10^4
//
// - bottoms.length == tops.length
//
// - 1 <= tops[i], bottoms[i] <= 6
//
// 【算法思路】
// 若最终能让某一行全部等于同一个值 x，则第一张骨牌必须能提供 x，因此 x 只能是 tops[0] 或 bottoms[0]。
// 定义 f(x) 计算将某一行全变为 x 的最少旋转次数：遍历所有骨牌，若存在某列上下均不等于 x 则无解（返回 n + 1）；否则分别统计上下行已等于 x 的数量 cnt1、cnt2，最少旋转次数为 n - max(cnt1, cnt2)。取 min(f(tops[0]), f(bottoms[0])) 即可。
// 【图示推演】
// 示例：tops = [2, 1, 2, 4, 2, 2], bottoms = [5, 2, 6, 2, 3, 2]
//   f(tops[0]=2): 每列均含 2，cnt1=4, cnt2=3 -> 6 - max(4, 3) = 2
//   f(bottoms[0]=5): 第 1 列 (1, 2) 不含 5 -> 返回无解 (7)
//   最终答案 min(2, 7) = 2
// 【复杂度分析】
// 时间复杂度：O(n)，最多扫描数组两遍。空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
    private int n;
    private int[] tops;
    private int[] bottoms;

    public int minDominoRotations(int[] tops, int[] bottoms) {
        n = tops.length;
        this.tops = tops;
        this.bottoms = bottoms;
        // 目标值必为 tops[0] 或 bottoms[0]，取两者较小旋转数
        int ans = Math.min(f(tops[0]), f(bottoms[0]));
        return ans > n ? -1 : ans;
    }

    private int f(int x) {
        int cnt1 = 0, cnt2 = 0;
        for (int i = 0; i < n; ++i) {
            // 若某列上下均不含 x，则该目标值不可行
            if (tops[i] != x && bottoms[i] != x) {
                return n + 1;
            }
            cnt1 += tops[i] == x ? 1 : 0;
            cnt2 += bottoms[i] == x ? 1 : 0;
        }
        // 返回将某行全变为 x 的最少旋转次数
        return n - Math.max(cnt1, cnt2);
    }
}