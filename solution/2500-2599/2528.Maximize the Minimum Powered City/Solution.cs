// ============================================================================
// 2528. 最大化城市的最小电量 - 方法一：二分答案 + 差分数组 + 贪心
// 【题目描述】
// 给你一个下标从 0 开始长度为 n 的整数数组 stations ，其中 stations[i] 表示第 i 座城市的供电站数目。
//
// 每个供电站可以在一定 范围 内给所有城市提供电力。换句话说，如果给定的范围是 r ，在城市 i 处的供电站可以给所有满足 |i - j| <= r 且 0 <= i, j <= n - 1 的城市 j 供电。
//
// - |x| 表示 x 的 绝对值 。比方说，|7 - 5| = 2 ，|3 - 10| = 7 。
//
// 一座城市的 电量 是所有能给它供电的供电站数目。
//
// 政府批准了可以额外建造 k 座供电站，你需要决定这些供电站分别应该建在哪里，这些供电站与已经存在的供电站有相同的供电范围。
//
// 给你两个整数 r 和 k ，如果以最优策略建造额外的发电站，返回所有城市中，最小电量的最大值是多少。
//
// 这 k 座供电站可以建在多个城市。
//
// 示例 1：
//
// 输入：stations = [1,2,4,5,0], r = 1, k = 2
// 输出：5
// 解释：
// 最优方案之一是把 2 座供电站都建在城市 1 。
// 每座城市的供电站数目分别为 [1,4,4,5,0] 。
// - 给城市 0 供电的供电站数目为 1 + 4 = 5 。
// - 给城市 1 供电的供电站数目为 1 + 4 + 4 = 9 。
// - 给城市 2 供电的供电站数目为 4 + 4 + 5 = 13 。
// - 给城市 3 供电的供电站数目为 5 + 4 = 9 。
// - 给城市 4 供电的供电站数目为 5 + 0 = 5 。
// 供电站数目最少是 5 。
// 无法得到更优解，所以我们返回 5 。
//
// 示例 2：
//
// 输入：stations = [4,4,4,4], r = 0, k = 3
// 输出：4
// 解释：
// 无论如何安排，总有一座城市的供电站数目是 4 ，所以最优解是 4 。
//
// 提示：
//
// - n == stations.length
//
// - 1 <= n <= 10^5
//
// - 0 <= stations[i] <= 10^5
//
// - 0 <= r <= n - 1
//
// - 0 <= k <= 10^9
//
// 【算法思路】
// 先用差分数组 d 和前缀和 s 预处理出每座城市的初始电量 s[i]（城市 i 的供电站覆盖区间 [max(0, i-r), min(n-1, i+r)]）。
// 最小电量具有单调性，因此二分目标最小电量 x。验证 check(x, k) 时从左到右扫描城市，用差分数组维护新建供电站的增量 t：若当前城市电量 s[i] + t < x，则缺口 dist = x - (s[i] + t)；若剩余预算 k < dist 则不可行，否则贪心地将这 dist 座新电站全部建在能覆盖 i 的最右位置 j = min(i + r, n - 1)，从而最大化惠及后续城市，并用差分数组记录其覆盖区间增量。
// 【图示推演】
// 以 stations = [1, 2, 4, 5, 0], r = 1, k = 2 为例：
//   初始电量 s = [3, 7, 11, 9, 5]
//   检验 x = 5：i=0 时 s[0]=3 < 5，缺口 dist=2，建在 j=min(0+1,4)=1（覆盖 [0,2]）
//   更新后电量 [5, 9, 13, 9, 5]，均 >= 5 且消耗 k=2 -> x=5 可行；x=6 需补建 3 座 > k -> 返回 5。
// 【复杂度分析】
// 时间复杂度：O(n log M)，M 为电量的二分上界；空间复杂度：O(n)。
// ============================================================================

public class Solution {
    private long[] s;
    private long[] d;
    private int n;

    public long MaxPower(int[] stations, int r, int k) {
        n = stations.Length;
        d = new long[n + 1];
        s = new long[n + 1];

        for (int i = 0; i < n; ++i) {
            int left = Math.Max(0, i - r);
            int right = Math.Min(i + r, n - 1);
            // 用差分数组统计每座城市供电站的初始覆盖区间
            d[left] += stations[i];
            d[right + 1] -= stations[i];
        }

        s[0] = d[0];
        for (int i = 1; i < n + 1; ++i) {
            s[i] = s[i - 1] + d[i];
        }

        long leftBound = 0, rightBound = 1L << 40;
        while (leftBound < rightBound) {
            // 二分上界（向上取整）寻找最大的可行最小电量
            long mid = (leftBound + rightBound + 1) >> 1;
            if (Check(mid, r, k)) {
                leftBound = mid;
            } else {
                rightBound = mid - 1;
            }
        }

        return leftBound;
    }

    private bool Check(long x, int r, long k) {
        Array.Fill(d, 0L);
        long t = 0;

        for (int i = 0; i < n; ++i) {
            t += d[i];
            // 计算当前城市 i 距离目标电量 x 的缺口 dist
            long dist = x - (s[i] + t);
            if (dist > 0) {
                if (k < dist) {
                    return false;
                }
                k -= dist;
                // 贪心将新建电站建在能覆盖 i 的最右位置 j = min(i + r, n - 1)
                int j = Math.Min(i + r, n - 1);
                int left = Math.Max(0, j - r);
                int right = Math.Min(j + r, n - 1);
                d[left] += dist;
                d[right + 1] -= dist;
                t += dist;
            }
        }

        return true;
    }
}
