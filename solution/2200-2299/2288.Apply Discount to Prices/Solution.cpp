// clang-format off
// ============================================================================
// 2288. 价格减免 - 方法一：模拟
//
// 【算法思路】
// 将句子按单个空格拆分为单词列表，逐个判断单词是否为合法价格：必须以 '$' 开头、长度大于 1 且 '$' 之后全为数字字符。
// 若是合法价格，将其数值部分乘以 (100 - discount) / 100，格式化为以 '$' 开头且恰好保留两位小数的字符串，最后用空格拼接所有单词返回。
//
// 【图示推演】
// 以 sentence = 「there are $1 $2 and 5$」, discount = 50 为例：
//   「there」「are」「and」「5$」 均不满足「$ + 纯数字」 -> 原样保留
//   「$1」 -> 1 * 0.50 = 0.50 -> 「$0.50」
//   「$2」 -> 2 * 0.50 = 1.00 -> 「$1.00」
//   拼接结果：「there are $0.50 $1.00 and 5$」。
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个字符仅被扫描和处理常数次，其中 n 为 sentence 长度。
// 空间复杂度：O(n)，用于存储拆分后的单词及结果字符串。
// ============================================================================
// clang-format on

class Solution {
public:
    string discountPrices(string sentence, int discount) {
        istringstream is(sentence);
        string w;
        string ans;
        auto check = [](string s) {
            // 校验单词是否以 '$' 开头且后面至少有一位纯数字
            if (s[0] != '$' || s.size() == 1) {
                return false;
            }
            for (int i = 1; i < s.size(); ++i) {
                if (!isdigit(s[i])) {
                    return false;
                }
            }
            return true;
        };
        while (is >> w) {
            if (check(w)) {
                // 用 64 位整数计算折后价格（放大 100 倍），避免浮点精度问题
                long long v = stoll(w.substr(1)) * (100 - discount);
                char t[20];
                // 格式化为两位小数的价格字符串
                sprintf(t, "$%lld.%02lld", v / 100, v % 100);
                ans += t;
            } else {
                ans += w;
            }
            ans += ' ';
        }
        ans.pop_back();
        return ans;
    }
};