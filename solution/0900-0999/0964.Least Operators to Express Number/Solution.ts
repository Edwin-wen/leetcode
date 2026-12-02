// ============================================================================
// 964. 表示数字的最少运算符 - 方法一：记忆化搜索
// 【算法思路】
// 定义 dfs(v) 表示仅用 x 和四则运算凑出正整数 v 所需的最少运算符数。当 v <= x 时，有两种方案：用 v 个 x/x 相加（需 2v - 1 个运算符），或用 x 减去 (x - v) 个 x/x（需 2(x - v) 个运算符），取较小值。
// 当 v > x 时，找到最小的 k >= 2 使 y = x^k >= v：方案一先凑出 x^(k-1) 再加上 v - x^(k-1)，代价为 (k - 1) + dfs(v - x^(k-1))；若 y - v < v（保证递归规模严格缩小），还可采用方案二先凑出 x^k 再减去 y - v，代价为 k + dfs(y - v)。使用哈希表记忆化避免重复计算。
// 【图示推演】
// 例：x = 3, target = 19
// 3^2=9 < 19 < 27=3^3 (k=3)：y-v=8 < 19，两条分支均合法
// 分支1：2 + dfs(19-9=10)；分支2：3 + dfs(27-19=8)
// 递归求得 dfs(10)=3, dfs(8)=3 -> min(2+3, 3+3) = 5。
// 【复杂度分析】
// 时间复杂度：O(log_x(target))，每层递归最多产生常数个子状态。空间复杂度：O(log_x(target))。
// ============================================================================

function leastOpsExpressTarget(x: number, target: number): number {
    const f: Map<number, number> = new Map();
    const dfs = (v: number): number => {
        if (x > v) {
            // 基础情况：比较用 x/x 累加与从 x 减去 x/x 的最少运算符
            return Math.min(v * 2 - 1, 2 * (x - v));
        }
        if (f.has(v)) {
            return f.get(v)!;
        }
        let k = 2;
        let y = x * x;
        // 寻找最小的 k 使 y = x^k >= v
        while (y < v) {
            y *= x;
            ++k;
        }
        // 计算从 x^(k-1) 补差与从 x^k 减差（若 y - v < v）的较小值
        let ans = k - 1 + dfs(v - Math.floor(y / x));
        if (y - v < v) {
            ans = Math.min(ans, k + dfs(y - v));
        }
        f.set(v, ans);
        return ans;
    };
    return dfs(target);
}
