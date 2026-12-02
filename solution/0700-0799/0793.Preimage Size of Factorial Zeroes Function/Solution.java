// clang-format off
// ============================================================================
// 793. 阶乘函数后 K 个零 - 方法一：二分查找
// 【算法思路】
// x! 末尾零的个数 f(x) 等于质因子 5 的个数，即 f(x) = floor(x/5) + floor(x/25) + ...，显然 f(x) 随 x 单调不降。
// 定义 g(k) 为满足 f(x) >= k 的最小非负整数 x，则满足 f(x) == k 的整数个数恰好为 g(k+1) - g(k)。
// 由于 f(x) >= x/5，故 f(5k) >= k，可在区间 [0, 5k] 上二分查找 g(k)。
// 【图示推演】
// 以 k = 0 为例：
//   f(0)=0, f(1)=0, f(2)=0, f(3)=0, f(4)=0, f(5)=1
//   二分求 g(0): 最小满足 f(x) >= 0 的 x 为 0
//   二分求 g(1): 最小满足 f(x) >= 1 的 x 为 5
//   答案 g(1) - g(0) = 5 - 0 = 5。
// 【复杂度分析】
// 时间复杂度：O(log^2 k)，二分查找 O(log k) 次，每次计算 f(mid) 耗时 O(log k)。
// 空间复杂度：O(1)（迭代计算 f）或 O(log k)（递归计算 f）。
// ============================================================================
// clang-format on

class Solution {
    public int preimageSizeFZF(int k) {
        // 用前缀差 g(k+1) - g(k) 计算恰好有 k 个尾零的 x 数量
        return g(k + 1) - g(k);
    }

    private int g(int k) {
        // 右边界设为 5L * k，避免 32 位整型乘法溢出
        long left = 0, right = 5L * k;
        while (left < right) {
            long mid = (left + right) >> 1;
            if (f(mid) >= k) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return (int) left;
    }

    private int f(long x) {
        if (x == 0) {
            return 0;
        }
        // 递归计算 x! 中因子 5 的总数
        return (int) (x / 5) + f(x / 5);
    }
}