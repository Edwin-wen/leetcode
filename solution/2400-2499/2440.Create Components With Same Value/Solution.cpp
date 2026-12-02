// clang-format off
// ============================================================================
// 2440. 创建价值相同的连通块 - 方法一：枚举连通块的个数
//
// 【算法思路】
// 若将树划分为 k 个价值相等的连通块（需删除 k-1 条边），则 k 必整除总权和 s，且单块目标权和 t = s / k 不小于最大点权 mx，故 k 的最大可能值为 min(n, s / mx)。
// 从大到小枚举满足 s % k == 0 的 k，通过树上后序 DFS 校验能否划分：累计当前子树剩余权和 x；若 x == t，说明恰好构成一个连通块，与父节点断开并返回 0；若 x > t 则划分失败返回 -1；否则返回 x 继续向上合并。
// 首次满足 dfs(0, -1) == 0 时，返回 k - 1 即为最多可删除边数。
//
// 【图示推演】
// 示例：nums = [6, 2, 2, 2, 6], s = 18, mx = 6 -> k 从 3 向下枚举
// k = 3, 目标 t = 6:
//   节点4(6)==6 -> 切开返0; 节点2(2)->返2; 节点3(2+0)->返2
//   节点1(2+2+2=6)==6 -> 切开返0; 节点0(6+0=6)==6 -> 返0
// 根返回 0 划分成功 -> 最多可删 k-1 = 2 条边
//
// 【复杂度分析】
// - 时间复杂度：O(n * d(s))，其中 d(s) 为总和 s 的因子个数（上界 O(sqrt(s))），每次校验 DFS 耗时 O(n)。
// - 空间复杂度：O(n)，用于邻接表建图及递归调用栈。
// ============================================================================
// clang-format on

class Solution {
public:
    int componentValue(vector<int>& nums, vector<vector<int>>& edges) {
        int n = nums.size();
        int s = accumulate(nums.begin(), nums.end(), 0);
        int mx = *max_element(nums.begin(), nums.end());
        int t = 0;
        unordered_map<int, vector<int>> g;
        for (auto& e : edges) {
            int a = e[0], b = e[1];
            g[a].push_back(b);
            g[b].push_back(a);
        }
        function<int(int, int)> dfs = [&](int i, int fa) -> int {
            int x = nums[i];
            for (int j : g[i]) {
                if (j != fa) {
                    int y = dfs(j, i);
                    // 任一子树划分失败则立即向上传播 -1
                    if (y == -1) return -1;
                    x += y;
                }
            }
            if (x > t) return -1;
            // 子树权和恰好等于 t 时切断并返回 0，否则返回剩余和
            return x < t ? x : 0;
        };
        // 从大到小枚举合法连通块数 k，首个成功即最大删边数
        for (int k = min(n, s / mx); k > 1; --k) {
            if (s % k == 0) {
                t = s / k;
                if (dfs(0, -1) == 0) {
                    return k - 1;
                }
            }
        }
        return 0;
    }
};
