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

class Solution {
    private static final int LIMIT = 1000;
    private static final boolean[] isPrime = new boolean[LIMIT + 1];
    static {
        for (int i = 0; i <= LIMIT; i++) {
            isPrime[i] = true;
        }
        isPrime[0] = isPrime[1] = false;
        // 埃氏筛预处理 [0, 1000] 内的质数标记表
        for (int i = 2; i * i <= LIMIT; i++) {
            if (isPrime[i]) {
                for (int j = i * i; j <= LIMIT; j += i) {
                    isPrime[j] = false;
                }
            }
        }
    }
    public int sumOfPrimesInRange(int n) {
        // 将整数 n 转为字符串反转后再解析为逆序数 r
        int r = Integer.parseInt(new StringBuilder(String.valueOf(n)).reverse().toString());
        int low = Math.min(n, r);
        int high = Math.max(n, r);
        int ans = 0;
        // 遍历闭区间 [low, high] 并累加所有质数
        for (int x = low; x <= high; x++) {
            if (isPrime[x]) {
                ans += x;
            }
        }
        return ans;
    }
}
