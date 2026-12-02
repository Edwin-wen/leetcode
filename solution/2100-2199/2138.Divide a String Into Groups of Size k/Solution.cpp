// clang-format off
// ============================================================================
// 2138. 将字符串拆分为若干长度为 k 的组 - 方法一：模拟
// 【算法思路】
// 按步长 k 顺序切分字符串 s；若字符串长度不能被 k 整除，则最后一组不足 k 个字符，需要用填充字符 fill 补齐至长度 k。
// 可以先在字符串末尾补足缺失的 k - n % k 个 fill 字符再均匀切分，也可以在切出每段后直接对不足长度的末尾段进行右填充。
// 【图示推演】
// 以 s = 「abcdefghij」, k = 3, fill = 'x' 为例：
//   长度 n = 10, 10 % 3 = 1 -> 末尾补 3 - 1 = 2 个 'x' 得 「abcdefghijxx」
//   每 3 个字符切分: [「abc」, 「def」, 「ghi」, 「jxx」]
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为字符串 s 的长度。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<string> divideString(string s, int k, char fill) {
        int n = s.size();
        if (n % k) {
            // 若长度不是 k 的倍数，在末尾补齐填充字符 fill
            s += string(k - n % k, fill);
        }
        vector<string> ans;
        for (int i = 0; i < s.size() / k; ++i) {
            // 按长度 k 依次截取每一组子串
            ans.push_back(s.substr(i * k, k));
        }
        return ans;
    }
};