// clang-format off
// ============================================================================
// 2954. 统计感冒序列的数目 - 方法一：组合数学 + 乘法逆元 + 快速幂
//
// 【算法思路】
// 初始已感冒的位置将未感冒的小朋友划分为若干连续区间，长度记为 nums[0..m]，未感冒总人数 s = sum(nums)。
// 各区间之间交错感染的顺序数为多重集排列数 s! / prod(nums[i]!)，借助预处理的阶乘与费马小定理乘法逆元求解。
// 对于两端的区间（首尾），只能从内侧单向推进（1 种方案）；对于中间长度为 x 的区间，前 x - 1 步均可选择左端或右端，共 2^(x - 1) 种方案，乘入答案即可。
//
// 【图示推演】
// 以 n = 5, sick = [0, 4] 为例：
//   区间划分：左端 0 人，中间 [1, 2, 3] 共 3 人，右端 0 人 -> nums = [0, 3, 0], s = 3
//   多重集排列：3! / 3! = 1
//   中间区间内部方案：长度 x = 3 -> 2^(3 - 1) = 4 种 ([1,2,3], [1,3,2], [3,1,2], [3,2,1])
//   最终答案：1 * 4 = 4
//
// 【复杂度分析】
// 时间复杂度：O(m log MOD)，预处理阶乘 O(MX)，每次查询对 m + 1 个区间做快速幂求逆元与 2 的幂。
// 空间复杂度：O(MX + m)，存储阶乘表与区间长度数组。
// ============================================================================
// clang-format on

const int MX = 1e5;
const int MOD = 1e9 + 7;
int fac[MX + 1];

auto init = [] {
    fac[0] = 1;
    for (int i = 1; i <= MX; ++i) {
        // 预处理 0~MX 的阶乘取模表
        fac[i] = 1LL * fac[i - 1] * i % MOD;
    }
    return 0;
}();

int qpow(long long a, long long n) {
    long long ans = 1;
    for (; n > 0; n >>= 1) {
        if (n & 1) {
            ans = (ans * a) % MOD;
        }
        a = (a * a) % MOD;
    }
    return ans;
}

class Solution {
public:
    int numberOfSequence(int n, vector<int>& sick) {
        int m = sick.size();
        vector<int> nums(m + 1);

        nums[0] = sick[0];
        nums[m] = n - sick[m - 1] - 1;
        for (int i = 1; i < m; i++) {
            // 计算相邻已感冒位置之间的未感冒连续段长度
            nums[i] = sick[i] - sick[i - 1] - 1;
        }

        int s = accumulate(nums.begin(), nums.end(), 0);
        long long ans = fac[s];
        for (int x : nums) {
            if (x > 0) {
                // 利用费马小定理求 fac[x] 的乘法逆元，计算多重集排列数
                ans = ans * qpow(fac[x], MOD - 2) % MOD;
            }
        }
        for (int i = 1; i < nums.size() - 1; ++i) {
            if (nums[i] > 1) {
                // 中间段每次可从左右任选一端感染，贡献 2^(x - 1) 种内部顺序
                ans = ans * qpow(2, nums[i] - 1) % MOD;
            }
        }
        return ans;
    }
};