// clang-format off
// ============================================================================
// 3539. 魔法序列的数组乘积之和 - 方法一：组合数学 + 记忆化搜索
// 【题目描述】
// 给你两个整数 m 和 k，和一个整数数组 nums。
//
// 一个整数序列 seq 如果满足以下条件，被称为 魔法 序列：
//
// - seq 的序列长度为 m。
//
// - 0 <= seq[i] < nums.length
//
// - 2^seq[0] + 2^seq[1] + ... + 2^seq[m - 1] 的 二进制形式 有 k 个 置位。
//
// 这个序列的 数组乘积 定义为 prod(seq) = (nums[seq[0]] * nums[seq[1]] * ... * nums[seq[m - 1]])。
//
// 返回所有有效 魔法 序列的 数组乘积 的 总和 。
//
// 由于答案可能很大，返回结果对 10^9 + 7 取模。
//
// 置位 是指一个数字的二进制表示中值为 1 的位。
//
// 示例 1:
//
// 输入: m = 5, k = 5, nums = [1,10,100,10000,1000000]
//
// 输出: 991600007
//
// 解释:
//
// 所有 [0, 1, 2, 3, 4] 的排列都是魔法序列，每个序列的数组乘积是 10^13。
//
// 示例 2:
//
// 输入: m = 2, k = 2, nums = [5,4,3,2,1]
//
// 输出: 170
//
// 解释:
//
// 魔法序列有 [0, 1]，[0, 2]，[0, 3]，[0, 4]，[1, 0]，[1, 2]，[1, 3]，[1, 4]，[2, 0]，[2, 1]，[2, 3]，[2, 4]，[3, 0]，[3, 1]，[3, 2]，[3, 4]，[4, 0]，[4, 1]，[4, 2] 和 [4, 3]。
//
// 示例 3:
//
// 输入: m = 1, k = 1, nums = [28]
//
// 输出: 28
//
// 解释:
//
// 唯一的魔法序列是 [0]。
//
// 提示:
//
// - 1 <= k <= m <= 30
//
// - 1 <= nums.length <= 50
//
// - 1 <= nums[i] <= 10^8
//
// 【算法思路】
// 序列长度为 m，按 nums 的下标 i 从低位到高位依次决定下标 i 在序列中出现的次数 t (0 <= t <= j)。
// 定义 dfs(i, j, k, st) 表示当前处理到 nums[i]、还需分配 j 个序列位置、还需 k 个二进制置位、来自低位的进位为 st 时的乘积总和。
// 若下标 i 出现 t 次，从剩余 j 个位置中选 t 个的方案数为 C(j, t)，乘积贡献为 nums[i]^t；当前二进制位总和为 nt = t + st，产生置位 nt & 1，向下一位进位 nt >> 1。预处理阶乘与逆元以 O(1) 计算组合数。
// 【图示推演】
// 以 m = 2, k = 1, nums = [2, 3] 为例，调用 dfs(0, 2, 1, 0)：
// 1. i=0 选 t=2 次：C(2,2)*2^2 = 4，nt = 2+0 = 2 -> 当前位 0，进位 st=1，进入 dfs(1, 0, 1, 1)
// 2. i=1 选 t=0 次：nt = 0+1 = 1 -> 当前位 1，剩余 k=0，进位 st=0，进入 dfs(2, 0, 0, 0) 返回 1
// 3. 该分支贡献 4 * 1 = 4（对应序列 [0, 0]，2^0+2^0=2 有 1 个置位）
// 【复杂度分析】
// 时间复杂度：O(n * m^3 * k)，状态数 O(n * m^2 * k)，每个状态枚举 t 需要 O(m)。
// 空间复杂度：O(n * m^2 * k)，四维记忆化数组占用空间。
// ============================================================================
// clang-format on

const int N = 31;
const long long MOD = 1'000'000'007;

long long f[N], g[N];

long long qpow(long long a, long long k) {
    long long res = 1;
    while (k) {
        if (k & 1) res = res * a % MOD;
        a = a * a % MOD;
        k >>= 1;
    }
    return res;
}

// 预处理阶乘数组 f 与阶乘逆元数组 g，用于 O(1) 计算组合数
int init = []() {
    f[0] = g[0] = 1;
    for (int i = 1; i < N; ++i) {
        f[i] = f[i - 1] * i % MOD;
        g[i] = qpow(f[i], MOD - 2);
    }
    return 0;
}();

long long comb(int m, int n) {
    return f[m] * g[n] % MOD * g[m - n] % MOD;
}

class Solution {
    vector<vector<vector<vector<long long>>>> dp;

    long long dfs(int i, int j, int k, int st) {
        if (k < 0 || (i == nums.size() && j > 0)) {
            return 0;
        }
        // 所有元素处理完毕，统计剩余进位 st 中的 1 的个数并检验是否恰好满足 k
        if (i == nums.size()) {
            while (st > 0) {
                k -= (st & 1);
                st >>= 1;
            }
            return k == 0 ? 1 : 0;
        }

        long long& res = dp[i][j][k][st];
        if (res != -1) {
            return res;
        }

        res = 0;
        for (int t = 0; t <= j; ++t) {
            // nt 为当前位出现次数 t 加上低位进位 st，最低位贡献置位，高位继续进位
            int nt = t + st;
            int nk = k - (nt & 1);
            long long p = qpow(nums[i], t);
            // 累加组合数 C(j, t) * nums[i]^t 与子问题贡献
            long long tmp = comb(j, t) * p % MOD * dfs(i + 1, j - t, nk, nt >> 1) % MOD;
            res = (res + tmp) % MOD;
        }
        return res;
    }

public:
    int magicalSum(int m, int k, vector<int>& nums) {
        int n = nums.size();
        this->nums = nums;
        dp.assign(n + 1, vector<vector<vector<long long>>>(m + 1, vector<vector<long long>>(k + 1, vector<long long>(N, -1))));
        return dfs(0, m, k, 0);
    }

private:
    vector<int> nums;
};
