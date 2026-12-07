// clang-format off
// ============================================================================
// 1044. 最长重复子串 - 方法一：字符串哈希 + 二分查找
//
// 【题目描述】
// 给你一个字符串 s ，考虑其所有 重复子串 ：即 s 的（连续）子串，在 s 中出现 2 次或更多次。这些出现之间可能存在重叠。
//
// 返回 任意一个 可能具有最长长度的重复子串。如果 s 不含重复子串，那么答案为 "" 。
//
// 示例 1：
//
// 输入：s = "banana"
// 输出："ana"
//
// 示例 2：
//
// 输入：s = "abcd"
// 输出：""
//
// 提示：
//
// - 2 <= s.length <= 3 * 10^4
//
// - s 由小写英文字母组成
//
// 【算法思路】
// 若存在长度为 L 的重复子串，则必存在更短的重复子串，因此答案长度具有单调性，可对子串长度进行二分查找。
// 预处理前缀多项式哈希数组 h 与基数幂数组 p（base = 131），即可在 O(1) 时间内计算任意定长子串的哈希值；check(len) 用哈希集合检测是否存在重复的定长子串，二分逼近最大合法长度。
//
// 【图示推演】
// 示例：s = 「banana」, n = 6, 二分范围 [0, 6]
// mid=3: 子串哈希 {「ban」, 「ana」, 「nan」, 「ana」} -> 命中 「ana」 -> left=3, ans=「ana」
// mid=5: 无重复 -> right=4
// mid=4: 无重复 -> right=3 => 循环结束，返回 「ana」
//
// 【复杂度分析】
// - 时间复杂度：O(n log n)，其中 n 为字符串长度，二分 O(log n) 次，每次线性扫描哈希 O(n)。
// - 空间复杂度：O(n)，用于存储前缀哈希数组、幂数组及哈希集合。
// ============================================================================
// clang-format on

class Solution {
    private long[] p;
    private long[] h;

    public String longestDupSubstring(String s) {
        int base = 131;
        int n = s.length();
        p = new long[n + 10];
        h = new long[n + 10];
        p[0] = 1;
        for (int i = 0; i < n; ++i) {
            // 预处理 base 的幂次与前缀哈希数组
            p[i + 1] = p[i] * base;
            h[i + 1] = h[i] * base + s.charAt(i);
        }
        String ans = "";
        int left = 0, right = n;
        while (left < right) {
            // 向上取整二分最大重复子串长度
            int mid = (left + right + 1) >> 1;
            String t = check(s, mid);
            if (t.length() > 0) {
                left = mid;
                ans = t;
            } else {
                right = mid - 1;
            }
        }
        return ans;
    }

    private String check(String s, int len) {
        int n = s.length();
        Set<Long> vis = new HashSet<>();
        for (int i = 1; i + len - 1 <= n; ++i) {
            int j = i + len - 1;
            // O(1) 计算子串 s[i-1..j-1] 的多项式哈希值并判重
            long t = h[j] - h[i - 1] * p[j - i + 1];
            if (vis.contains(t)) {
                return s.substring(i - 1, j);
            }
            vis.add(t);
        }
        return "";
    }
}