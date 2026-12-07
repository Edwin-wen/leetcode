// clang-format off
// ============================================================================
// 3138. 同位字符串连接的最小长度 - 方法一：枚举
//
// 【算法思路】
// 若 s 由若干长度为 k 的同位字符串拼接而成，则 k 必须是 n 的因数，且每一段长度为 k 的子串中各字符频次完全相同，等于全串字符频次 cnt 除以段数 n / k。
// 先统计全串的字符频次 cnt，再从小到大枚举 n 的因数 k；对每个 k 检查每一段长度为 k 的子串计数 cnt1 是否满足 cnt1[c] * (n / k) == cnt[c]，第一个通过检查的 k 即为最小长度。
//
// 【图示推演】
// 示例：s = 「abba」(n = 4)，全串计数 cnt = {'a': 2, 'b': 2}
//   k = 1 (n/k = 4)：第 1 段 「a」 -> 'a':1*4=4 != 2 -> 失败
//   k = 2 (n/k = 2)：
//     第 1 段 「ab」 -> 'a':1*2=2, 'b':1*2=2 -> 匹配
//     第 2 段 「ba」 -> 'a':1*2=2, 'b':1*2=2 -> 匹配
//   返回最小合法长度 2
//
// 【复杂度分析】
// 时间复杂度：O(n * d(n))，其中 d(n) 为 n 的因数个数，每次 check 扫描全串为 O(n)。
// 空间复杂度：O(|Σ|)，字符集大小 |Σ| = 26，仅需固定长度计数数组。
// ============================================================================
// clang-format on

class Solution {
    private int n;
    private char[] s;
    private int[] cnt = new int[26];

    public int minAnagramLength(String s) {
        n = s.length();
        this.s = s.toCharArray();
        for (int i = 0; i < n; ++i) {
            // 统计全串各字母出现次数
            ++cnt[this.s[i] - 'a'];
        }
        for (int i = 1;; ++i) {
            // 从小到大枚举 n 的因数，找到首个合法的同位块长度
            if (n % i == 0 && check(i)) {
                return i;
            }
        }
    }

    private boolean check(int k) {
        for (int i = 0; i < n; i += k) {
            int[] cnt1 = new int[26];
            for (int j = i; j < i + k; ++j) {
                ++cnt1[s[j] - 'a'];
            }
            for (int j = 0; j < 26; ++j) {
                // 若某段字符计数乘段数不等于全串计数，则 k 不合法
                if (cnt1[j] * (n / k) != cnt[j]) {
                    return false;
                }
            }
        }
        return true;
    }
}