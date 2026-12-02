// ============================================================================
// 40. 组合总和 II - 方法二：排序 + 剪枝 + 回溯（写法二）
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

function combinationSum2(candidates: number[], target: number): number[][] {
    // 升序排列以便跳过重复值及剪枝
    candidates.sort((a, b) => a - b);
    const ans: number[][] = [];
    const t: number[] = [];
    const dfs = (i: number, s: number) => {
        if (s === 0) {
            ans.push(t.slice());
            return;
        }
        // 越界或剩余值小于 candidates[i] 时立即剪枝
        if (i >= candidates.length || s < candidates[i]) {
            return;
        }
        const x = candidates[i];
        t.push(x);
        // 选 x 后下标前移至 i + 1
        dfs(i + 1, s - x);
        t.pop();
        // 不选 x 则越过所有等于 x 的元素，避免产生重复组合
        while (i < candidates.length && candidates[i] === x) {
            ++i;
        }
        dfs(i, s);
    };
    dfs(0, target);
    return ans;
}
