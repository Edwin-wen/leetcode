// clang-format off
// ============================================================================
// 320. 列举单词的全部缩写 - 方法二：二进制枚举掩码
//
// 【算法思路】
// 单词长度为 n（n <= 15），每个字符只有「保留」或「被缩写」两种状态，因此共有 2^n 种缩写方式，与整数 i ∈ [0, 2^n) 的二进制表示一一对应。
// 约定二进制第 j 位为 1 表示缩写第 j 个字符，为 0 表示保留第 j 个字符：
// 从 j = 0 到 n - 1 扫描该二进制掩码，用计数器 cnt 累计连续出现 1 的个数。每当遇到 0 时，若 cnt > 0 则先输出数字 cnt 并清零，再输出字母 word[j]；循环结束后若仍有未输出的 cnt > 0，补在末尾即可。
//
// 【图示推演】
// 示例：word = 「word」 (n = 4), 掩码枚举 i ∈ [0, 15]
// i = 0b0000 (0): 全保留 -> 「word」
// i = 0b0110 (6): j=0 留'w' -> j=1,2 计数 cnt=2 -> j=3 写出'2'+'d' -> 「w2d」
// i = 0b1111 (15): 全为 1 -> 末尾写出 cnt=4 -> 「4」
//
// 【复杂度分析】
// - 时间复杂度：O(n * 2^n)，枚举 2^n 个掩码，每个掩码扫描长度为 n。
// - 空间复杂度：O(n)（不含返回的结果列表），仅使用临时字符串缓冲。
// ============================================================================
// clang-format on

class Solution {
    public List<String> generateAbbreviations(String word) {
        int n = word.length();
        List<String> ans = new ArrayList<>();
        // 用 [0, 2^n) 的整数掩码表示每个字符是否被缩写
        for (int i = 0; i < 1 << n; ++i) {
            StringBuilder s = new StringBuilder();
            int cnt = 0;
            for (int j = 0; j < n; ++j) {
                // 当前比特位为 1 则累加连续缩写长度 cnt
                if ((i >> j & 1) == 1) {
                    ++cnt;
                } else {
                    // 当前比特位为 0 时结算先前累计的数字，再追加当前字母
                    if (cnt > 0) {
                        s.append(cnt);
                        cnt = 0;
                    }
                    s.append(word.charAt(j));
                }
            }
            if (cnt > 0) {
                s.append(cnt);
            }
            ans.add(s.toString());
        }
        return ans;
    }
}