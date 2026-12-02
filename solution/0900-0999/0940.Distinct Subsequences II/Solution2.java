// clang-format off
// ============================================================================
// 940. 不同的子序列 II - 方法二：动态规划优化
//
// 【算法思路】
// 方法一每读入一个字符都要对长度为 26 的数组 f 求和，可以通过维护全局总和 ans 来消除内层循环。
// 当遇到字符 c（对应下标 i）时，新的 f[i]' 应等于 ans + 1，故以 c 结尾的净增量 add = f[i]' - f[i] = ans + 1 - f[i]（取模时注意加上 mod 防止负数）。
// 随后只需 O(1) 地同步更新总和 ans = (ans + add) % mod 与 f[i] = (f[i] + add) % mod，最终 ans 即为全部不同非空子序列的数目。
//
// 【图示推演】
// 以 s = 「aba」 为例，初始 f = {a:0, b:0}, ans = 0：
// 1. 读入 'a'：add = 0 + 1 - 0 = 1 ──> ans = 1, f[a] = 1
// 2. 读入 'b'：add = 1 + 1 - 0 = 2 ──> ans = 3, f[b] = 2
// 3. 读入 'a'：add = 3 + 1 - 1 = 3 ──> ans = 6, f[a] = 4
// 直接返回 ans = 6。
//
// 【复杂度分析】
// 时间复杂度：O(n)，单次遍历每个字符仅需 O(1) 状态更新；空间复杂度：O(|Sigma|) = O(1)，仅使用长度为 26 的数组与若干变量。
// ============================================================================
// clang-format on

class Solution {
    public int distinctSubseqII(String s) {
        final int mod = (int) 1e9 + 7;
        int[] f = new int[26];
        int ans = 0;
        for (int i = 0; i < s.length(); ++i) {
            int j = s.charAt(i) - 'a';
            // 计算本次更新的净增量 (ans + 1 - f[j]) mod，加 mod 避免负数
            int add = (ans + 1 + mod - f[j]) % mod;
            // O(1) 同步更新全局答案 ans 与 f[j]
            ans = (ans + add) % mod;
            f[j] = (f[j] + add) % mod;
        }
        return ans;
    }
}
