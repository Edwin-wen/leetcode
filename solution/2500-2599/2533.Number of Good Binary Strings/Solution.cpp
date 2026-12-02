// clang-format off
// ============================================================================
// 2533. 好二进制字符串的数量 - 方法一：动态规划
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