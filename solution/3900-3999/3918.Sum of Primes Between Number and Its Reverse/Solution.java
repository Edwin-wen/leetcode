// clang-format off
// ============================================================================
// 3918. 数与其逆序数之间的质数和 - 方法一：预处理质数
// 【题目描述】
// 给你一个整数 n。
//
// 令 r 为将 n 的数字反转后得到的整数。
//
// 返回从 min(n, r) 到 max(n, r)（包含两端）之间所有 质数 的 总和。
//
// 示例 1：
//
// 输入： n = 13
//
// 输出： 132
//
// 解释：
//
// - 13 反转后为 31。因此，范围为 [13, 31]。
//
// - 该范围内的质数有 13、17、19、23、29 和 31。
//
// - 这些质数的总和为 13 + 17 + 19 + 23 + 29 + 31 = 132。
//
// 示例 2：
//
// 输入： n = 10
//
// 输出： 17
//
// 解释：
//
// - 10 反转后为 1。因此，范围为 [1, 10]。
//
// - 该范围内的质数有 2、3、5 和 7。
//
// - 这些质数的总和为 2 + 3 + 5 + 7 = 17。
//
// 示例 3：
//
// 输入： n = 8
//
// 输出： 0
//
// 解释：
//
// - 8 反转后仍为 8。因此，范围为 [8, 8]。
//
// - 该范围内没有质数，所以总和为 0。
//
// 提示：
//
// - 1 <= n <= 1000
//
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
