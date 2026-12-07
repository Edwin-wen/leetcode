// clang-format off
// ============================================================================
// 2998. 使 X 和 Y 相等的最少操作次数 - 方法一：记忆化搜索
// 【算法思路】
// 当 y >= x 时，由于除法只会让 x 更小，最优策略只能是一路加 1，所需操作次数为 y - x。
// 当 x > y 时，除了直接一路减 1（代价 x - y）外，还可以将 x 向下或向上微调至最近的 5 或 11 的倍数后再执行一次除法，对这 5 种决策取最小值并记忆化缓存。
// 【图示推演】
// 以 x = 26, y = 1 为例，dfs(26) 比较 5 种方案：
//   1. 直接减 1 到 1：26 - 1 = 25
//   2. 减 1 到 25 再除以 5：1 + 1 + dfs(5) = 2 + (0 + 1 + dfs(1)) = 3 (最优)
//   3. 加 4 到 30 再除以 5：4 + 1 + dfs(6) = 5 + 2 = 7
//   4. 减 4 到 22 再除以 11：4 + 1 + dfs(2) = 5 + 1 = 6
//   5. 加 7 到 33 再除以 11：7 + 1 + dfs(3) = 8 + 2 = 10
// 最终返回 min = 3。
// 【复杂度分析】
// 时间复杂度 O(x)，记忆化后每个状态至多计算一次；空间复杂度 O(x)。
// ============================================================================
// clang-format on

class Solution {
    private Map<Integer, Integer> f = new HashMap<>();
    private int y;

    public int minimumOperationsToMakeEqual(int x, int y) {
        this.y = y;
        return dfs(x);
    }

    private int dfs(int x) {
        // 当 y >= x 时只能不断加 1，直接返回差值
        if (y >= x) {
            return y - x;
        }
        if (f.containsKey(x)) {
            return f.get(x);
        }
        int ans = x - y;
        // 分别尝试向 5 和 11 的上下相邻倍数对齐后再除法
        int a = x % 5 + 1 + dfs(x / 5);
        int b = 5 - x % 5 + 1 + dfs(x / 5 + 1);
        int c = x % 11 + 1 + dfs(x / 11);
        int d = 11 - x % 11 + 1 + dfs(x / 11 + 1);
        // 在 5 种转移策略中取最小操作次数并缓存
        ans = Math.min(ans, Math.min(a, Math.min(b, Math.min(c, d))));
        f.put(x, ans);
        return ans;
    }
}