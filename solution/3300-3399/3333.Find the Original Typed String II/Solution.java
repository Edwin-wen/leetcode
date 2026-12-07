// clang-format off
// ============================================================================
// 3333. 找到初始输入字符串 II - 方法一：正难则反 + 动态规划 + 前缀和优化
// 【题目描述】
// Alice 正在她的电脑上输入一个字符串。但是她打字技术比较笨拙，她 可能 在一个按键上按太久，导致一个字符被输入 多次 。
//
// 给你一个字符串 word ，它表示 最终 显示在 Alice 显示屏上的结果。同时给你一个 正 整数 k ，表示一开始 Alice 输入字符串的长度 至少 为 k 。
//
// 请你返回 Alice 一开始可能想要输入字符串的总方案数。
//
// 由于答案可能很大，请你将它对 10^9 + 7 取余 后返回。
//
// 示例 1：
//
// 输入：word = "aabbccdd", k = 7
//
// 输出：5
//
// 解释：
//
// 可能的字符串包括："aabbccdd" ，"aabbccd" ，"aabbcdd" ，"aabccdd" 和 "abbccdd" 。
//
// 示例 2：
//
// 输入：word = "aabbccdd", k = 8
//
// 输出：1
//
// 解释：
//
// 唯一可能的字符串是 "aabbccdd" 。
//
// 示例 3：
//
// 输入：word = "aaabbb", k = 3
//
// 输出：8
//
// 提示：
//
// - 1 <= word.length <= 5 * 10^5
//
// - word 只包含小写英文字母。
//
// - 1 <= k <= 2000
//
// 【算法思路】
// 将 word 按连续相同字符分组。每组至少保留 1 个字符，不限总长度的总方案数 a 为各组长度之积。
// 由于 n <= 5*10^5 但 k <= 2000，采用正难则反：用总方案数 a 减去「最终长度 < k」的方案数 b。
// 每组先强制选 1 个字符，将 k 减去组数；若此时 k < 1 说明任意合法选择都满足长度 >= k，直接返回 a。否则将每组剩余可选数 cur - 1 存入 nums，用 f[i][j] 表示前 i 组额外再选 j 个字符的方案数，并用前缀和 s 将转移优化为 O(1)。
// 【图示推演】
// 示例：word = 「aabbccdd」, k = 7
// 分组长度：[2, 2, 2, 2]，总方案数 a = 2*2*2*2 = 16
// 每组先选 1 个后：剩余 k = 7 - 4 = 3，剩余可选 nums = [1, 1, 1, 1]
// DP 统计额外选 j < 3 个的方案数：j=0 有 1 种，j=1 有 4 种，j=2 有 6 种，合计 b = 11
// 最终答案：(a - b) mod (10^9+7) = 16 - 11 = 5
// 【复杂度分析】
// 时间复杂度：O(n + k^2)，分组耗时 O(n)，nums 长度不超过 k，DP 与前缀和耗时 O(k^2)。
// 空间复杂度：O(k^2)，二维 DP 数组 f 的空间开销。
// ============================================================================
// clang-format on

class Solution {
    public int possibleStringCount(String word, int k) {
        final int mod = (int) 1e9 + 7;
        List<Integer> nums = new ArrayList<>();
        long ans = 1;
        int cur = 0;
        int n = word.length();

        for (int i = 0; i < n; i++) {
            cur++;
            if (i == n - 1 || word.charAt(i) != word.charAt(i + 1)) {
                if (cur > 1) {
                    if (k > 0) {
                        // 记录当前组除必选 1 个外剩余可选的字符数
                        nums.add(cur - 1);
                    }
                    // 累乘各组长度，得到无长度限制的总方案数 ans
                    ans = ans * cur % mod;
                }
                cur = 0;
                // 每组至少选 1 个字符，剩余长度下界 k 减 1
                k--;
            }
        }

        if (k < 1) {
            return (int) ans;
        }

        int m = nums.size();
        int[][] f = new int[m + 1][k];
        f[0][0] = 1;

        for (int i = 1; i <= m; i++) {
            int x = nums.get(i - 1);
            long[] s = new long[k + 1];
            for (int j = 0; j < k; j++) {
                // 计算上一行 DP 状态的前缀和数组 s
                s[j + 1] = (s[j] + f[i - 1][j]) % mod;
            }
            for (int j = 0; j < k; j++) {
                int l = Math.max(0, j - x);
                // 用前缀和 O(1) 转移区间 [max(0, j-x), j] 之和
                f[i][j] = (int) ((s[j + 1] - s[l] + mod) % mod);
            }
        }

        long sum = 0;
        for (int j = 0; j < k; j++) {
            sum = (sum + f[m][j]) % mod;
        }

        // 正难则反：总方案数减去长度不足 k 的方案数
        return (int) ((ans - sum + mod) % mod);
    }
}
