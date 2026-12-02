// clang-format off
// ============================================================================
// 2137. 通过倒水操作让所有的水桶所含水量相等 - 方法一：二分查找（浮点数二分）
// 【算法思路】
// 最终公共水位具有单调性：若所有水桶能达到水位 v，则必然也能达到任意更低的水位。因此可在 [0, max(buckets)] 区间内对最终水位进行实数二分。
// 判定水位 v 是否可行时，统计高于 v 的水桶可倒出的总水量 a，以及低于 v 的水桶计入损耗后需要倒出的总水量 b = sum((v - x) * 100 / (100 - loss))，当且仅当 a >= b 时可行。
// 【图示推演】
// 以 buckets = [1, 2, 7], loss = 80 为例：
//   检查 v = 2.0: 高于 2 的水桶可倒出 a = 7 - 2 = 5
//                 低于 2 的水桶需倒出 b = (2 - 1) * 100 / 20 = 5
//   a >= b 成立且区间收敛于 2.0 -> 返回 2.00000
// 【复杂度分析】
// 时间复杂度：O(n log(M / eps))，空间复杂度：O(1)，其中 n 为水桶数，M 为最大初始水量，eps = 1e-5。
// ============================================================================
// clang-format on

class Solution {
    public double equalizeWater(int[] buckets, int loss) {
        double l = 0, r = Arrays.stream(buckets).max().getAsInt();
        // 在 [0, max(buckets)] 上执行实数二分直至精度满足 1e-5
        while (r - l > 1e-5) {
            double mid = (l + r) / 2;
            if (check(buckets, loss, mid)) {
                l = mid;
            } else {
                r = mid;
            }
        }
        return l;
    }

    private boolean check(int[] buckets, int loss, double v) {
        double a = 0;
        double b = 0;
        for (int x : buckets) {
            if (x > v) {
                // 累加水量高于 v 的水桶可提供的倒出水量 a
                a += x - v;
            } else {
                // 累加水量低于 v 的水桶计入损耗后所需倒出水量 b
                b += (v - x) * 100 / (100 - loss);
            }
        }
        return a >= b;
    }
}