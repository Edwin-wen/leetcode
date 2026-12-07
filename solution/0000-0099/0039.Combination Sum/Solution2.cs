// ============================================================================
// 39. 组合总和 - 方法二：排序 + 剪枝 + 回溯（写法二）
//
// 【题目描述】
// 给你一个 无重复元素 的整数数组 candidates 和一个目标整数 target ，找出 candidates 中可以使数字和为目标数 target 的 所有 不同组合 ，并以列表形式返回。你可以按 任意顺序 返回这些组合。
//
// candidates 中的 同一个 数字可以 无限制重复被选取 。如果至少一个数字的被选数量不同，则两种组合是不同的。
//
// 对于给定的输入，保证和为 target 的不同组合数少于 150 个。
//
// 示例 1：
//
// 输入：candidates = [2,3,6,7], target = 7
// 输出：[[2,2,3],[7]]
// 解释：
// 2 和 3 可以形成一组候选，2 + 2 + 3 = 7 。注意 2 可以使用多次。
// 7 也是一个候选， 7 = 7 。
// 仅有这两种组合。
//
// 示例 2：
//
// 输入: candidates = [2,3,5], target = 8
// 输出: [[2,2,2,2],[2,3,3],[3,5]]
//
// 示例 3：
//
// 输入: candidates = [2], target = 1
// 输出: []
//
// 提示：
//
// - 1 <= candidates.length <= 30
//
// - 2 <= candidates[i] <= 40
//
// - candidates 的所有元素 互不相同
//
// - 1 <= target <= 40
//
// 【算法思路】
// 先将 candidates 升序排序。不同于多叉循环枚举下一个选谁，本写法对当前下标 i 采用「选或不选」的二叉树展开方式。
// 在 dfs(i, s) 中：若 s == 0 则收集合法路径；若 i >= n 或 s < candidates[i] 则无法继续凑出 s，直接剪枝返回。
// 否则分两支递归：1) 跳过当前数，调用 dfs(i + 1, s)；2) 选取当前数（可无限复用），加入路径后调用 dfs(i, s - candidates[i])，回溯弹出。
//
// 【图示推演】
// candidates = [2, 3, 7], target = 7
//   dfs(0, 7)
//   ├─ 不选 2 -> dfs(1, 7) -> ... -> 不选 3 -> dfs(2, 7) -> 选 7 -> [7]
//   └─ 选 2   -> dfs(0, 5) -> 选 2 -> dfs(0, 3) -> 不选 2 -> dfs(1, 3) -> 选 3 -> [2, 2, 3]
//
// 【复杂度分析】
// 时间复杂度：O(n * 2^n)（受排序剪枝影响，实际访问状态数远小于指数上界）。
// 空间复杂度：O(target)（递归深度与路径长度受目标值限制）。
// ============================================================================

public class Solution {
    private List<IList<int>> ans = new List<IList<int>>();
    private List<int> t = new List<int>();
    private int[] candidates;

    public IList<IList<int>> CombinationSum(int[] candidates, int target) {
        // 排序后即可利用大小关系剪枝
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
        // 下标越界或当前值已大于剩余目标 s，直接剪枝返回
        if (i >= candidates.Length || s < candidates[i]) {
            return;
        }
        // 分支一：跳过当前元素，决策下一个下标
        dfs(i + 1, s);
        t.Add(candidates[i]);
        // 分支二：选用当前元素并扣减 s，下标保持 i 以便重复选取
        dfs(i, s - candidates[i]);
        t.RemoveAt(t.Count - 1);
    }
}
