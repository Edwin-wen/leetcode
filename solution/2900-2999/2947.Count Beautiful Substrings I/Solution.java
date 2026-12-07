// clang-format off
// ============================================================================
// 2947. 统计美丽子字符串 I - 方法一：枚举
//
// 【算法思路】
// 由于字符串长度 n <= 1000，可以直接采用 O(n^2) 的双重循环枚举所有非空子串 s[i..j]。
// 预先用数组或集合标记 5 个元音字母；固定左端点 i 后向右扩展 j，动态累加元音数量 vowels。
// 辅音数量 consonants 等于子串长度 (j - i + 1) 减去 vowels，满足两个条件即累加答案。
//
// 【图示推演】
// 以 s = 「baeyh」, k = 2 为例：
//   i=0: j=0(「b」) v=0,c=1; j=1(「ba」) v=1,c=1, 1*1%2!=0
//        j=3(「baey」) v=2,c=2, 2*2%2==0 -> ans=1
//   i=1: j=4(「aeyh」) v=2,c=2, 2*2%2==0 -> ans=2
//   其余子串均不满足条件 -> 最终返回 2
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，枚举所有子串并 O(1) 维护元辅音计数。
// 空间复杂度：O(1)，仅使用固定大小 26 的元音标记表。
// ============================================================================
// clang-format on

class Solution {
    public int beautifulSubstrings(String s, int k) {
        int n = s.length();
        int[] vs = new int[26];
        for (char c : "aeiou".toCharArray()) {
            // 预处理元音字母标记数组，便于 O(1) 判断
            vs[c - 'a'] = 1;
        }
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            int vowels = 0;
            for (int j = i; j < n; ++j) {
                // 右端点扩展时累加当前字符是否为元音
                vowels += vs[s.charAt(j) - 'a'];
                // 子串长度减去元音数即为辅音数
                int consonants = j - i + 1 - vowels;
                // 同时满足元辅音相等且乘积能被 k 整除时计入答案
                if (vowels == consonants && vowels * consonants % k == 0) {
                    ++ans;
                }
            }
        }
        return ans;
    }
}