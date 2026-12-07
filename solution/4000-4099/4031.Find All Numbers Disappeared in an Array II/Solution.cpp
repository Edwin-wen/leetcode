// clang-format off
// ============================================================================
// 4031. 找到所有数组中消失的数字 II - 方法一：排序
// 【算法思路】
// 将数组 nums 排序后线性扫描，用 prev 记录上一个落在 [lower, upper] 内的已出现整数，初始为 lower - 1。
// 跳过不在 [lower, upper] 内的元素；若当前元素 x 与 prev 之间存在空隙（x - prev > 1），则将缺失区间 [prev + 1, x - 1] 加入答案，并更新 prev = x。
// 扫描结束后，若 prev < upper，再补上末尾缺失区间 [prev + 1, upper]。
// 【图示推演】
// 示例 nums = [3, 9, 7], lower = 1, upper = 12：
//   排序后 nums = [3, 7, 9]，初始 prev = 0
//   x = 3: 3 - 0 > 1 -> 加入 [1, 2]，prev = 3
//   x = 7: 7 - 3 > 1 -> 加入 [4, 6]，prev = 7
//   x = 9: 9 - 7 > 1 -> 加入 [8, 8]，prev = 9
//   收尾 prev = 9 < 12 -> 加入 [10, 12]，结果 [[1,2],[4,6],[8,8],[10,12]]
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序耗时 O(n log n)，线性扫描 O(n)。
// 空间复杂度：O(log n)，为排序递归栈空间（Python 去重排序为 O(n)）。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<vector<int>> findDisappearedNumbers(vector<int>& nums, int lower, int upper) {
        // 对数组升序排序，便于按顺序检测区间空隙
        sort(nums.begin(), nums.end());
        vector<vector<int>> ans;
        int prev = lower - 1;
        for (int x : nums) {
            if (x < lower || x > upper) {
                continue;
            }
            // 当前元素与前驱之间存在未出现整数，记录缺失区间
            if (x - prev > 1) {
                ans.push_back({prev + 1, x - 1});
            }
            prev = x;
        }
        // 补全最后一个出现元素到 upper 之间的尾部缺失区间
        if (prev < upper) {
            ans.push_back({prev + 1, upper});
        }
        return ans;
    }
};
