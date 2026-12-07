// clang-format off
// ============================================================================
// 3549. 两个多项式相乘 - 方法一：FFT
// 【算法思路】
// 两个多项式相乘等价于系数序列的离散卷积。使用迭代快速傅里叶变换（FFT）将时间复杂度从 O(n^2) 降至 O(n log n)。
// 先将结果长度 m = |poly1| + |poly2| - 1 向上补齐为 2 的幂 n；对两个多项式系数序列分别执行正 FFT 转换到点值表示。
// 在频域逐点相乘后执行逆 FFT（invert = true，最后除以 n），将结果复数的实部四舍五入取整即得乘积多项式系数。
// 【图示推演】
// 以 poly1 = [3, 2, 5], poly2 = [1, 4] 为例：
// 1. 结果长度 m = 3 + 2 - 1 = 4，补齐 2 的幂 n = 4
// 2. 正 FFT：fa = FFT([3, 2, 5, 0]), fb = FFT([1, 4, 0, 0])
// 3. 频域点乘：fa[i] *= fb[i] (0 <= i < 4)
// 4. 逆 FFT 并取实部四舍五入 -> [3, 14, 13, 20]
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为不小于 |poly1| + |poly2| - 1 的最小 2 的幂。
// 空间复杂度：O(n)，用于存储长度为 n 的复数数组。
// ============================================================================
// clang-format on

class Solution {
    using cd = complex<double>;

    void fft(vector<cd>& a, bool invert) {
        int n = a.size();
        // 位逆序置换（蝴蝶操作前重排数组下标）
        for (int i = 1, j = 0; i < n; ++i) {
            int bit = n >> 1;
            for (; j & bit; bit >>= 1) j ^= bit;
            j ^= bit;
            if (i < j) swap(a[i], a[j]);
        }
        // 自底向上按子问题长度 len 迭代执行蝴蝶变换
        for (int len = 2; len <= n; len <<= 1) {
            double ang = 2 * M_PI / len * (invert ? -1 : 1);
            cd wlen(cos(ang), sin(ang));
            for (int i = 0; i < n; i += len) {
                cd w(1, 0);
                int half = len >> 1;
                for (int j = 0; j < half; ++j) {
                    cd u = a[i + j];
                    cd v = a[i + j + half] * w;
                    a[i + j] = u + v;
                    a[i + j + half] = u - v;
                    w *= wlen;
                }
            }
        }
        if (invert)
            for (cd& x : a) x /= n;
    }

public:
    vector<long long> multiply(vector<int>& poly1, vector<int>& poly2) {
        if (poly1.empty() || poly2.empty()) return {};
        int m = poly1.size() + poly2.size() - 1;
        int n = 1;
        // 将卷积长度向上补齐为 2 的幂
        while (n < m) n <<= 1;

        vector<cd> fa(n), fb(n);
        for (int i = 0; i < n; ++i) {
            fa[i] = i < poly1.size() ? cd(poly1[i], 0) : cd(0, 0);
            fb[i] = i < poly2.size() ? cd(poly2[i], 0) : cd(0, 0);
        }

        fft(fa, false);
        fft(fb, false);
        // 频域逐点相乘后执行逆 FFT，实部四舍五入得整数系数
        for (int i = 0; i < n; ++i) fa[i] *= fb[i];
        fft(fa, true);

        vector<long long> res(m);
        for (int i = 0; i < m; ++i) res[i] = llround(fa[i].real());
        return res;
    }
};
