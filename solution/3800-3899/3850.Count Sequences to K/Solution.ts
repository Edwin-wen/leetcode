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

function countSequences(nums: number[], k: number): number {
    const n = nums.length;
    const f = new Map<string, number>();

    function gcd(a: number, b: number): number {
        while (b !== 0) {
            const t = a % b;
            a = b;
            b = t;
        }
        return a;
    }

    function dfs(i: number, p: number, q: number): number {
        // 递归边界：检查既约分数是否为 k/1
        if (i === n) {
            return p === k && q === 1 ? 1 : 0;
        }

        const key = `${i},${p},${q}`;
        // 若状态已缓存则直接返回
        if (f.has(key)) return f.get(key)!;

        // 分支 1：保持 val 不变
        let res = dfs(i + 1, p, q);

        const x = nums[i];

        // 分支 2：乘以 x 并约分
        const g1 = gcd(p * x, q);
        res += dfs(i + 1, (p * x) / g1, q / g1);

        // 分支 3：除以 x 并约分
        const g2 = gcd(p, q * x);
        res += dfs(i + 1, p / g2, (q * x) / g2);

        f.set(key, res);
        return res;
    }

    return dfs(0, 1, 1);
}
