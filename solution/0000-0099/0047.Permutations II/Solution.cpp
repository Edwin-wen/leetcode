// clang-format off
// ============================================================================
// 47. 全排列 II - 方法一：排序 + 回溯
//
// 【算法思路】
// 当数组包含重复数字时，同一层位置选择相同数值会展开完全一致的子树，产生重复排列。
// 先对 nums 排序使相等数字相邻，再在回溯枚举第 i 位时施加剪枝：若 j > 0 且 nums[j] == nums[j - 1] 且 !vis[j - 1]，说明前一个相同数字在当前层刚被选过并已回溯，本次跳过即可保证相同值在同一层仅选一次。
//
// 【图示推演】
// 以排序后的 nums = [1(a), 1(b), 2] 为例：
// 第 0 层选 1(a) -> 展开 [1,1,2] 与 [1,2,1]，回溯后 vis = [F, F, F]
// 第 0 层枚举 1(b) 时：nums[1] == nums[0] 且 !vis[0] -> 剪枝跳过，避免重复展开
// 第 0 层选 2 -> 下一层先选 1(a) 得 [2,1,1]（再选 1(b) 时因 !vis[0] 再次剪枝）
//
// 【复杂度分析】
// 时间复杂度 O(n * n!)：最坏情况下元素互异，共有 n! 个排列，每个排列复制耗时 O(n)。
// 空间复杂度 O(n)：排序栈空间、递归深度、临时排列与标记数组均为 O(n)。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<vector<int>> permuteUnique(vector<int>& nums) {
        // 先排序使重复元素相邻，为同层去重剪枝提供前提
        ranges::sort(nums);
        int n = nums.size();
        vector<vector<int>> ans;
        vector<int> t(n);
        vector<bool> vis(n);
        auto dfs = [&](this auto&& dfs, int i) {
            if (i == n) {
                ans.emplace_back(t);
                return;
            }
            for (int j = 0; j < n; ++j) {
                // 同层去重：若前一个相同值未被使用，说明它在当前层已展开过分支，直接跳过
                if (vis[j] || (j && nums[j] == nums[j - 1] && !vis[j - 1])) {
                    continue;
                }
                t[i] = nums[j];
                vis[j] = true;
                dfs(i + 1);
                // 递归返回后撤销 vis[j] 标记完成回溯
                vis[j] = false;
            }
        };
        dfs(0);
        return ans;
    }
};
