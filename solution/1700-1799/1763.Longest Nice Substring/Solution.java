// clang-format off
// ============================================================================
// 1763. 最长的美好子字符串 - 方法一：枚举 + 哈希表
//
// 【算法思路】
// 字符串长度较小，可以直接枚举所有子串 s[i..j]，并用哈希集合 ss 记录当前子串出现过的字符。
// 对集合中的每个字符 a，利用 ASCII 码大小写相差 32（a ^ 32）检查其对应大小写字符是否也在集合中。
// 若全部满足且当前长度严格大于已知最大长度 mx，则更新最长美好子串的起点与长度（严格大于保证同长时保留最早出现的）。
//
// 【图示推演】
// 以 s = 「YazaAay」 为例：
//   枚举起点 i=0..6，检查每个子串 s[i..j]：
//   i=1, j=3 -> 子串 「aza」 缺 'A','Z' -> 不合法
//   i=3, j=5 -> 子串 「aAa」 集合={'a','A'} 大小写配对完整 -> 合法，更新 mx=3, k=3
//   最终返回 s[3:6] = 「aAa」
//
// 【复杂度分析】
// 时间复杂度：O(n^2 * C)，其中 n 为字符串长度，C <= 52 为字符集大小。
// 空间复杂度：O(C)，哈希集合最多存储 52 个大小写英文字母。
// ============================================================================
// clang-format on

class Solution {
    public String longestNiceSubstring(String s) {
        int n = s.length();
        int k = -1;
        int mx = 0;
        for (int i = 0; i < n; ++i) {
            Set<Character> ss = new HashSet<>();
            for (int j = i; j < n; ++j) {
                ss.add(s.charAt(j));
                boolean ok = true;
                for (char a : ss) {
                    // 异或 32 得到当前字母对应的大小写字符
                    char b = (char) (a ^ 32);
                    // 若配对字符不存在，标记当前子串不合法并提前退出
                    if (!(ss.contains(a) && ss.contains(b))) {
                        ok = false;
                        break;
                    }
                }
                // 长度严格更大时更新最优子串起点 k 与长度 mx
                if (ok && mx < j - i + 1) {
                    mx = j - i + 1;
                    k = i;
                }
            }
        }
        return k == -1 ? "" : s.substring(k, k + mx);
    }
}