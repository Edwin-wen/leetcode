// clang-format off
// ============================================================================
// 2387. 行排序矩阵的中位数 - 方法一：两次二分查找
// 【算法思路】
// 矩阵共有 m*n 个元素（均为奇数），中位数即全局第 target = (m*n + 1) / 2 小的元素。
// 由于元素值域在 [1, 10^6] 且每行非递减，外层对答案值域二分 x，内层对每行二分查找 <= x 的元素个数并求和；若总数 >= target 则缩小右边界，否则增大左边界。
// 【图示推演】
// 以 grid = [[1,1,2],[2,3,3],[1,3,4]] 为例，target = (9+1)/2 = 5：
//   检查 x = 1: 各行 <=1 个数 = 2 + 0 + 1 = 3 < 5 -> left = 2
//   检查 x = 2: 各行 <=2 个数 = 3 + 1 + 1 = 5 >= 5 -> right = 2
//   最终 left == right == 2，中位数为 2
// 【复杂度分析】
// 时间复杂度：O(m log n log M)，其中 M 为矩阵元素值域上限（10^6）。
// 空间复杂度：O(1)，仅使用常数级辅助变量。
// ============================================================================
// clang-format on

class Solution {
public:
    int matrixMedian(vector<vector<int>>& grid) {
        int m = grid.size(), n = grid[0].size();
        int left = 0, right = 1e6 + 1;
        // 计算中位数在全局排序后的目标位次
        int target = (m * n + 1) >> 1;
        auto count = [&](int x) {
            int cnt = 0;
            for (auto& row : grid) {
                // 在当前有序行中二分统计小于等于 x 的元素个数
                cnt += (upper_bound(row.begin(), row.end(), x) - row.begin());
            }
            return cnt;
        };
        while (left < right) {
            int mid = (left + right) >> 1;
            // 若 <= mid 的总数达到 target，说明中位数 <= mid
            if (count(mid) >= target) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }
};