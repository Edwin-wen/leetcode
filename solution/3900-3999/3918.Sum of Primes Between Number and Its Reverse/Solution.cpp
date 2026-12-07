// clang-format off
// ============================================================================
// 3918. 数与其逆序数之间的质数和 - 方法一：预处理质数
// 【算法思路】
// 由于 1 <= n <= 1000，其逆序数 r 也不超过 1000，可用埃拉托斯特尼筛法预先打表计算 [0, 1000] 内所有数的质数标记 isPrime。
// 计算 n 的十进制反转数 r 后，确定区间 [min(n, r), max(n, r)]，线性遍历该区间并累加所有满足 isPrime[x] 的整数即可。
// 【图示推演】
// 以 n = 13 为例：
// 反转得 r = 31 -> 区间 [low, high] = [13, 31]
// 查质数表得区间内质数：13, 17, 19, 23, 29, 31
// 累加求和：13 + 17 + 19 + 23 + 29 + 31 = 132
// 【复杂度分析】
// 时间复杂度：预处理 O(M log log M)，单次查询 O(|n - r|)，其中 M = 1000。
// 空间复杂度：O(M)，用于存储质数标记表 isPrime。
// ============================================================================
// clang-format on

const int MX = 1000;
bool isPrime[MX + 1];

auto init = [] {
    for (int i = 0; i <= MX; ++i) isPrime[i] = true;
    isPrime[0] = isPrime[1] = false;
    // 埃氏筛预处理 [0, 1000] 内的质数标记表
    for (int i = 2; i * i <= MX; ++i) {
        if (isPrime[i]) {
            for (int j = i * i; j <= MX; j += i) {
                isPrime[j] = false;
            }
        }
    }
    return 0;
}();

class Solution {
public:
    int sumOfPrimesInRange(int n) {
        int r = 0;
        int tmp = n;
        // 逐位取余构造整数 n 的十进制逆序数 r
        while (tmp) {
            r = r * 10 + tmp % 10;
            tmp /= 10;
        }
        int low = min(n, r);
        int high = max(n, r);
        int ans = 0;
        // 遍历闭区间 [low, high] 并累加所有质数
        for (int x = low; x <= high; ++x) {
            if (isPrime[x]) ans += x;
        }
        return ans;
    }
};
