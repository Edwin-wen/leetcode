// clang-format off
// ============================================================================
// 214. 最短回文串 - 方法一：双端滚动字符串哈希
//
// 【题目描述】
// 给定一个字符串 s，你可以通过在字符串前面添加字符将其转换为回文串。找到并返回可以用这种方式转换的最短回文串。
//
// 示例 1：
//
// 输入：s = "aacecaaa"
// 输出："aaacecaaa"
//
// 示例 2：
//
// 输入：s = "abcd"
// 输出："dcbabcd"
//
// 提示：
//
// - 0 <= s.length <= 5 * 10^4
//
// - s 仅由小写英文字母组成
//
// 【算法思路】
// 只能在字符串 s 前端添加字符使其变为回文串，为了使总长度最短，等价于找出 s 本身的最长回文前缀 s[0..idx-1]，再把剩余后缀 s[idx..n-1] 反转拼到 s 最前面。
// 正序扫描 s[0..i]，同步维护两个 base 进制滚动哈希：prefix 按从左到右把 s[i] 追加在低位，suffix 按从右到左把 s[i] 乘以 base^i 加在高位。
// 当 prefix == suffix 时说明 s[0..i] 正读反读哈希一致（极大概率为回文前缀），更新最长回文前缀长度 idx = i + 1。
//
// 【图示推演】
// 例：s = 「aacecaaa」
//   正反同步扫描前缀：
//     i=0 (「a」):       正序「a」 == 反序「a」 -> idx = 1
//     i=1 (「aa」):      正序「aa」 == 反序「aa」 -> idx = 2
//     i=2..5:          正反哈希不等，保持 idx = 2
//     i=6 (「aacecaa」): 正序 == 反序 -> idx = 7 (最长回文前缀长度 7)
//   剩余后缀 s[7..] = 「a」，反转后拼到前面得 「a」 + 「aacecaaa」 = 「aaacecaaa」
//
// 【复杂度分析】
// 时间复杂度：O(n)，单次线性遍历计算滚动哈希并构造答案。
// 空间复杂度：O(1) 辅助空间（不含返回字符串）。
//
// 【语言实现说明】
// C++ 版本采用 unsigned long long 自然溢出，等价于对 2^64 取模。
// ============================================================================
// clang-format on

typedef unsigned long long ull;

class Solution {
public:
    string shortestPalindrome(string s) {
        int base = 131;
        ull mul = 1;
        ull prefix = 0;
        ull suffix = 0;
        int idx = 0, n = s.size();
        for (int i = 0; i < n; ++i) {
            int t = s[i] - 'a' + 1;
            // prefix 将新字符作为最低位滚入，表示 s[0..i] 的正向哈希
            prefix = prefix * base + t;
            // suffix 将新字符乘以最高位权 mul 加在前端，等价于反串哈希
            suffix = suffix + mul * t;
            mul *= base;
            // 正反哈希相等，更新目前找到的最长回文前缀长度 idx
            if (prefix == suffix) idx = i + 1;
        }
        if (idx == n) return s;
        // 截取未能被回文前缀覆盖的后缀并反转，拼接到原串头部
        string x = s.substr(idx, n - idx);
        reverse(x.begin(), x.end());
        return x + s;
    }
};