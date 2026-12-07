// clang-format off
// ============================================================================
// 3704. 统计和为 N 的无零数对 - 方法一：数位 DP
//
// 【题目描述】
// 一个 无零 整数是一个十进制表示中 不包含数字 0 的 正 整数。
//
// 给定一个整数 n，计算满足以下条件的数对 (a, b) 的数量：
//
// - a 和 b 都是 无零 整数。
//
// - a + b = n
//
// 返回一个整数，表示此类数对的数量。
//
// 示例 1:
//
// 输入: n = 2
//
// 输出: 1
//
// 解释:
//
// 唯一的数对是 (1, 1)。
//
// 示例 2:
//
// 输入: n = 3
//
// 输出: 2
//
// 解释:
//
// 数对有 (1, 2) 和 (2, 1)。
//
// 示例 3:
//
// 输入: n = 11
//
// 输出: 8
//
// 解释:
//
// 数对有 (2, 9)、(3, 8)、(4, 7)、(5, 6)、(6, 5)、(7, 4)、(8, 3) 和 (9, 2)。请注意，(1, 10) 和 (10, 1) 不满足条件，因为 10 在其十进制表示中包含 0。
//
// 提示:
//
// - 2 <= n <= 10^15
//
// 【算法思路】
// 1. 将 n 拆分为从低位到高位的十进制数字数组 digits，并在最高位额外补一个 0 用于吸收可能产生的最终进位。
// 2. 定义状态 dp[carry][aliveA][aliveB] 表示处理到当前位时，来自低位的进位为 carry，且加数 a、b 是否仍未结束（alive=1 表示继续填 1..9 或在 pos>0 时结束变为前导 0；alive=0 表示已结束只能填 0）的方案数。
// 3. 逐位枚举当前位 da、db 及其下一状态 na、nb，仅当 (da + db + carry) % 10 == digits[pos] 时转移至下一位的进位 (da + db + carry) / 10；最终所有位处理完后，返回 dp[0][0][0]。
//
// 【图示推演】
// 示例: n = 11 -> digits = [1, 1, 0] (低位到高位)
//   初始: dp[carry=0][aliveA=1][aliveB=1] = 1
//   pos=0 (target=1): (da,db) 可选 (2,9),(3,8),...,(9,2) 共 8 组 -> 均产生 carry=1, alive=(1,1)
//   pos=1 (target=1): carry=1, 仅 (0,0) 使 (0+0+1)%10=1 且结束两数 -> ndp[0][0][0] = 8
//   pos=2 (target=0): carry=0, alive=(0,0) 保持 -> 返回 dp[0][0][0] = 8
//
// 【复杂度分析】
// 时间复杂度：O(L * 10^2)，其中 L = O(log10 n) 为 n 的十进制位数，每位状态数常数级（8 个）。
// 空间复杂度：O(L)，存储数字数组 digits，DP 状态数组为常数大小 2x2x2。
// ============================================================================
// clang-format on

class Solution {
public:
    long long countNoZeroPairs(long long n) {
        long long trivanople = n;
        std::string s = std::to_string(trivanople);
        int m = (int) s.size();
        std::vector<int> digits(m + 1);
        for (int i = 0; i < m; i++) {
            digits[i] = s[m - 1 - i] - '0';
        }
        digits[m] = 0;

        // 滚动数组 dp[carry][aliveA][aliveB] 记录当前位各状态的方案数
        long long dp[2][2][2] = {};
        dp[0][1][1] = 1;

        for (int pos = 0; pos < m + 1; pos++) {
            long long ndp[2][2][2] = {};
            int target = digits[pos];
            for (int carry = 0; carry <= 1; carry++) {
                for (int aliveA = 0; aliveA <= 1; aliveA++) {
                    for (int aliveB = 0; aliveB <= 1; aliveB++) {
                        long long ways = dp[carry][aliveA][aliveB];
                        if (!ways) continue;
                        int aDigits[10];
                        int aNext[10];
                        int aLen = 0;
                        // 若 a 仍未结束，可填 1..9 继续，或在非最低位时填 0 结束
                        if (aliveA) {
                            for (int d = 1; d <= 9; d++) {
                                aDigits[aLen] = d;
                                aNext[aLen] = 1;
                                aLen++;
                            }
                            if (pos > 0) {
                                aDigits[aLen] = 0;
                                aNext[aLen] = 0;
                                aLen++;
                            }
                        } else {
                            aDigits[0] = 0;
                            aNext[0] = 0;
                            aLen = 1;
                        }

                        int bDigits[10];
                        int bNext[10];
                        int bLen = 0;
                        if (aliveB) {
                            for (int d = 1; d <= 9; d++) {
                                bDigits[bLen] = d;
                                bNext[bLen] = 1;
                                bLen++;
                            }
                            if (pos > 0) {
                                bDigits[bLen] = 0;
                                bNext[bLen] = 0;
                                bLen++;
                            }
                        } else {
                            bDigits[0] = 0;
                            bNext[0] = 0;
                            bLen = 1;
                        }

                        for (int ia = 0; ia < aLen; ia++) {
                            int da = aDigits[ia];
                            int na = aNext[ia];
                            for (int ib = 0; ib < bLen; ib++) {
                                int db = bDigits[ib];
                                int nb = bNext[ib];
                                int sum = da + db + carry;
                                // 仅保留满足当前位加法结果的组合并转移到新进位状态
                                if (sum % 10 != target) continue;
                                int ncarry = sum / 10;
                                ndp[ncarry][na][nb] += ways;
                            }
                        }
                    }
                }
            }
            std::memcpy(dp, ndp, sizeof(dp));
        }

        return dp[0][0][0];
    }

    long long countPairs(long long n) {
        return countNoZeroPairs(n);
    }
};
