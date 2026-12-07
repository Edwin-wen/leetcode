// clang-format off
// ============================================================================
// 3404. 统计特殊子序列的数目 - 方法一：移项约分 + 哈希表动态维护
// 【算法思路】
// 将等式 nums[p] * nums[r] == nums[q] * nums[s] 移项改写为分数相等：nums[p] / nums[q] == nums[s] / nums[r]。两个正整数分数相等当且仅当分子分母同除以 gcd 后的最简分数对相同。
// 先预处理所有满足 r >= 4 且 s >= r + 2 的右侧数对 (r, s)，将其最简分数 (d/g, c/g) 计入哈希表 cnt；随后从左到右枚举 q（2 <= q < n - 4），先枚举所有合法 p <= q - 2 查询 cnt[(a/g, b/g)] 累加答案，再将随着 q 右移即将不再满足 r - q > 1 的 r = q + 2 对应的所有 (r, s) 从 cnt 中剔除。
// 【图示推演】
// 示例 1: nums = [1, 2, 3, 4, 3, 6, 1], n = 7
// 初始统计 r >= 4 的右侧对: (r=4, s=6) -> (c=3, d=1) -> 最简比 (d/g, c/g) = (1, 3), cnt[(1,3)] = 1
// 枚举 q = 2 (b=3): 枚举 p = 0 (a=1) -> 最简比 (a/g, b/g) = (1, 3) -> 命中 cnt[(1,3)]=1, ans += 1
// 随后移除 r = q + 2 = 4 对应的所有右侧对 -> 返回 ans = 1
// 【复杂度分析】
// 时间复杂度：O(n^2 log U)，其中 U = max(nums) <= 1000，每对数计算 gcd 耗时 O(log U)。空间复杂度：O(min(n^2, U^2))。
// ============================================================================
// clang-format on

class Solution {
    public long numberOfSubsequences(int[] nums) {
        int n = nums.length;
        Map<Integer, Integer> cnt = new HashMap<>();
        for (int r = 4; r < n - 2; ++r) {
            int c = nums[r];
            for (int s = r + 2; s < n; ++s) {
                int d = nums[s];
                int g = gcd(c, d);
                // 预处理所有 r >= 4 的右侧对，按最简分数 (d/g, c/g) 计数
                cnt.merge(((d / g) << 12) | (c / g), 1, Integer::sum);
            }
        }
        long ans = 0;
        for (int q = 2; q < n - 4; ++q) {
            int b = nums[q];
            for (int p = 0; p < q - 1; ++p) {
                int a = nums[p];
                int g = gcd(a, b);
                // 枚举左侧对 (p, q)，累加匹配的最简分数计数
                ans += cnt.getOrDefault(((a / g) << 12) | (b / g), 0);
            }
            int c = nums[q + 2];
            for (int s = q + 4; s < n; ++s) {
                int d = nums[s];
                int g = gcd(c, d);
                // q 右移前移除 r = q + 2 对应的右侧对，保持 r - q > 1
                cnt.merge(((d / g) << 12) | (c / g), -1, Integer::sum);
            }
        }
        return ans;
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
