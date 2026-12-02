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
public:
    bool canCross(vector<int>& stones) {
        int n = stones.size();
        vector<vector<int>> f(n, vector<int>(n, -1));
        // 建立石子位置到数组下标的映射，支持 O(1) 查找落点
        unordered_map<int, int> pos;
        for (int i = 0; i < n; ++i) {
            pos[stones[i]] = i;
        }
        function<bool(int, int)> dfs = [&](int i, int k) -> bool {
            if (i == n - 1) {
                return true;
            }
            // 若状态 (i, k) 已搜索过，直接返回记忆化结果
            if (f[i][k] != -1) {
                return f[i][k];
            }
            // 枚举下一次合法步长 j ∈ {k-1, k, k+1} 且要求向前跳跃 (j > 0)
            for (int j = k - 1; j <= k + 1; ++j) {
                // 落点存在石子且后续可达终点时记录并返回 true
                if (j > 0 && pos.count(stones[i] + j) && dfs(pos[stones[i] + j], j)) {
                    return f[i][k] = true;
                }
            }
            return f[i][k] = false;
        };
        return dfs(0, 0);
    }
};