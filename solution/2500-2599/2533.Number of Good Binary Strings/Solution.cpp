// clang-format off
// ============================================================================
// 2533. 好二进制字符串的数量 - 方法一：动态规划
// 【题目描述】
// 给你四个整数 minLength、maxLength、oneGroup 和 zeroGroup 。
//
// 好 二进制字符串满足下述条件：
//
// - 字符串的长度在 [minLength, maxLength] 之间。
//
// - 每块连续 1 的个数是 oneGroup 的整数倍
//
// - 例如在二进制字符串 00110111100 中，每块连续 1 的个数分别是[2,4] 。
//
// - 每块连续 0 的个数是 zeroGroup 的整数倍
//
// - 例如在二进制字符串 00110111100 中，每块连续 0 的个数分别是 [2,1,2] 。
//
// 请返回 好 二进制字符串的个数。答案可能很大，请返回对 10^9 + 7 取余 后的结果。
//
// 注意：0 可以被认为是所有数字的倍数。
//
// 示例 1：
//
// 输入：minLength = 2, maxLength = 3, oneGroup = 1, zeroGroup = 2
// 输出：5
// 解释：在本示例中有 5 个好二进制字符串: "00", "11", "001", "100", 和 "111" 。
// 可以证明只有 5 个好二进制字符串满足所有的条件。
//
// 示例 2：
//
// 输入：minLength = 4, maxLength = 4, oneGroup = 4, zeroGroup = 3
// 输出：1
// 解释：在本示例中有 1 个好二进制字符串: "1111" 。
// 可以证明只有 1 个好字符串满足所有的条件。
//
// 提示：
//
// - 1 <= minLength <= maxLength <= 10^5
//
// - 1 <= oneGroup, zeroGroup <= maxLength
//
// 【算法思路】
// 好二进制字符串等价于由长度为 oneGroup 的全 「1」 块和长度为 zeroGroup 的全 「0」 块任意拼接而成，且总长度落在 [minLength, maxLength]。
// 定义 f[i] 表示长度为 i 的好二进制字符串个数，初始 f[0] = 1。状态转移为：末尾追加一块全 1（若 i >= oneGroup，加上 f[i - oneGroup]）或追加一块全 0（若 i >= zeroGroup，加上 f[i - zeroGroup]）。最终答案为 sum(f[minLength..maxLength]) mod (10^9 + 7)。
// 【图示推演】
// 以 minLength=2, maxLength=3, oneGroup=1, zeroGroup=2 为例：
//   f[0] = 1
//   f[1] = f[0] = 1          (「1」)
//   f[2] = f[1] + f[0] = 2   (「11」, 「00」)
//   f[3] = f[2] + f[1] = 3   (「111」, 「001」, 「100」)
//   累加 f[2] + f[3] = 2 + 3 = 5。
// 【复杂度分析】
// 时间复杂度：O(maxLength)；空间复杂度：O(maxLength)。
// ============================================================================
// clang-format on

class Solution {
public:
    int goodBinaryStrings(int minLength, int maxLength, int oneGroup, int zeroGroup) {
        const int mod = 1e9 + 7;
        int f[maxLength + 1];
        memset(f, 0, sizeof f);
        // 空串方案数为 1，作为递推边界
        f[0] = 1;
        for (int i = 1; i <= maxLength; ++i) {
            if (i - oneGroup >= 0) {
                // 末尾拼接一段长度为 oneGroup 的全 1 块
                f[i] = (f[i] + f[i - oneGroup]) % mod;
            }
            if (i - zeroGroup >= 0) {
                // 末尾拼接一段长度为 zeroGroup 的全 0 块
                f[i] = (f[i] + f[i - zeroGroup]) % mod;
            }
        }
        int ans = 0;
        for (int i = minLength; i <= maxLength; ++i) {
            // 累加长度在 [minLength, maxLength] 内的所有好串数量
            ans = (ans + f[i]) % mod;
        }
        return ans;
    }
};