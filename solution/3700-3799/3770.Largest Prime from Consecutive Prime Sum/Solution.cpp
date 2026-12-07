// clang-format off
// ============================================================================
// 3770. 可表示为连续质数和的最大质数 - 方法一：预处理 + 二分查找
// 【算法思路】
// 使用埃拉托斯特尼筛法预处理出上限 M = 500000 以内的全部质数，并标记每个数是否为质数。
// 随后从 2 开始依次累加连续质数，若当前前缀和 t 不超过 M 且本身仍为质数，则将其加入递增数组 S（首项哨兵为 0）。
// 每次查询时，在递增数组 S 中通过二分查找定位第一个大于 n 的位置，其前一个元素即为不超过 n 的最大合法质数。
// 【图示推演】
// 以 n = 20 为例：
// 质数序列: 2, 3, 5, 7, 11, ...
// 连续前缀和 t: 2(质数) -> 5(质数) -> 10(合数) -> 17(质数) -> 28(>20)
// 合法数组 S: [0, 2, 5, 17, 41, ...]
// 二分查找 > 20 的首位置为下标 4(值41) -> 前一项 S[3] = 17
// 【复杂度分析】
// 时间复杂度：预处理 O(M log log M)，单次查询 O(log k)，其中 M = 5*10^5，k 为 S 的长度（k <= 40）。
// 空间复杂度：O(M)，用于存储质数标记数组及质数列表。
// ============================================================================
// clang-format on

static const int MX = 500000;
static vector<bool> IS_PRIME(MX + 1, true);
static vector<int> PRIMES;
static vector<int> S;

auto init = [] {
    IS_PRIME[0] = false;
    IS_PRIME[1] = false;

    // 埃氏筛预处理 2..MX 内的所有质数
    for (int i = 2; i <= MX; i++) {
        if (IS_PRIME[i]) {
            PRIMES.push_back(i);
            if (1LL * i * i <= MX) {
                // 从 i*i 开始标记 i 的倍数为合数
                for (int j = i * i; j <= MX; j += i) {
                    IS_PRIME[j] = false;
                }
            }
        }
    }

    S.push_back(0);
    int t = 0;
    for (int x : PRIMES) {
        // 累加从 2 开始的连续质数和
        t += x;
        if (t > MX) break;
        if (IS_PRIME[t]) {
            // 若当前连续质数和本身也是质数，则存入有序数组 S
            S.push_back(t);
        }
    }

    return 0;
}();

class Solution {
public:
    int largestPrime(int n) {
        // 二分查找 S 中第一个大于 n 的位置，前一位即为答案
        auto it = upper_bound(S.begin(), S.end(), n);
        return *(it - 1);
    }
};
