// clang-format off
// ============================================================================
// 3791. 给定范围内平衡整数的数目 - 方法一：数位 DP
// 【算法思路】
// 平衡整数至少有两位且奇偶位数字和相等，因此最小的平衡整数为 11；若 high < 11 直接返回 0，否则将 low 提升至 max(low, 11)。
// 采用前缀相减 calc(high) - calc(low - 1) 求解，其中 calc(x) 用记忆化数位 DP dfs(pos, diff, lim) 统计 [0, x] 内奇偶位数字和之差 diff == 0 的数字个数。
// 由于前导零不会改变奇偶位数字和之差（0 贡献为 0），且 low - 1 >= 10 已自动将 0（唯一的一位 diff==0 的数）在 b - a 中抵消，因此无需额外维护前导零状态。
// 【图示推演】
// 以 low = 120, high = 129 为例：
// 计算 calc(129) 与 calc(119) 之差：
// pos=0(偶索引, +): 选 1 -> diff = +1
// pos=1(奇索引, -): 选 2 -> diff = 1 - 2 = -1
// pos=2(偶索引, +): 选 1 -> diff = -1 + 1 = 0（平衡数 121）
// 在 [120, 129] 内仅有 121 满足 diff == 0 -> 返回 1
// 【复杂度分析】
// 时间复杂度：O(D^2 * log^2 M)，其中 M = high，D = 10，状态数约为位数乘以差值范围。
// 空间复杂度：O(D * log^2 M)，用于记忆化数组存储状态。
// ============================================================================
// clang-format on

class Solution {
public:
    string num;
    long long f[20][181];
    static constexpr int base = 90;

    // 数位 DP：pos 为当前位，diff 为奇偶位数字和差值，lim 为是否受上界约束
    long long dfs(int pos, int diff, bool lim) {
        if (pos >= (int) num.size()) {
            return diff == 0 ? 1LL : 0LL;
        }
        if (!lim && f[pos][diff + base] != -1) {
            return f[pos][diff + base];
        }
        int up = lim ? num[pos] - '0' : 9;
        long long res = 0;
        for (int i = 0; i <= up; ++i) {
            // 偶数下标加当前数字、奇数下标减当前数字，递归下一位
            res += dfs(pos + 1, diff + i * (pos % 2 == 0 ? 1 : -1), lim && i == up);
        }
        if (!lim) {
            f[pos][diff + base] = res;
        }
        return res;
    }

    long long countBalanced(long long low, long long high) {
        if (high < 11) {
            return 0;
        }
        low = max(low, 11LL);

        // 利用前缀差分 calc(high) - calc(low - 1) 计算区间答案
        num = to_string(low - 1);
        memset(f, -1, sizeof(f));
        long long a = dfs(0, 0, true);

        num = to_string(high);
        memset(f, -1, sizeof(f));
        long long b = dfs(0, 0, true);

        return b - a;
    }
};
