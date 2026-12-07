// clang-format off
// ============================================================================
// 1316. 不同的循环子字符串 - 方法一：字符串哈希
// 【题目描述】
// 给你一个字符串 text ，请你返回满足下述条件的 不同 非空子字符串的数目：
//
// - 可以写成某个字符串与其自身相连接的形式（即，可以写为 a + a，其中 a 是某个字符串）。
//
// 例如，abcabc 就是 abc 和它自身连接形成的。
//
// 示例 1：
//
// 输入：text = "abcabcabc"
// 输出：3
// 解释：3 个子字符串分别为 "abcabc"，"bcabca" 和 "cabcab" 。
//
// 示例 2：
//
// 输入：text = "leetcodeleetcode"
// 输出：2
// 解释：2 个子字符串为 "ee" 和 "leetcodeleetcode" 。
//
// 提示：
//
// - 1 <= text.length <= 2000
//
// - text 只包含小写英文字母。
//
// 【算法思路】
// 将字符串看作 base = 131 进制数，预处理前缀哈希数组 h 与基数幂数组 p，从而在 O(1) 时间内计算任意子串 text[l..r] 的哈希值。
// 枚举所有长度为偶数的子串 [i, j]，将其平分为左右两半 [i, k] 与 [k+1, j]，若两半哈希值相等则说明构成形如 a + a 的循环子串，将哈希值存入集合去重，最终集合大小即为答案。
// 【图示推演】
// 示例：text = 「abcabcabc」
// 子串 [0..5] = 「abcabc」，中点 k = 2：
//   左半 [0..2] = 「abc」 -> hash(1, 3)
//   右半 [3..5] = 「abc」 -> hash(4, 6)
//   两半哈希相等 -> 加入集合 vis；遍历所有偶数区间后 |vis| = 3
// 【复杂度分析】
// 时间复杂度：O(n^2)，预处理 O(n)，枚举所有偶数长度子串并 O(1) 比较哈希共 O(n^2)。
// 空间复杂度：O(n^2)，最坏情况下哈希集合 vis 最多存储 O(n^2) 个不同循环子串的哈希值。
// ============================================================================
// clang-format on

class Solution {
    private long[] h;
    private long[] p;

    public int distinctEchoSubstrings(String text) {
        int n = text.length();
        int base = 131;
        h = new long[n + 10];
        p = new long[n + 10];
        p[0] = 1;
        for (int i = 0; i < n; ++i) {
            int t = text.charAt(i) - 'a' + 1;
            // 预处理前缀哈希与基数幂（long 自然溢出）
            h[i + 1] = h[i] * base + t;
            p[i + 1] = p[i] * base;
        }
        Set<Long> vis = new HashSet<>();
        for (int i = 0; i < n - 1; ++i) {
            // 以步长 2 枚举右端点，确保子串长度为偶数
            for (int j = i + 1; j < n; j += 2) {
                int k = (i + j) >> 1;
                long a = get(i + 1, k + 1);
                long b = get(k + 2, j + 1);
                // 左右两半哈希相等，加入集合去重
                if (a == b) {
                    vis.add(a);
                }
            }
        }
        return vis.size();
    }

    private long get(int i, int j) {
        // O(1) 计算子串 [i, j] 的哈希值
        return h[j] - h[i - 1] * p[j - i + 1];
    }
}