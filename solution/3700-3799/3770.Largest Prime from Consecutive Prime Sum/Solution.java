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

class Solution {
    private static final int MX = 500000;
    private static final boolean[] IS_PRIME = new boolean[MX + 1];
    private static final List<Integer> PRIMES = new ArrayList<>();
    private static final List<Integer> S = new ArrayList<>();

    static {
        Arrays.fill(IS_PRIME, true);
        IS_PRIME[0] = false;
        IS_PRIME[1] = false;

        // 埃氏筛预处理 2..MX 内的所有质数
        for (int i = 2; i <= MX; i++) {
            if (IS_PRIME[i]) {
                PRIMES.add(i);
                if ((long) i * i <= MX) {
                    // 从 i*i 开始标记合数，使用 long 防止乘法溢出
                    for (int j = i * i; j <= MX; j += i) {
                        IS_PRIME[j] = false;
                    }
                }
            }
        }

        S.add(0);
        int t = 0;
        for (int x : PRIMES) {
            // 累加从 2 开始的连续质数和
            t += x;
            if (t > MX) {
                break;
            }
            // 前缀和为质数时加入递增列表 S
            if (IS_PRIME[t]) {
                S.add(t);
            }
        }
    }

    public int largestPrime(int n) {
        // 二分定位 n+1 的插入位置，返回其前一个元素
        int i = Collections.binarySearch(S, n + 1);
        if (i < 0) {
            i = ~i;
        }
        return S.get(i - 1);
    }
}
