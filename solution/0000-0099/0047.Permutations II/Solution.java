// clang-format off
// ============================================================================
// 47. 全排列 II - 方法一：排序 + 回溯
//
// 【题目描述】
// 给定一个可包含重复数字的序列 nums ，按任意顺序 返回所有不重复的全排列。
//
// 示例 1：
//
// 输入：nums = [1,1,2]
// 输出：
// [[1,1,2],
// [1,2,1],
// [2,1,1]]
//
// 示例 2：
//
// 输入：nums = [1,2,3]
// 输出：[[1,2,3],[1,3,2],[2,1,3],[2,3,1],[3,1,2],[3,2,1]]
//
// 提示：
//
// - 1 <= nums.length <= 8
//
// - -10 <= nums[i] <= 10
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
    private List<List<Integer>> ans = new ArrayList<>();
    private List<Integer> t = new ArrayList<>();
    private int[] nums;
    private boolean[] vis;

    public List<List<Integer>> permuteUnique(int[] nums) {
        // 排序使相等数字相邻，以便按从左到右顺序约束去重
        Arrays.sort(nums);
        this.nums = nums;
        vis = new boolean[nums.length];
        dfs(0);
        return ans;
    }

    private void dfs(int i) {
        if (i == nums.length) {
            ans.add(new ArrayList<>(t));
            return;
        }
        for (int j = 0; j < nums.length; ++j) {
            // 剪枝条件：前一个相同值未在当前路径中，说明同层已枚举过该值，跳过以防重复
            if (vis[j] || (j > 0 && nums[j] == nums[j - 1] && !vis[j - 1])) {
                continue;
            }
            t.add(nums[j]);
            vis[j] = true;
            dfs(i + 1);
            // 回溯阶段恢复 vis[j] 并移除末尾元素
            vis[j] = false;
            t.remove(t.size() - 1);
        }
    }
}