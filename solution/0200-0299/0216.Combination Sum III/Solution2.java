// clang-format off
// ============================================================================
// 216. 组合总和 III - 方法二：剪枝 + 回溯（枚举下一位）
//
// 【算法思路】
// 与「选或不选」等价，但从组合树角度每次显式枚举下一个要加入组合的最小数字 j ∈ [i, 9]，避免出现顺序不同的重复组合。
// 若当前剩余和 s == 0 且路径长度等于 k，记录合法组合；若 i > 9、i > s 或路径已满 k 个数，立即剪枝返回。
// 循环中将 j 放入路径后递归 dfs(j + 1, s - j)，返回后弹出 j 进行回溯。
//
// 【图示推演】
// 例：k = 3, n = 7
//   root: 选 1 -> [1] (剩6): 选 2 -> [1,2] (剩4): 试 3 (剩1, 下层4>1剪枝), 试 4 -> [1,2,4] (剩0, 收录!)
//                            选 3 -> [1,3] (剩3): 试 4 (4>3 剪枝)
//         选 2 -> [2] (剩5): 选 3 -> [2,3] (剩2, 下层4>2剪枝)
//   最终唯一解为 [[1, 2, 4]]
//
// 【复杂度分析】
// 时间复杂度：O(k · C(9, k))，组合搜索树叶子节点总数受限于 C(9, k)。
// 空间复杂度：O(k)，回溯路径和递归栈深度不超过 k。
// ============================================================================
// clang-format on

class Solution {
    private List<List<Integer>> ans = new ArrayList<>();
    private List<Integer> t = new ArrayList<>();
    private int k;

    public List<List<Integer>> combinationSum3(int k, int n) {
        this.k = k;
        dfs(1, n);
        return ans;
    }

    private void dfs(int i, int s) {
        if (s == 0) {
            if (t.size() == k) {
                ans.add(new ArrayList<>(t));
            }
            return;
        }
        // 数字越界或剩余和小于当前最小数 i 时剪枝
        if (i > 9 || i > s || t.size() >= k) {
            return;
        }
        // 循环枚举下一个数 j 并从 j + 1 向下递归
        for (int j = i; j <= 9; ++j) {
            t.add(j);
            dfs(j + 1, s - j);
            // 撤销当前选择以探索下一个分支
            t.remove(t.size() - 1);
        }
    }
}