// ============================================================================
// 90. 子集 II - 方法一：排序 + DFS
//
// 【算法思路】
// 先对 nums 排序使相等元素相邻聚集。使用 DFS 枚举每个位置 i 的「选」或「不选」两条决策分支：先将 nums[i] 加入当前路径 t 并递归 i + 1。
// 回溯弹出 nums[i] 后进入「不选」分支时，必须循环跳过所有与 nums[i] 相等的后续位置再递归，从而规定相同元素只能从前到后连续选取前缀个数，杜绝相同多重集被重复生成。
//
// 【图示推演】
// 示例：nums = [1, 2, 2]
//             []
//        选1 /    ╲ 不选1
//        [1]        []
//     选2/ ╲不选2  选2/ ╲不选2(跳过所有2)
//   [1,2]  [1]    [2]   []
//   选2/ ╲不选2   选2/ ╲不选2
// [1,2,2] [1,2]  [2,2] [2]
// 叶节点收集到 6 个互异子集：[[1,2,2], [1,2], [1], [2,2], [2], []]
//
// 【复杂度分析】
// 时间复杂度：O(n * 2^n)，至多 2^n 个子集，每个拷贝耗时 O(n)；空间复杂度：O(n)，递归栈与路径缓存开销。
// ============================================================================

public class Solution {
    private IList<IList<int>> ans = new List<IList<int>>();
    private IList<int> t = new List<int>();
    private int[] nums;

    public IList<IList<int>> SubsetsWithDup(int[] nums) {
        // 排序以聚集相同元素，为去重剪枝提供前提
        Array.Sort(nums);
        this.nums = nums;
        Dfs(0);
        return ans;
    }

    private void Dfs(int i) {
        // 所有元素决策完毕，将当前路径快照加入结果集
        if (i >= nums.Length) {
            ans.Add(new List<int>(t));
            return;
        }
        t.Add(nums[i]);
        Dfs(i + 1);
        t.RemoveAt(t.Count - 1);
        // 若决定不选 nums[i]，则跳过后续所有相等元素再继续递归
        while (i + 1 < nums.Length && nums[i + 1] == nums[i]) {
            ++i;
        }
        Dfs(i + 1);
    }
}
