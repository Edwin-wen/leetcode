// ============================================================================
// 39. 组合总和 - 方法二：排序 + 剪枝 + 回溯（写法二）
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
