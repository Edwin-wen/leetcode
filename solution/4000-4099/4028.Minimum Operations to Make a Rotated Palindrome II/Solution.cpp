// clang-format off
// ============================================================================
// 4028. 得到旋转回文字符串的最少操作次数 II - 方法一：FFT
// 【题目描述】
// 给你一个由小写英文字母组成的字符串 s 。
//
// 你可以按任意顺序执行以下操作任意次（包括零次）：
//
// - 递增：选择任意一个下标 i 并将 s[i] 替换为下一个小写英文字母。'z' 之后的字母是 'a' 。
//
// - 左旋：将字符串的第一个字符移动到末尾。
//
// 返回使 s 成为 回文串 所需的 最少 操作次数。
//
// 示例 1：
//
// 输入： s = "abc"
//
// 输出： 2
//
// 解释：
//
// 一种最优方案：
//
// - 左旋字符串："abc" -> "bca" 。
//
// - 递增 'a' 为 'b'："bca" -> "bcb" 。
//
// - "bcb" 是一个回文串。因此，答案是 2 。
//
// 示例 2：
//
// 输入： s = "yb"
//
// 输出： 3
//
// 解释：
//
// - 将第一个字符递增三次："yb" -> "zb" -> "ab" -> "bb" 。
//
// - "bb" 是一个回文串。因此，答案是 3 。
//
// 提示：
//
// - 2 <= s.length <= 5 * 10^4
//
// - s 仅由小写英文字母组成。
//
// 【算法思路】
// 左旋 k 次后，回文配对 (i, n-1-i) 在原串中的下标之和模 n 恒等于 c = (2k + n - 1) % n，一对字母的递增代价为环上较短弧长 min(d, 26-d)。
// 将代价函数在 Z/26Z 上做离散傅里叶变换展开：对每个频率 t，把字符映射为相位 e^(2*pi*i*t*x/26)，通过 FFT 圆周卷积一次性求出所有下标和 c 对应的配对总代价。
// 利用代价函数的偶对称性仅需计算 t = 0..13 共 14 个频率，卷积结果除以 52（每对计两次且含 DFT 因子 26）后四舍五入，再枚举 k 取 k + d 的最小值。
// 【图示推演】
// 示例 s = 「abc」(n=3)：
//   k=0 -> c = (0+2)%3 = 2，原串配对 (0,2)='a','c' -> 弧长 2，总代价 0+2 = 2
//   k=1 -> c = (2+2)%3 = 1，原串配对 (0,1)='a','b' -> 弧长 1，总代价 1+1 = 2
//   k=2 -> c = (4+2)%3 = 0，原串配对 (1,2)='b','c' -> 弧长 1，总代价 2+1 = 3
//   FFT 一次性算出所有 c 的配对总弧长 dp[c]/52，取 min(k + d) = 2
// 【复杂度分析】
// 时间复杂度：O(n log n)，固定 14 个频率，每次执行长度为 2^k (>= 2n) 的 FFT。
// 空间复杂度：O(n)，用于存储 FFT 复数数组与代价数组 dp。
// ============================================================================
// clang-format on

class Solution {
    using cd = complex<double>;
    const double PI = acos(-1);

    void fft(vector<cd>& a, bool inv) {
        int n = a.size();

        // 位逆序置换，为迭代版 Cooley-Tukey FFT 做准备
        for (int i = 1, j = 0; i < n; i++) {
            int bit = n >> 1;

            while (j & bit) {
                j ^= bit;
                bit >>= 1;
            }

            j ^= bit;

            if (i < j) {
                swap(a[i], a[j]);
            }
        }

        for (int len = 2; len <= n; len <<= 1) {
            double ang = 2.0 * PI / len * (inv ? -1 : 1);
            cd wlen(cos(ang), sin(ang));

            for (int i = 0; i < n; i += len) {
                cd w(1);

                for (int j = 0; j < len / 2; j++) {
                    cd u = a[i + j];
                    cd v = a[i + j + len / 2] * w;

                    a[i + j] = u + v;
                    a[i + j + len / 2] = u - v;

                    w *= wlen;
                }
            }
        }

        if (inv) {
            for (auto& x : a) {
                x /= n;
            }
        }
    }

public:
    int minOperations(string s) {
        int n = s.size();

        int size = 1;
        while (size < 2 * n) {
            size <<= 1;
        }

        vector<int> nums(n);
        for (int i = 0; i < n; i++) {
            nums[i] = s[i] - 'a';
        }

        vector<double> cost(26);

        // 预计算环上较短弧长代价函数在 Z/26Z 上的 DFT 系数 cost[t]
        for (int t = 0; t < 26; t++) {
            for (int z = 0; z < 26; z++) {
                int d = min(z, 26 - z);

                cost[t] += d * cos(-2.0 * PI * t * z / 26);
            }
        }

        vector<double> dp(n);

        vector<cd> a(size);
        vector<cd> b(size);

        // 利用共轭对称性仅枚举频率 t = 0..13，通过 FFT 圆周卷积累加各下标和 c 的代价
        for (int t = 0; t < 14; t++) {
            double theta = 2.0 * PI * t / 26;

            for (int i = 0; i < n; i++) {
                double angle = theta * nums[i];
                a[i] = cd(cos(angle), sin(angle));
            }

            for (int i = n; i < size; i++) {
                a[i] = 0;
            }

            fft(a, false);

            for (int i = 0; i < size; i++) {
                cd x = a[i];
                cd y = conj(a[(size - i) & (size - 1)]);

                b[i] = x * y;
                b[i] = conj(b[i]);
            }

            fft(b, false);

            double mult = (t == 0 || t == 13) ? 1.0 : 2.0;
            double factor = mult * cost[t] / size;

            for (int c = 0; c < n; c++) {
                dp[c] += factor * (b[c].real() + b[c + n].real());
            }
        }

        long long ans = LLONG_MAX;

        for (int k = 0; k < n; k++) {
            // 左旋 k 次对应原串下标和 c，除以 52 消除重复计数与 DFT 因子 26
            int c = (2 * k + n - 1) % n;
            long long d = llround(dp[c] / 52.0);

            ans = min(ans, k + d);
        }

        return (int) ans;
    }
};