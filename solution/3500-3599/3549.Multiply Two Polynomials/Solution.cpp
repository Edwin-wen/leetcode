// clang-format off
// ============================================================================
// 3549. 两个多项式相乘 - 方法一：FFT
// 【题目描述】
// 给定两个整数数组 poly1 和 poly2，其中每个数组中下标 i 的元素表示多项式中 x^i 的系数。
//
// 设 A(x) 和 B(x) 分别是 poly1 和 poly2 表示的多项式。
//
// 返回一个长度为 (poly1.length + poly2.length - 1) 的整数数组 result 表示乘积多项式 R(x) = A(x) * B(x) 的系数，其中 result[i] 表示 R(x) 中 x^i 的系数。
//
// 示例 1：
//
// 输入：poly1 = [3,2,5], poly2 = [1,4]
//
// 输出：[3,14,13,20]
//
// 解释：
//
// - A(x) = 3 + 2x + 5x^2 且 B(x) = 1 + 4x
//
// - R(x) = (3 + 2x + 5x^2) * (1 + 4x)
//
// - R(x) = 3 * 1 + (3 * 4 + 2 * 1)x + (2 * 4 + 5 * 1)x^2 + (5 * 4)x^3
//
// - R(x) = 3 + 14x + 13x^2 + 20x^3
//
// - 因此，result = [3, 14, 13, 20]。
//
// 示例 2：
//
// 输入：poly1 = [1,0,-2], poly2 = [-1]
//
// 输出：[-1,0,2]
//
// 解释：
//
// - A(x) = 1 + 0x - 2x^2 且 B(x) = -1
//
// - R(x) = (1 + 0x - 2x^2) * (-1)
//
// - R(x) = -1 + 0x + 2x^2
//
// - 因此，result = [-1, 0, 2]。
//
// 示例 3：
//
// 输入：poly1 = [1,5,-3], poly2 = [-4,2,0]
//
// 输出：[-4,-18,22,-6,0]
//
// 解释：
//
// - A(x) = 1 + 5x - 3x^2 且 B(x) = -4 + 2x + 0x^2
//
// - R(x) = (1 + 5x - 3x^2) * (-4 + 2x + 0x^2)
//
// - R(x) = 1 * -4 + (1 * 2 + 5 * -4)x + (5 * 2 + -3 * -4)x^2 + (-3 * 2)x^3 + 0x^4
//
// - R(x) = -4 -18x + 22x^2 -6x^3 + 0x^4
//
// - 因此，result = [-4, -18, 22, -6, 0]。
//
// 提示：
//
// - 1 <= poly1.length, poly2.length <= 5 * 10^4
//
// - -10^3 <= poly1[i], poly2[i] <= 10^3
//
// - poly1 与 poly2 至少包含一个非零系数。
//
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
