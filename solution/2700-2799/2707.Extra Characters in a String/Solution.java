// clang-format off
// ============================================================================
// 2707. 字符串中的额外字符 - 方法一：哈希表 + 动态规划
//
// 【算法思路】
// 定义 f[i] 表示字符串 s 的前 i 个字符中最少剩下的额外字符数，初始 f[0] = 0。
// 对于第 i 个字符，默认将其视为额外字符即 f[i] = f[i - 1] + 1；同时枚举起点 j ∈ [0, i)，若子串 s[j..i) 在字典哈希集合中，则可更新 f[i] = min(f[i], f[j])。
//
// 【图示推演】
// 以 s = 「leetscode」, dictionary = [「leet」, 「code」] 为例：
//   f[0]=0, f[1..3]=1,2,3
//   i=4: s[0..4)=「leet」在字典中 -> f[4] = min(f[3]+1, f[0]) = 0
//   i=5: s[4]=「s」无法匹配 -> f[5] = f[4] + 1 = 1
//   i=9: s[5..9)=「code」在字典中 -> f[9] = min(f[8]+1, f[5]) = 1
//
// 【复杂度分析】
// 时间复杂度：O(n^3 + L)，其中 n 为 s 长度，L 为字典总长度（切片构造子串耗时 O(n)）。
// 空间复杂度：O(n + L)，DP 数组与哈希集合空间。
// ============================================================================
// clang-format on

class Solution {
    public int minExtraChar(String s, String[] dictionary) {
        // 将字典存入哈希集合
        Set<String> ss = new HashSet<>();
        for (String w : dictionary) {
            ss.add(w);
        }
        int n = s.length();
        int[] f = new int[n + 1];
        f[0] = 0;
        for (int i = 1; i <= n; ++i) {
            // 默认将第 i 个字符作为额外字符
            f[i] = f[i - 1] + 1;
            for (int j = 0; j < i; ++j) {
                // 若子串 s[j..i) 在字典中，则尝试用 f[j] 更新 f[i]
                if (ss.contains(s.substring(j, i))) {
                    f[i] = Math.min(f[i], f[j]);
                }
            }
        }
        return f[n];
    }
}