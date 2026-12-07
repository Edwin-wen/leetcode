// clang-format off
// ============================================================================
// 3859. 统计包含 K 个不同整数的子数组 - 方法一：滑动窗口 + 容斥
//
// 【算法思路】
// 题目要求统计恰好包含 k 个不同整数、且每个不同整数至少出现 m 次的子数组数量。
// 利用容斥思想，定义 f(lim) 为「至少包含 lim 个不同整数，且至少有 k 个不同整数频次达到 m」的子数组数量，则恰好 k 种的合法子数组数量为 f(k) - f(k + 1)。
// 在 f(lim) 中使用双指针滑动窗口：右端点逐一加入元素，维护哈希表 cnt（不同整数个数）与达标种类数 t（频次 >= m 的整数个数）；一旦窗口同时满足不同整数 >= lim 且 t >= k，就不断右移左端点 l，退出循环后以当前右端点结尾、起点在 [0, l - 1] 的共 l 个子数组均合法。
//
// 【图示推演】
// 示例: nums = [1, 2, 1, 2, 2], k = 2, m = 2
// 计算 f(2) (lim = 2, k = 2):
//   r=0 (x=1): cnt={1:1}, t=0 -> l=0, ans+=0
//   r=1 (x=2): cnt={1:1,2:1}, t=0 -> l=0, ans+=0
//   r=2 (x=1): cnt={1:2,2:1}, t=1 -> l=0, ans+=0
//   r=3 (x=2): cnt={1:2,2:2}, t=2 -> 满足条件，l右移至1 (移除nums[0]=1，t变为1)，ans+=1
//   r=4 (x=2): cnt={1:1,2:3}, t=1 -> l=1，ans+=1 -> f(2) = 2
// 计算 f(3) (lim = 3, k = 2): 不同整数始终不足 3 种，f(3) = 0
// 最终结果: f(2) - f(3) = 2 - 0 = 2
//
// 【复杂度分析】
// 时间复杂度：O(n)，左右指针各遍历数组一次。
// 空间复杂度：O(n)，哈希表最多存储 n 个不同整数。
// ============================================================================
// clang-format on

class Solution {
    private int[] nums;
    private int k;
    private int m;

    public long countSubarrays(int[] nums, int k, int m) {
        this.nums = nums;
        this.k = k;
        this.m = m;
        // 通过 f(k) - f(k + 1) 容斥求出恰好 k 种不同整数的子数组数
        return f(k) - f(k + 1);
    }

    private long f(int lim) {
        Map<Integer, Integer> cnt = new HashMap<>();
        long ans = 0;
        int l = 0;
        int t = 0;

        for (int x : nums) {
            // 当前元素频次刚达到 m 时，达标种类数 t 加 1
            if (cnt.merge(x, 1, Integer::sum) == m) {
                t++;
            }

            // 窗口满足不同数 >= lim 且 t >= k 时，持续右移左端点
            while (cnt.size() >= lim && t >= k) {
                int y = nums[l++];
                int cur = cnt.merge(y, -1, Integer::sum);
                if (cur == m - 1) {
                    --t;
                }
                if (cur == 0) {
                    cnt.remove(y);
                }
            }

            // 起点在 [0, l - 1] 内的子数组均合法，累加 l
            ans += l;
        }

        return ans;
    }
}
