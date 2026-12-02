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

function combinationSum(candidates: number[], target: number): number[][] {
    // 排序后可利用单调性及时剪枝
    candidates.sort((a, b) => a - b);
    const ans: number[][] = [];
    const t: number[] = [];
    const dfs = (i: number, s: number) => {
        if (s === 0) {
            ans.push(t.slice());
            return;
        }
        // 下标超出范围或当前值超过剩余和 s 时直接返回
        if (i >= candidates.length || s < candidates[i]) {
            return;
        }
        // 分支一：放弃当前元素，跳至 i + 1
        dfs(i + 1, s);
        t.push(candidates[i]);
        // 分支二：选择当前元素，下标维持 i 以支持重复选取
        dfs(i, s - candidates[i]);
        t.pop();
    };
    dfs(0, target);
    return ans;
}
