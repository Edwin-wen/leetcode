// clang-format off
// ============================================================================
// 3850. 统计结果等于 K 的序列数目 - 方法一：记忆化搜索
// 【算法思路】
// 定义 dfs(i, p, q) 表示处理到下标 i、当前有理数为既约分数 p/q 时，后续能使最终结果等于 k 的方案数。
// 每个位置枚举「不变、乘以 nums[i]、除以 nums[i]」三种分支，乘除后立即用 gcd 约分防止分子分母膨胀；用记忆化缓存避免重复子问题。
// 【图示推演】
// 以 nums = [2, 3, 2], k = 6 为例，从 dfs(0, 1, 1) 出发：
//   i=0(x=2): 乘->(2,1) ╱ 不变->(1,1) ╱ 除->(1,2)
//   分支 (2,1) -> i=1 乘 3 -> (6,1) -> i=2 不变 -> (6,1) == 6/1 (计 1)
//   分支 (1,1) -> i=1 乘 3 -> (3,1) -> i=2 乘 2 -> (6,1) == 6/1 (计 1)
//   其余分支终点均不为 6/1，总方案数 = 2
// 【复杂度分析】
// 时间复杂度：O(n^4 + log k)；空间复杂度：O(n^4)，其中 n 为数组长度。
// ============================================================================
// clang-format on

class Solution {

    record State(int i, long p, long q) {
    }

    private Map<State, Integer> f;
    private int[] nums;
    private int n;
    private long k;

    public int countSequences(int[] nums, long k) {
        this.nums = nums;
        this.n = nums.length;
        this.k = k;
        this.f = new HashMap<>();
        return dfs(0, 1L, 1L);
    }

    private int dfs(int i, long p, long q) {
        // 递归边界：判断最终既约分数是否为 k/1
        if (i == n) {
            return (p == k && q == 1L) ? 1 : 0;
        }

        State key = new State(i, p, q);
        // 查询记忆化缓存避免重复搜索
        if (f.containsKey(key)) {
            return f.get(key);
        }

        // 分支 1：保持 val 不变
        int res = dfs(i + 1, p, q);

        long x = nums[i];

        // 分支 2：乘以 x 并约分
        long g1 = gcd(p * x, q);
        res += dfs(i + 1, (p * x) / g1, q / g1);

        // 分支 3：除以 x 并约分
        long g2 = gcd(p, q * x);
        res += dfs(i + 1, p / g2, (q * x) / g2);

        f.put(key, res);
        return res;
    }

    private long gcd(long a, long b) {
        while (b != 0) {
            long t = a % b;
            a = b;
            b = t;
        }
        return a;
    }
}