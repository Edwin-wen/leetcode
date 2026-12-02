// clang-format off
// ============================================================================
// 1622. 奇妙序列 - 方法二：全局仿射变换 + 乘法逆元
// 【算法思路】
// 每次 addAll 和 multAll 均作用于当前所有已有元素，因此可以用全局线性变换 f(x) = (a * x + b) % MOD 统一表示后续所有操作，初始 a = 1, b = 0。
// 数组中存储逆变换后的原始值 x：append(val) 时存入 x = (val - b) * a^(-1) % MOD（由费马小定理 a^(-1) ≡ a^(MOD-2)），addAll(inc) 令 b += inc，multAll(m) 令 a *= m 且 b *= m，getIndex(idx) 直接返回 (a * nums[idx] + b) % MOD。
// 【图示推演】
// 以 append(2) -> addAll(3) -> multAll(2) -> getIndex(0) 为例：
// 初始 a=1, b=0；append(2): x = (2-0)*1 = 2 -> nums=[2]
// addAll(3): b = 3；multAll(2): a = 2, b = 6
// getIndex(0): (2 * 2 + 6) % MOD = 10
// 【复杂度分析】
// 时间复杂度：append 为 O(log MOD)（快速幂求逆元），addAll / multAll / getIndex 均为 O(1)。
// 空间复杂度：O(n)，存储逆变换后的序列 nums。
// ============================================================================
// clang-format on

class Fancy {
public:
    void append(int val) {
        // 对新值做逆仿射变换 (val - b) * a^(-1)，抵消此前已累积的全局操作
        long long x = (val - b + mod) % mod * qpow(a, mod - 2) % mod;
        nums.push_back(x);
    }

    void addAll(int inc) {
        b = (b + inc) % mod;
    }

    void multAll(int m) {
        // 全局乘法同时作用于系数 a 与偏移量 b
        a = a * m % mod;
        b = b * m % mod;
    }

    int getIndex(int idx) {
        if (idx >= nums.size()) {
            return -1;
        }
        // 查询时直接套用当前全局仿射变换 a * nums[idx] + b
        return (a * nums[idx] + b) % mod;
    }

private:
    const int mod = 1e9 + 7;
    vector<long long> nums;
    long long a = 1, b = 0;

    long long qpow(long long x, int n) {
        long long res = 1;
        while (n) {
            if (n & 1) {
                res = res * x % mod;
            }
            x = x * x % mod;
            n >>= 1;
        }
        return res;
    }
};
