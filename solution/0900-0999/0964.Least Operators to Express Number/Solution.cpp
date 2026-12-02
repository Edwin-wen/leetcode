// clang-format off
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
// clang-format on

class Solution {
public:
    int leastOpsExpressTarget(int x, int target) {
        unordered_map<int, int> f;
        function<int(int)> dfs = [&](int v) -> int {
            if (x >= v) {
                // v <= x 时，比较「v 个 x/x 相加」与「x 减去 (x-v) 个 x/x」的运算符数
                return min(v * 2 - 1, 2 * (x - v));
            }
            if (f.count(v)) {
                return f[v];
            }
            int k = 2;
            long long y = x * x;
            // 找到第一个不小于 v 的幂次 y = x^k
            while (y < v) {
                y *= x;
                ++k;
            }
            // 方案一：由 x^(k-1) 向上补差；若 y - v < v 再尝试方案二由 x^k 向下减差
            int ans = k - 1 + dfs(v - y / x);
            if (y - v < v) {
                ans = min(ans, k + dfs(y - v));
            }
            f[v] = ans;
            return ans;
        };
        return dfs(target);
    }
};