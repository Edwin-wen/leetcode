// clang-format off
// ============================================================================
// 1074. 元素和为目标值的子矩阵数量 - 方法一：固定上下边界 + 一维前缀和哈希
//
// 【算法思路】
// 枚举子矩阵的上边界行 i 与下边界行 j（0 <= i <= j < m），维护长度为 n 的列和数组 col，其中 col[k] 表示第 k 列在行区间 [i..j] 内的元素之和。
// 此时「上下界为 [i..j]、和为 target 的子矩阵个数」就降维转化为「一维数组 col 中和为 target 的连续子数组个数」。
// 借助辅助函数 f(col, target)：用哈希表 d 记录前缀和出现次数（初值 d[0] = 1），遍历时累计 d[s - target] 并更新 d[s] 即可。
//
// 【图示推演】
// matrix = [[1, -1], [-1, 1]], target = 0
// i=0, j=0: col=[1, -1] -> 前缀和 0(初始), 1, 0 -> 命中 s=0 时 d[0]=1 -> 计 1 个 ([1,-1])
// i=0, j=1: col=[0, 0]  -> 前缀和 0(初始), 0(命中1), 0(命中2) -> 计 3 个 ([0], [0], [0,0])
// i=1, j=1: col=[-1, 1] -> 前缀和 0(初始), -1, 0 -> 命中 s=0 时 d[0]=1 -> 计 1 个 ([-1,1])
// 总计 1 + 3 + 1 = 5
//
// 【复杂度分析】
// 时间复杂度：O(m^2 * n)，枚举上下边界对 O(m^2)，每次压缩列和与一维哈希均为 O(n)；空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
public:
    int numSubmatrixSumTarget(vector<vector<int>>& matrix, int target) {
        int m = matrix.size(), n = matrix[0].size();
        int ans = 0;
        for (int i = 0; i < m; ++i) {
            vector<int> col(n);
            for (int j = i; j < m; ++j) {
                for (int k = 0; k < n; ++k) {
                    // 下边界 j 下移时增量累加第 j 行各列元素，压缩为一维列和数组
                    col[k] += matrix[j][k];
                }
                ans += f(col, target);
            }
        }
        return ans;
    }

    int f(vector<int>& nums, int target) {
        // 初始化前缀和 0 出现 1 次，用于统计从头开始和恰好等于 target 的子数组
        unordered_map<int, int> d{{0, 1}};
        int cnt = 0, s = 0;
        for (int& x : nums) {
            s += x;
            // 查询当前前缀和减去 target 的历史出现次数并累加
            if (d.count(s - target)) {
                cnt += d[s - target];
            }
            ++d[s];
        }
        return cnt;
    }
};