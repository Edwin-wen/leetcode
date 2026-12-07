// clang-format off
// ============================================================================
// 2761. 和等于目标值的质数对 - 方法一：预处理 + 枚举
// 【算法思路】
// 1. 使用埃拉托斯特尼筛法预处理 [2, n - 1] 内的所有质数，记录在布尔数组 primes 中。
// 2. 在 [2, n / 2] 范围内升序枚举 x，令 y = n - x；若 x 与 y 均为质数，则 [x, y] 为一组满足条件的质数对。
// 【图示推演】
// 例: n = 10
// 埃氏筛标记 [2..9] 中的质数: {2, 3, 5, 7}
// 枚举 x ∈ [2, 5]: x=2(y=8, 否), x=3(y=7, 是), x=4(y=6, 否), x=5(y=5, 是)
// 结果: [[3, 7], [5, 5]]
// 【复杂度分析】
// 时间复杂度：O(n log log n)；空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
    public List<List<Integer>> findPrimePairs(int n) {
        boolean[] primes = new boolean[n];
        Arrays.fill(primes, true);
        // 埃氏筛：若 i 为质数，则将其所有倍数标记为合数
        for (int i = 2; i < n; ++i) {
            if (primes[i]) {
                for (int j = i + i; j < n; j += i) {
                    primes[j] = false;
                }
            }
        }
        List<List<Integer>> ans = new ArrayList<>();
        // 升序枚举 x <= n / 2，保证结果有序且 x <= y
        for (int x = 2; x <= n / 2; ++x) {
            int y = n - x;
            // 若 x 与 n - x 均为质数，加入答案
            if (primes[x] && primes[y]) {
                ans.add(List.of(x, y));
            }
        }
        return ans;
    }
}