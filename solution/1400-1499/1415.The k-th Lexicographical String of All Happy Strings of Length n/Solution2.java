// clang-format off
// ============================================================================
// 1415. 长度为 n 的开心字符串中字典序第 k 小的字符串 - 方法二：数学
// 【算法思路】
// 长度为 n 的开心字符串共有 3 * 2^(n-1) 个；若 k 超出总数直接返回空串。
// 确定第 i 位字符时，后续 n - i - 1 位各有 2 种选择，因此每个合法候选字符对应 remain = 2^(n - i - 1) 个字符串。按 「a」、「b」、「c」 枚举与前一位不同的字符：若 k <= remain 则锁定该字符，否则令 k -= remain 跳过整个分支。
// 【图示推演】
// 以 n = 3, k = 9 为例，总数 3 * 4 = 12：
// i=0 (remain=4)：a 跳过(k=5)，b 跳过(k=1)，选 c -> ans=「c」
// i=1 (remain=2)：与 c 不同选 a (k=1 <= 2) -> ans=「ca」
// i=2 (remain=1)：与 a 不同选 b (k=1 <= 1) -> ans=「cab」
// 【复杂度分析】
// 时间复杂度：O(n)，逐位直接确定字符；空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
    public String getHappyString(int n, int k) {
        // k 超过开心字符串总数 3 * 2^(n-1) 时无解
        if (k > 3 * (1 << (n - 1))) {
            return "";
        }
        String cs = "abc";
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < n; i++) {
            // 当前位选定后，剩余后缀共有 2^(n-i-1) 种组合
            int remain = 1 << (n - i - 1);
            for (char c : cs.toCharArray()) {
                if (ans.length() > 0 && ans.charAt(ans.length() - 1) == c) {
                    continue;
                }
                // 第 k 个落在当前字符分支内则锁定该字符，否则跳过
                if (k <= remain) {
                    ans.append(c);
                    break;
                }
                k -= remain;
            }
        }
        return ans.toString();
    }
}
