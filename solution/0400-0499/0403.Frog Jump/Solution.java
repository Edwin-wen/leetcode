// clang-format off
// ============================================================================
// 403. 青蛙过河 - 方法一：哈希表 + 记忆化搜索
//
// 【算法思路】
// 使用哈希表 pos 将每块石子的坐标映射到其下标，以便 O(1) 判断落点是否存在石子。
// 定义 dfs(i, k) 表示青蛙当前位于第 i 块石子、上一步跳跃距离为 k 时能否跳到终点 stones[n-1]。
// 转移时枚举下一步步长 j ∈ {k - 1, k, k + 1}（要求 j > 0），若 stones[i] + j 存在对应石子则递归探路，并用数组 f[i][k] 记忆化避免重复计算。
//
// 【图示推演】
// 以 stones = [0, 1, 3, 5, 6, 8, 12, 17] 为例：
//   dfs(0, 0) --j=1--> dfs(1, 1) --j=2--> dfs(2, 2)
//     |-- j=1 -> pos[4] 无石子
//     |-- j=2 -> dfs(3, 2) --j=3--> dfs(5, 3) --j=4--> dfs(6, 4) --j=5--> dfs(7, 5) == 终点 (true)
//   若某状态 (i, k) 全部失败，记录 f[i][k] = false 剪枝。
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，状态 (i, k) 至多有 n^2 个，每个状态最多枚举 3 种步长。
// 空间复杂度：O(n^2)，记忆化表 f 占用 O(n^2) 空间，哈希表与递归栈占用 O(n)。
// ============================================================================
// clang-format on

class Solution {
    private Boolean[][] f;
    private Map<Integer, Integer> pos = new HashMap<>();
    private int[] stones;
    private int n;

    public boolean canCross(int[] stones) {
        n = stones.length;
        f = new Boolean[n][n];
        this.stones = stones;
        // 记录每个石子坐标对应的下标
        for (int i = 0; i < n; ++i) {
            pos.put(stones[i], i);
        }
        return dfs(0, 0);
    }

    private boolean dfs(int i, int k) {
        if (i == n - 1) {
            return true;
        }
        // 记忆化剪枝：非 null 说明当前状态已计算过
        if (f[i][k] != null) {
            return f[i][k];
        }
        // 枚举下一步跳跃距离 k-1、k、k+1
        for (int j = k - 1; j <= k + 1; ++j) {
            if (j > 0) {
                int h = stones[i] + j;
                // 落点存在石子时递归向终点搜索
                if (pos.containsKey(h) && dfs(pos.get(h), j)) {
                    return f[i][k] = true;
                }
            }
        }
        return f[i][k] = false;
    }
}