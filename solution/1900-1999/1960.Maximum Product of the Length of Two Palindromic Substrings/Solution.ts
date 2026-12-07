// ============================================================================
// 1960. 两个回文子字符串长度的最大乘积 - 方法一：Manacher 算法 + 前后缀最大值
//
// 【题目描述】
// 给你一个下标从 0 开始的字符串 s ，你需要找到两个 不重叠的回文 子字符串，它们的长度都必须为 奇数 ，使得它们长度的乘积最大。
//
// 更正式地，你想要选择四个整数 i ，j ，k ，l ，使得 0 <= i <= j < k <= l < s.length ，且子字符串 s[i...j] 和 s[k...l] 都是回文串且长度为奇数。s[i...j] 表示下标从 i 到 j 且 包含 两端下标的子字符串。
//
// 请你返回两个不重叠回文子字符串长度的 最大 乘积。
//
// 回文字符串 指的是一个从前往后读和从后往前读一模一样的字符串。子字符串 指的是一个字符串中一段连续字符。
//
// 示例 1：
//
// 输入：s = "ababbb"
// 输出：9
// 解释：子字符串 "aba" 和 "bbb" 为奇数长度的回文串。乘积为 3 * 3 = 9 。
//
// 示例 2：
//
// 输入：s = "zaaaxbbby"
// 输出：9
// 解释：子字符串 "aaa" 和 "bbb" 为奇数长度的回文串。乘积为 3 * 3 = 9 。
//
// 提示：
//
// - 2 <= s.length <= 10^5
//
// - s 只包含小写英文字母。
//
// 【算法思路】
// 1. 题目要求找两个不重叠的奇数长度回文子串使其长度乘积最大，可枚举分割点 i，求 s[0..i-1] 中最长奇回文与 s[i..n-1] 中最长奇回文的乘积最大值。
// 2. 使用 Manacher 算法在 O(n) 时间内求出以每个位置 i 为中心的最长奇回文半径 hlen[i]（对应长度 2*hlen[i] + 1）。
// 3. 利用回文端点更新 prefix[i + hlen[i]] 和 suffix[i - hlen[i]]，再通过向内收缩（每次长度减 2）补全以每个位置为右/左端点的最长回文长度。
// 4. 最后分别做前缀最大值与后缀最大值，枚举分割点 i 计算 prefix[i-1] * suffix[i] 取最大。
//
// 【图示推演】
// 示例：s = 「ababbb」
//   Manacher 半径 hlen: [0, 1, 1, 0, 1, 0] -> 长度: [1, 3, 3, 1, 3, 1]
//   prefix (前 i 位最长奇回文): [1, 1, 3, 3, 3, 3]
//   suffix (后 i 位最长奇回文): [3, 3, 3, 3, 1, 1]
//   在分割点 i=3 处：prefix[2] * suffix[3] = 3 * 3 = 9
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为字符串 s 的长度，Manacher 算法与前后缀递推均为线性时间。
// 空间复杂度：O(n)，用于存储回文半径及前后缀最大值数组。
// ============================================================================

function maxProduct(s: string): number {
    const n = s.length;
    const hlen = Array(n).fill(0);
    let center = 0;
    let right = 0;
    for (let i = 0; i < n; ++i) {
        if (i < right) {
            // Manacher 算法：利用对称位置镜像值初始化回文半径
            hlen[i] = Math.min(right - i, hlen[2 * center - i]);
        }
        while (
            i - 1 - hlen[i] >= 0 &&
            i + 1 + hlen[i] < n &&
            s[i - 1 - hlen[i]] === s[i + 1 + hlen[i]]
        ) {
            ++hlen[i];
        }
        if (right < i + hlen[i]) {
            center = i;
            right = i + hlen[i];
        }
    }
    const prefix = Array(n).fill(0);
    const suffix = Array(n).fill(0);
    for (let i = 0; i < n; ++i) {
        // 记录以各位置为右/左端点的最长奇回文长度
        prefix[i + hlen[i]] = Math.max(prefix[i + hlen[i]], 2 * hlen[i] + 1);
        suffix[i - hlen[i]] = Math.max(suffix[i - hlen[i]], 2 * hlen[i] + 1);
    }
    for (let i = 1; i < n; ++i) {
        // 回文向内收缩一层长度减 2，补全每个端点的最长奇回文
        prefix[n - i - 1] = Math.max(prefix[n - i - 1], prefix[n - i] - 2);
        suffix[i] = Math.max(suffix[i], suffix[i - 1] - 2);
    }
    for (let i = 1; i < n; ++i) {
        // 递推前缀最大值与后缀最大值
        prefix[i] = Math.max(prefix[i - 1], prefix[i]);
        suffix[n - i - 1] = Math.max(suffix[n - i - 1], suffix[n - i]);
    }
    let ans = 0;
    for (let i = 1; i < n; ++i) {
        // 枚举分割点，更新左右不重叠奇回文长度的最大乘积
        ans = Math.max(ans, prefix[i - 1] * suffix[i]);
    }
    return ans;
}
