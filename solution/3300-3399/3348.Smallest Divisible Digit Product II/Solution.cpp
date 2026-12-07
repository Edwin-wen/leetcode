// clang-format off
// ============================================================================
// 3348. 最小可整除数位乘积 II - 方法一：质因数分解 + 贪心从右向左构造
// 【题目描述】
// 给你一个字符串 num ，表示一个 正 整数，同时给你一个整数 t 。
//
// 如果一个整数 没有 任何数位是 0 ，那么我们称这个整数是 无零 数字。
//
// 请你返回一个字符串，这个字符串对应的整数是大于等于 num 的 最小无零 整数，且 各数位之积 能被 t 整除。如果不存在这样的数字，请你返回 "-1" 。
//
// 示例 1：
//
// 输入：num = "1234", t = 256
//
// 输出："1488"
//
// 解释：
//
// 大于等于 1234 且能被 256 整除的最小无零整数是 1488 ，它的数位乘积为 256 。
//
// 示例 2：
//
// 输入：num = "12355", t = 50
//
// 输出："12355"
//
// 解释：
//
// 12355 已经是无零且数位乘积能被 50 整除的整数，它的数位乘积为 150 。
//
// 示例 3：
//
// 输入：num = "11111", t = 26
//
// 输出："-1"
//
// 解释：
//
// 不存在大于等于 11111 且数位乘积能被 26 整除的整数。
//
// 提示：
//
// - 2 <= num.length <= 2 * 10^5
//
// - num 只包含 ['0', '9'] 之间的数字。
//
// - num 不包含前导 0 。
//
// - 1 <= t <= 10^14
//
// 【算法思路】
// 数位 1~9 仅含质因子 2, 3, 5, 7；若 t 除尽 2, 3, 5, 7 后仍大于 1，则无解返回 「-1」。
// 将所需质因子 (c2, c3, c5, c7) 贪心打包为最少个数的数位（优先凑 8、9、6、4），按升序排列即为最小字典序后缀；若所需最少位数大于 len(num)，直接返回该数。
// 否则若 num 无 0 且已满足 t 的质因子需求则直接返回 num；再从右向左（且不超过第一个 '0' 的位置）枚举要增大的位置 i 及更大的数字 bigger，计算剩余所需质因子打包后的最少位数，若不超过右侧空位数 space，则在中间补 '1' 并拼上升序后缀即可；若无法在原长度内构造，则长度加 1 并在高位补 '1'。
// 【图示推演】
// 示例：num = 「1234」, t = 256 = 2^8
// 打包 2^8：8*8*4 -> 最少 3 位 「488」 <= 4 位
// 从右向左尝试：i=3(4) 与 i=2(3) 右侧空位不足；i=1(2) 增大为 4(含 2^2)，剩余需 2^6 -> 打包为 「88」(2位 <= space=2)
// 拼接结果：num[0..0]「1」 + 「4」 + 「88」 = 「1488」
// 【复杂度分析】
// 时间复杂度：O(n + log t)，n 为 num 长度，每位最多尝试 9 个更大数字，质因子打包为 O(1)。
// 空间复杂度：O(n)，构造返回字符串所需的空间。
// ============================================================================
// clang-format on

class Solution {
public:
    string smallestNumber(string num, long long t) {
        int required[4]{};
        // 分解 t 的 2,3,5,7 质因子；若含其他质因子则无解
        if (!factorize(t, required)) {
            return "-1";
        }
        int need[10]{};
        toDigits(required, need);
        if (sum(need, 10) > (int) num.size()) {
            return construct(need);
        }

        int prefix[4]{};
        for (char ch : num) {
            add(prefix, DIGIT_PRIMES[ch - '0']);
        }
        int firstZero = num.find('0');
        if (firstZero == (int) string::npos) {
            firstZero = num.size();
            // 若 num 本身无 0 且质因子已覆盖 t，则直接返回 num
            if (isSubset(required, prefix)) {
                return num;
            }
        }

        int n = num.size();
        for (int i = n - 1; i >= 0; --i) {
            subtractInPlace(prefix, DIGIT_PRIMES[num[i] - '0']);
            int space = n - 1 - i;
            // 首个 '0' 右侧的位置无法保留前缀中的 '0'，直接跳过
            if (i > firstZero) {
                continue;
            }
            for (int bigger = num[i] - '0' + 1; bigger < 10; ++bigger) {
                int tmp[4]{}, suffix[10]{};
                subtract(required, prefix, tmp);
                subtractInPlace(tmp, DIGIT_PRIMES[bigger]);
                toDigits(tmp, suffix);
                if (sum(suffix, 10) <= space) {
                    // 前缀 + 增大位 bigger + 补足 '1' + 升序最小后缀
                    return num.substr(0, i) + char('0' + bigger) + string(space - sum(suffix, 10), '1') + construct(suffix);
                }
            }
        }
        int ext[10]{};
        toDigits(required, ext);
        return string(n + 1 - sum(ext, 10), '1') + construct(ext);
    }

private:
    static constexpr int DIGIT_PRIMES[10][4] = {
        {0, 0, 0, 0},
        {0, 0, 0, 0},
        {1, 0, 0, 0},
        {0, 1, 0, 0},
        {2, 0, 0, 0},
        {0, 0, 1, 0},
        {1, 1, 0, 0},
        {0, 0, 0, 1},
        {3, 0, 0, 0},
        {0, 2, 0, 0},
    };

    bool factorize(long long t, int counts[4]) {
        int primes[4] = {2, 3, 5, 7};
        for (int i = 0; i < 4; ++i) {
            while (t % primes[i] == 0) {
                t /= primes[i];
                ++counts[i];
            }
        }
        return t == 1;
    }

    void toDigits(const int primes[4], int digits[10]) {
        // 贪心打包质因子：每 3 个 2 合成 8，每 2 个 3 合成 9，再合并 6 与 4
        int count8 = primes[0] / 3;
        int remaining2 = primes[0] % 3;
        int count9 = primes[1] / 2;
        int count3 = primes[1] % 2;
        int count4 = remaining2 / 2;
        int count2 = remaining2 % 2;
        int count6 = 0;
        if (count2 == 1 && count3 == 1) {
            count2 = 0;
            count3 = 0;
            count6 = 1;
        }
        if (count3 == 1 && count4 == 1) {
            count2 = 1;
            count6 = 1;
            count3 = 0;
            count4 = 0;
        }
        int vals[10] = {0, 0, count2, count3, count4, primes[2], count6, primes[3], count8, count9};
        for (int i = 0; i < 10; ++i) {
            digits[i] = vals[i];
        }
    }

    string construct(const int digits[10]) {
        string res;
        for (int d = 2; d < 10; ++d) {
            res.append(digits[d], char('0' + d));
        }
        return res;
    }

    bool isSubset(const int a[4], const int b[4]) {
        for (int i = 0; i < 4; ++i) {
            if (b[i] < a[i]) {
                return false;
            }
        }
        return true;
    }

    void subtract(const int a[4], const int b[4], int res[4]) {
        for (int i = 0; i < 4; ++i) {
            res[i] = max(0, a[i] - b[i]);
        }
    }

    void subtractInPlace(int a[4], const int b[4]) {
        for (int i = 0; i < 4; ++i) {
            a[i] = max(0, a[i] - b[i]);
        }
    }

    void add(int a[4], const int b[4]) {
        for (int i = 0; i < 4; ++i) {
            a[i] += b[i];
        }
    }

    int sum(const int* a, int n) {
        int s = 0;
        for (int i = 0; i < n; ++i) {
            s += a[i];
        }
        return s;
    }
};
