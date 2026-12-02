// ============================================================================
// 216. 组合总和 III - 方法一：剪枝 + 回溯（选或不选）
//
// 【算法思路】
// 在数字 1 到 9 中选出 k 个互不相同的数字使其和为 n，可按数字从小到大做二叉决策（选当前数 i 或跳过当前数 i）。
// 设计 dfs(i, s) 表示当前考虑到数字 i、剩余需要凑出的和为 s、当前已选路径为 t。
// 剪枝条件：当 s == 0 时仅在 len(t) == k 时收集答案；若 i > 9、i > s（后续数字更大，不可能再凑出 s）或已选个数达到 k 时直接剪枝返回。
//
// 【图示推演】
// 例：k = 3, n = 7（搜索部分分支）
//   dfs(1, 7): 选 1 -> dfs(2, 6): 选 2 -> dfs(3, 4): 选 3 -> dfs(4, 1) (4>1 剪枝)
//                                                不选 3 -> dfs(4, 4): 选 4 -> s=0, len=3 -> 收集 [1,2,4]
//              不选 1 -> dfs(2, 7) ...（继续搜索其余合法组合）
//
// 【复杂度分析】
// 时间复杂度：O(k · C(9, k))，至多枚举到合法组合规模，拷贝单次路径耗时 O(k)。
// 空间复杂度：O(k)，递归栈深度与路径列表长度均不超过 9（剪枝后路径长不超过 k）。
// ============================================================================

public class Solution {
    private List<IList<int>> ans = new List<IList<int>>();
    private List<int> t = new List<int>();
    private int k;

    public IList<IList<int>> CombinationSum3(int k, int n) {
        this.k = k;
        dfs(1, n);
        return ans;
    }

    private void dfs(int i, int s) {
        if (s == 0) {
            if (t.Count == k) {
                ans.Add(new List<int>(t));
            }
            return;
        }
        // 若后续最小可选数字 i 已超过剩余和 s，或数量已满 k，直接剪枝
        if (i > 9 || i > s || t.Count >= k) {
            return;
        }
        // 选择当前数字 i 并进入下一层递归
        t.Add(i);
        dfs(i + 1, s - i);
        // 回溯恢复现场，再尝试不选 i 的分支
        t.RemoveAt(t.Count - 1);
        dfs(i + 1, s);
    }
}
