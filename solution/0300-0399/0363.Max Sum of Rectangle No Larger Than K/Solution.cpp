// clang-format off
// ============================================================================
// 363. 矩形区域不超过 K 的最大数值和 - 方法一：枚举上下边界 + 前缀和有序集合
//
// 【算法思路】
// 枚举矩形的上边界 i 和下边界 j（0 <= i <= j < m），将上下边界之间的每一列元素累加到一维数组 nums 中，
// 原二维问题随之转化为：求一维数组 nums 中和不超过 k 的最大连续子数组和。
// 遍历 nums 计算前缀和 s：希望找到之前出现过的某个前缀和 t，使得 s - t <= k 且尽可能大，即 t >= s - k 且 t 尽可能小。
// 使用有序集合（TreeSet / Red-Black Tree）维护所有历史前缀和（初始包含 0），
// 对每个 s 二分查找 >= s - k 的最小元素 t，用 s - t 更新全局答案，再将 s 插入集合。
//
// 【图示推演】
// 示例 matrix = [[1, 0, 1], [0, -2, 3]], k = 2：
//   固定上边界 i=0, 下边界 j=1，列压缩得 nums = [1, -2, 4]：
//   初始有序集合 ts = {0}, 前缀和 s = 0
//   x = 1  -> s = 1,  找 >= 1-2=-1 最小元 t=0  -> 候选 1-0=1,  ts={0,1}
//   x = -2 -> s = -1, 找 >= -1-2=-3 最小元 t=-1? 无，t=0 -> 候选 -1-0=-1, ts={-1,0,1}
//   x = 4  -> s = 3,  找 >= 3-2=1 最小元 t=1  -> 候选 3-1=2 <= k, 更新 ans = 2
//
// 【复杂度分析】
// 时间复杂度：O(m^2 * n log n)，其中 m、n 为矩阵行列数；空间复杂度：O(n)，用于列压缩数组和有序集合。
// ============================================================================
// clang-format on

class Solution {
public:
    int maxSumSubmatrix(vector<vector<int>>& matrix, int k) {
        int m = matrix.size(), n = matrix[0].size();
        const int inf = 1 << 30;
        int ans = -inf;
        // 枚举子矩形的上边界行号 i，再向下扩展下边界行号 j
        for (int i = 0; i < m; ++i) {
            vector<int> nums(n);
            for (int j = i; j < m; ++j) {
                // 将第 j 行的元素累加到各列压缩和数组 nums 中
                for (int h = 0; h < n; ++h) {
                    nums[h] += matrix[j][h];
                }
                set<int> ts;
                int s = 0;
                ts.insert(0);
                for (int x : nums) {
                    s += x;
                    // 在有序集合中查找大于等于 s - k 的最小历史前缀和
                    auto it = ts.lower_bound(s - k);
                    if (it != ts.end()) {
                        // 若存在合法前缀和 *it，则 s - *it <= k 且为当前右端点最优解
                        ans = max(ans, s - *it);
                    }
                    ts.insert(s);
                }
            }
        }
        return ans;
    }
};