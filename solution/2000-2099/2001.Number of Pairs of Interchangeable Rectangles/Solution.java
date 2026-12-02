// clang-format off
// ============================================================================
// 2001. 可互换矩形的组数 - 方法一：数学 + 哈希表
// 【算法思路】
// 两个矩形可互换当且仅当它们的宽高比 w/h 相等；为避免浮点精度误差，用最大公约数 g = gcd(w, h) 将 (w, h) 约分为最简分数 (w/g, h/g)。
// 使用哈希表 cnt 统计每个最简宽高比已出现的次数：遍历每个矩形时，先将当前已有的同比例数量 cnt[key] 累加到答案（与之前每个同比例矩形配对），再将计数加 1。
// 【图示推演】
// 以 rectangles = [[4,8], [3,6], [10,20], [15,30]] 为例：
//   [4,8]   -> 约分 (1,2)，已有 0 个 -> ans += 0, cnt[(1,2)] = 1
//   [3,6]   -> 约分 (1,2)，已有 1 个 -> ans += 1, cnt[(1,2)] = 2
//   [10,20] -> 约分 (1,2)，已有 2 个 -> ans += 2, cnt[(1,2)] = 3
//   [15,30] -> 约分 (1,2)，已有 3 个 -> ans += 3, cnt[(1,2)] = 4  ==> ans = 6
// 【复杂度分析】
// 时间复杂度：O(n log M)，其中 n 为矩形数量，M 为矩形的最大边长。
// 空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
    public long interchangeableRectangles(int[][] rectangles) {
        long ans = 0;
        Map<Long, Integer> cnt = new HashMap<>();
        for (var e : rectangles) {
            int w = e[0], h = e[1];
            // 求最大公约数并将宽高化简为最简分数
            int g = gcd(w, h);
            w /= g;
            h /= g;
            // 将最简比 (w, h) 压缩编码为唯一 Long 键
            long x = (long) w * 100001 + h;
            // 累加之前同比例矩形个数，再将当前计数加 1
            ans += cnt.getOrDefault(x, 0);
            cnt.merge(x, 1, Integer::sum);
        }
        return ans;
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}