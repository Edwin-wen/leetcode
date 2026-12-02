// clang-format off
// ============================================================================
// 2259. 移除指定数字得到的最大结果 - 方法一：枚举所有删除位置
// 【算法思路】
// 由于每次恰好删除一个字符，所有候选结果字符串的长度完全相同，因此字典序大小与十进制数值大小完全一致。
// 遍历字符串 number 的每个下标 i，若 number[i] == digit，则拼接出删除第 i 位后的字符串 t = number[:i] + number[i+1:]，并与当前最大结果 ans 比较更新。
// 【图示推演】
// 以 number = 「1231」, digit = 「1」 为例：
//   i=0: 删除 「1」 -> 「231」 (ans = 「231」)
//   i=3: 删除 「1」 -> 「123」 (「123」 < 「231」)
// 最终返回 「231」。
// 【复杂度分析】
// 时间复杂度：O(n^2)，其中 n 为字符串长度，最多枚举 n 次，每次拼接与比较耗时 O(n)。
// 空间复杂度：O(n)，用于存储拼接后的结果字符串。
// ============================================================================
// clang-format on

class Solution {
public:
    string removeDigit(string number, char digit) {
        string ans = "0";
        for (int i = 0, n = number.size(); i < n; ++i) {
            char d = number[i];
            // 遇到目标数字 digit 时尝试将其删除
            if (d == digit) {
                // 拼接删除第 i 位后的结果字符串
                string t = number.substr(0, i) + number.substr(i + 1, n - i);
                // 等长数字串的字典序比较等价于数值大小比较
                if (ans < t) {
                    ans = t;
                }
            }
        }
        return ans;
    }
};