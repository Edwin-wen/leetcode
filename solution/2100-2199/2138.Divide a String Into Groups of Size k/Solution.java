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
    public String[] divideString(String s, int k, char fill) {
        int n = s.length();
        String[] ans = new String[(n + k - 1) / k];
        if (n % k != 0) {
            // 若长度不是 k 的倍数，在末尾补齐填充字符 fill
            s += String.valueOf(fill).repeat(k - n % k);
        }
        for (int i = 0; i < ans.length; ++i) {
            // 按长度 k 依次截取每一组子串
            ans[i] = s.substring(i * k, (i + 1) * k);
        }
        return ans;
    }
}