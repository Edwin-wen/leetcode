// ============================================================================
// 40. 组合总和 II - 方法二：排序 + 剪枝 + 回溯（写法二）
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
// 同样先对 candidates 升序排序，然后按「选或不选」的二叉树方式递归。
// 在 dfs(i, s) 中：s == 0 时收集合法路径；i >= n 或 s < candidates[i] 时剪枝返回。
// 设 x = candidates[i]：1) 若选 x，则加入路径并递归 dfs(i + 1, s - x)；2) 若不选 x，为避免后续再选到相同值造成重复组合，用循环跳过所有等于 x 的连续元素再递归 dfs(next_i, s)。
//
// 【图示推演】
// candidates = [1, 1, 2, 5], target = 8
//   dfs(0, 8), x = 1:
//     ├─ 选 x=1   -> dfs(1, 7) (允许下一层再决定是否选第二个 1)
//     └─ 不选 x=1 -> 跳过全部 1 到下标 2 -> dfs(2, 8) (避免后续再选第二个 1 重复)
//
// 【复杂度分析】
// 时间复杂度：O(n * 2^n)，排序 O(n log n)，剪枝后搜索规模远小于指数上界。
// 空间复杂度：O(n)，递归调用栈与临时路径占用空间均不超过 n。
// ============================================================================

public class Solution {
    private List<IList<int>> ans = new List<IList<int>>();
    private List<int> t = new List<int>();
    private int[] candidates;

    public IList<IList<int>> CombinationSum2(int[] candidates, int target) {
        // 先排序以聚拢相同数值并支持剪枝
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
        // 索引越界或当前数已超过剩余目标和时返回
        if (i >= candidates.Length || s < candidates[i]) {
            return;
        }
        int x = candidates[i];
        t.Add(x);
        // 分支一：选当前数 x 并递归到下一个下标 i + 1
        dfs(i + 1, s - x);
        t.RemoveAt(t.Count - 1);
        // 分支二：不选 x 时一并跳过所有值为 x 的元素，防止重复
        while (i < candidates.Length && candidates[i] == x) {
            ++i;
        }
        dfs(i, s);
    }
}
