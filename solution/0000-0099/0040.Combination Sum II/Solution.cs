// ============================================================================
// 40. 组合总和 II - 方法一：排序 + 剪枝 + 回溯
//
// 【题目描述】
// 给定一个候选人编号的集合 candidates 和一个目标数 target ，找出 candidates 中所有可以使数字和为 target 的组合。
//
// candidates 中的每个数字在每个组合中只能使用 一次 。
//
// 注意：解集不能包含重复的组合。
//
// 示例 1:
//
// 输入: candidates = [10,1,2,7,6,1,5], target = 8,
// 输出:
// [
// [1,1,6],
// [1,2,5],
// [1,7],
// [2,6]
// ]
//
// 示例 2:
//
// 输入: candidates = [2,5,2,1,2], target = 5,
// 输出:
// [
// [1,2,2],
// [5]
// ]
//
// 提示:
//
// - 1 <= candidates.length <= 100
//
// - 1 <= candidates[i] <= 50
//
// - 1 <= target <= 30
//
// 【算法思路】
// 本题中每个元素在组合中至多使用一次，且 candidates 可能含重复数字。先对数组升序排序，使相同元素相邻并支持大小剪枝。
// 在 dfs(i, s) 中：若 s == 0 则收集路径；若 i >= n 或 s < candidates[i] 则剪枝返回。
// 遍历 j in [i, n)：若 j > i 且 candidates[j] == candidates[j - 1]，说明同一递归层中该值已搜索过，跳过以去重；选定后递归调用 dfs(j + 1, s - candidates[j])，保证同一元素不被复用。
//
// 【图示推演】
// candidates = [1, 1, 2, 5, 6, 7, 10], target = 8 (排序后)
//   层 i=0:
//     j=0 选 1 -> dfs(1, 7): 可用后一个 1 -> 凑出 [1, 1, 6], [1, 2, 5], [1, 7]
//     j=1 值仍为 1 (j > i 且 nums[1]==nums[0]) -> 同层跳过! 避免再出重复 [1, 2, 5]/[1, 7]
//     j=2 选 2 -> dfs(3, 6) -> 凑出 [2, 6]
//
// 【复杂度分析】
// 时间复杂度：O(n * 2^n)，每个元素至多选或不选，剪枝后实际搜索量远低于最坏上界。
// 空间复杂度：O(n)，递归栈与路径数组最大深度均为 n。
// ============================================================================

public class Solution {
    private List<IList<int>> ans = new List<IList<int>>();
    private List<int> t = new List<int>();
    private int[] candidates;

    public IList<IList<int>> CombinationSum2(int[] candidates, int target) {
        // 升序排列便于同层去重与单调剪枝
        Array.Sort(candidates);
        this.candidates = candidates;
        dfs(0, target);
        return ans;
    }

    private void dfs(int i, int s) {
        if (s == 0) {
            ans.Add(new List<int>(t));
            return;
        }
        // 越界或最小候选值超出剩余目标值时直接终止
        if (i >= candidates.Length || s < candidates[i]) {
            return;
        }
        for (int j = i; j < candidates.Length; ++j) {
            // 树层去重：同层遇到与前一项相等的元素直接跳过
            if (j > i && candidates[j] == candidates[j - 1]) {
                continue;
            }
            t.Add(candidates[j]);
            // 传参 j + 1 确保每个下标元素在当前组合中至多选用一次
            dfs(j + 1, s - candidates[j]);
            t.RemoveAt(t.Count - 1);
        }
    }
}
