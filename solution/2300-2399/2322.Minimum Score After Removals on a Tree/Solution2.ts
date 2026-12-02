// ============================================================================
// 2322. 从树中删除边的最小分数 - 方法二：显式栈 + 子树异或和
// 【算法思路】
// 整体枚举策略与方法一相同：先求整树异或和 s，再枚举第一条被删边 (i, j)，先算含 i 连通块异或和 s1，再枚举块内第二条被删边更新三块极差。
// 为避免链状树上递归 DFS 栈溢出，使用显式栈模拟后序遍历，栈中存放三元组 (节点, 父节点, 状态)。
// 状态 0 时压入自身退出标记 (状态 1) 及所有子节点；状态 1 时子节点子树异或均已就绪，汇总当前子树异或并更新答案。
// 【图示推演】
// 显式栈后序模拟: 弹出 (i, fa, 0) -> 压入 (i, fa, 1) 与子 (j, i, 0)
// 当 (i, fa, 1) 弹出时，所有子节点 sub[j] 已计算完毕
// 汇总 sub[i] = nums[i] ^ XOR(sub[j])，在第二遍遍历中以 s2 = sub[j] 更新极差
// 【复杂度分析】
// 时间复杂度：O(n^2)，枚举 2(n-1) 条有向边，每次显式栈遍历 O(n)。
// 空间复杂度：O(n)，邻接表、sub 数组与显式栈均占 O(n) 空间。
// ============================================================================

function minimumScore(nums: number[], edges: number[][]): number {
    const n = nums.length;
    const g: number[][] = Array.from({ length: n }, () => []);
    for (const [a, b] of edges) {
        g[a].push(b);
        g[b].push(a);
    }
    const s = nums.reduce((a, b) => a ^ b, 0);
    const componentXor = (root: number, ban: number): number => {
        const sub = Array(n).fill(0);
        const stk: number[][] = [[root, ban, 0]];
        while (stk.length) {
            const [i, fa, state] = stk.pop()!;
            if (state === 0) {
                // 显式栈后序模拟：状态 0 压入状态 1 标记后再压子节点
                stk.push([i, fa, 1]);
                for (const j of g[i]) {
                    if (j !== fa) {
                        stk.push([j, i, 0]);
                    }
                }
            } else {
                let res = nums[i];
                for (const j of g[i]) {
                    if (j !== fa) {
                        res ^= sub[j];
                    }
                }
                sub[i] = res;
            }
        }
        return sub[root];
    };
    const collect = (root: number, ban: number, s1: number): number => {
        let ans = Number.MAX_SAFE_INTEGER;
        const sub = Array(n).fill(0);
        const stk: number[][] = [[root, ban, 0]];
        while (stk.length) {
            const [i, fa, state] = stk.pop()!;
            if (state === 0) {
                stk.push([i, fa, 1]);
                for (const j of g[i]) {
                    if (j !== fa) {
                        stk.push([j, i, 0]);
                    }
                }
            } else {
                let res = nums[i];
                for (const j of g[i]) {
                    if (j !== fa) {
                        const s2 = sub[j];
                        res ^= s2;
                        // 状态 1 时子树异或 s2 就绪，计算三块极差更新答案
                        const mx = Math.max(s ^ s1, s2, s1 ^ s2);
                        const mn = Math.min(s ^ s1, s2, s1 ^ s2);
                        ans = Math.min(ans, mx - mn);
                    }
                }
                sub[i] = res;
            }
        }
        return ans;
    };
    let ans = Number.MAX_SAFE_INTEGER;
    for (let i = 0; i < n; ++i) {
        for (const j of g[i]) {
            // 枚举第一条被删边 (i, j)，先求 s1 再枚举第二条边
            const s1 = componentXor(i, j);
            ans = Math.min(ans, collect(i, j, s1));
        }
    }
    return ans;
}
