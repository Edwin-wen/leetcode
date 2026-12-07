// clang-format off
// ============================================================================
// 4060. 统计偶好数 - 方法一：数位 DP
// 【算法思路】
// 令 F(x) 表示 [0, x] 中偶好数的个数，答案转化为 F(r) - F(l - 1)。将 x 转为十进制字符串后，从高位到低位进行记忆化搜索 dfs(pos, st, lim)，其中 st 为已填入偶数数字个数模 2，lim 表示是否受上界约束。
// 由于 0..9 中奇偶数字各 5 个，自由位上两种奇偶方案数对称，对位数不足的数补前导零后在 [0, 10^(d-1)-1] 上与真实写法的偶好数数量恰好一致，因此无需额外维护前导零状态。
// 【图示推演】
// 示例: l = 18, r = 22 -> 计算 calc(22) - calc(17)
// dfs(pos, st, lim): 填入偶数 i 时 st 翻转 (st + (i&1^1)) % 2，填入奇数时 st 不变
// 区间 [18, 22] 逐个核对偶数数字个数:
// 18(1个偶,奇) | 19(0个偶,偶->计入) | 20(2个偶,偶->计入) | 21(1个偶,奇) | 22(2个偶,偶->计入)
// 合计 3 个偶好数 -> calc(22) - calc(17) = 3
// 【复杂度分析】
// 时间复杂度：O(log r * 10)，空间复杂度：O(log r)。
// ============================================================================
// clang-format on

class Solution {
    string s;
    long long f[20][2][2];

    // 数位 DP 记忆化搜索：pos 为当前位，st 为偶数数字个数奇偶性，lim 为上界约束
    long long dfs(int pos, int st, bool lim) {
        if (pos >= s.size()) {
            return st ^ 1;
        }
        if (f[pos][st][lim] != -1) {
            return f[pos][st][lim];
        }
        // 根据是否贴合上界确定当前数位可填的最大数字 up
        int up = lim ? s[pos] - '0' : 9;
        long long res = 0;
        for (int i = 0; i <= up; ++i) {
            // 枚举当前位数字 i，若 i 为偶数则翻转奇偶状态 st
            res += dfs(pos + 1, (st + (i & 1 ^ 1)) % 2, lim && i == up);
        }
        return f[pos][st][lim] = res;
    }

    long long calc(long long x) {
        s = to_string(x);
        memset(f, -1, sizeof(f));
        return dfs(0, 0, true);
    }

public:
    long long countEvenlyGoodIntegers(long long l, long long r) {
        // 利用前缀差分求闭区间 [l, r] 内的偶好数个数
        return calc(r) - calc(l - 1);
    }
};