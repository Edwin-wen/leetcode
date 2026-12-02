// clang-format off
// ============================================================================
// 2151. 基于陈述统计最多好人数 - 方法一：二进制枚举
//
// 【算法思路】
// 由于 n <= 15，可用长度 n 的二进制掩码 mask 枚举所有可能的好人集合，第 i 位为 1 表示玩家 i 是好人，为 0 表示坏人。
// 好人只说真话而坏人陈述任意，因此对每个 mask 只需校验所有好人 i 对他人 j 的非 2 陈述是否与 mask 的第 j 位一致；若无矛盾则统计 mask 中好人数并更新最大值。
//
// 【图示推演】
// 以 statements = [[2,1,2],[1,2,2],[2,0,2]] (n=3) 为例：
//   mask=011(2进制, 0和1为好人, 2为坏人)：
//     i=0(好人): s[0][1]=1 == bit1(1) ✓
//     i=1(好人): s[1][0]=1 == bit0(1) ✓
//     i=2(坏人): 陈述可真可假，忽略校验 -> 合法，好人数=2
//   mask=111(全为好人)：i=2 称 s[2][1]=0 != bit1(1) -> 矛盾，返回 0
//   枚举 1..7 得最大合法好人数为 2
//
// 【复杂度分析】
// - 时间复杂度：O(2^n * n^2)，共枚举 2^n 种状态，每种状态最多校验 n^2 条陈述。
// - 空间复杂度：O(1)，仅使用常数级辅助变量。
// ============================================================================
// clang-format on

class Solution {
public:
    int maximumGood(vector<vector<int>>& statements) {
        int ans = 0;
        // 枚举所有非空好人集合掩码，取合法方案的最大好人数
        for (int mask = 1; mask < 1 << statements.size(); ++mask) ans = max(ans, check(mask, statements));
        return ans;
    }

    int check(int mask, vector<vector<int>>& statements) {
        int cnt = 0;
        int n = statements.size();
        for (int i = 0; i < n; ++i) {
            // 仅校验当前掩码中假设为好人的玩家 i 的陈述
            if ((mask >> i) & 1) {
                for (int j = 0; j < n; ++j) {
                    int v = statements[i][j];
                    // 若好人 i 对 j 的有效陈述与掩码中 j 的身份矛盾，则该方案非法
                    if (v < 2 && ((mask >> j) & 1) != v) return 0;
                }
                ++cnt;
            }
        }
        return cnt;
    }
};