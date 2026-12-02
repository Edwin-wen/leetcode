// clang-format off
// ============================================================================
// 2523. 范围内最接近的两个质数 - 方法一：欧拉筛（线性筛）
// 【算法思路】
// 使用欧拉筛（线性筛）在 O(right) 时间内预处理出 [2, right] 内的全部质数并按升序存入 prime 数组：每个合数只会被其最小质因子筛去一次（当 i % prime[j] == 0 时跳出内层循环）。
// 接着定位落在区间 [left, right] 内的质数范围，若质数不足 2 个直接返回 [-1, -1]；否则顺序扫描相邻质数对 (prime[k], prime[k+1])，严格小于当前最小差值 mi 时更新答案（保证差值相同时保留 num1 最小的质数对）。
// 【图示推演】
// 以 left = 10, right = 19 为例：
//   线性筛得到 [2, 19] 内质数：[2, 3, 5, 7, 11, 13, 17, 19]
//   落在 [10, 19] 内的质数：[11, 13, 17, 19]
//   相邻差值：13-11=2 (更新 ans=[11,13]), 17-13=4, 19-17=2 (不严格小于 2，保留 [11,13])
//   最终返回 [11, 13]。
// 【复杂度分析】
// 时间复杂度：O(right)，线性筛与遍历均为线性；空间复杂度：O(right)。
// ============================================================================
// clang-format on

class Solution {
    public int[] closestPrimes(int left, int right) {
        int cnt = 0;
        boolean[] st = new boolean[right + 1];
        int[] prime = new int[right + 1];
        for (int i = 2; i <= right; ++i) {
            if (!st[i]) {
                // 记录新发现的质数 i
                prime[cnt++] = i;
            }
            for (int j = 0; prime[j] <= right / i; ++j) {
                st[prime[j] * i] = true;
                // 欧拉筛核心：保证每个合数只被其最小质因子筛去一次
                if (i % prime[j] == 0) {
                    break;
                }
            }
        }
        int i = -1, j = -1;
        for (int k = 0; k < cnt; ++k) {
            if (prime[k] >= left && prime[k] <= right) {
                if (i == -1) {
                    i = k;
                }
                j = k;
            }
        }
        int[] ans = new int[] {-1, -1};
        if (i == j || i == -1) {
            return ans;
        }
        int mi = 1 << 30;
        for (int k = i; k < j; ++k) {
            int d = prime[k + 1] - prime[k];
            // 严格小于当前最小差值时更新，确保差值相同时 num1 最小
            if (d < mi) {
                mi = d;
                ans[0] = prime[k];
                ans[1] = prime[k + 1];
            }
        }
        return ans;
    }
}