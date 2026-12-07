// clang-format off
// ============================================================================
// 4079. 选择质数子集 I - 方法一：埃氏筛 + 贪心
// 【算法思路】
// 要在总和不超过 s 的前提下选出尽可能多的质数，根据贪心思想，优先选择最小的质数能使相同个数下的总和最小，从而容纳最多质数。
// 预先用埃氏筛筛选出 10^6 以内的所有升序质数，查询时从小到大遍历质数表，只要当前质数不超过 n 且不超过剩余预算 s 就加入答案并扣减 s。
// 【图示推演】
// 以 n = 15, s = 15 为例，质数表前缀为 [2, 3, 5, 7, 11, 13]：
// 选 p=2: 2<=15 且 2<=15 -> ans=[2], 剩余 s=13
// 选 p=3: 3<=15 且 3<=13 -> ans=[2, 3], 剩余 s=10
// 选 p=5: 5<=15 且 5<=10 -> ans=[2, 3, 5], 剩余 s=5
// 看 p=7: 7>5(剩余预算不足) -> 停止，返回 [2, 3, 5]
// 【复杂度分析】
// 时间复杂度：预处理 O(M log log M)，单次查询 O(π(n))，其中 M = 10^6，π(n) 为不超过 n 的质数个数。
// 空间复杂度：O(M)，用于埃氏筛标记数组和质数表。
// ============================================================================
// clang-format on

class Solution {
    static int mx = 1000000;
    static List<Integer> primes = new ArrayList<>();

    static {
        boolean[] isPrime = new boolean[mx + 1];
        Arrays.fill(isPrime, true);
        isPrime[0] = isPrime[1] = false;

        for (int i = 2; i <= mx; i++) {
            if (isPrime[i]) {
                primes.add(i);
                if (i <= mx / i) {
                    // 埃氏筛：从 i*i 开始筛去 i 的倍数
                    for (int j = i * i; j <= mx; j += i) {
                        isPrime[j] = false;
                    }
                }
            }
        }
    }

    public List<Integer> maxPrimes(int n, int s) {
        List<Integer> ans = new ArrayList<>();
        for (int p : primes) {
            // 当前质数超出 n 或剩余预算 s 时终止循环
            if (p > n || p > s) {
                break;
            }
            ans.add(p);
            // 贪心选入当前最小质数并更新剩余预算
            s -= p;
        }
        return ans;
    }
}