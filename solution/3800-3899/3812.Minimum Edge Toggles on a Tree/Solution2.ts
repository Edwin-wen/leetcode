// ============================================================================
// 3812. 翻转树上最少边 - 方法二：显式栈
// 【算法思路】
// 当树退化为长度为 10^5 的长链时，递归 DFS 可能触发栈溢出，因此使用显式栈模拟后序遍历。
// 栈中存放三元组 (a, fa, state)：state=0 表示首次进入节点，先压回 (a, fa, 1) 作为离开标记，再将所有子节点以 state=0 压栈。
// state=1 表示子树已全部处理完毕，此时汇总各子节点的 need[b]：若为真则记录边下标并将当前需求 rev 取反，最终写入 need[a]。
// 【图示推演】
// 示例：0 -(e0)- 1 -(e1)- 2, start = 「010」, target = 「100」
//   入栈顺序：(0,-1,0) -> 展开为 (0,-1,1), (1,0,0) -> 展开为 (0,-1,1), (1,0,1), (2,1,0)
//   弹出 (2,1,0)->(2,1,1): need[2] = ('0'!='0') = false
//   弹出 (1,0,1): 子节点 2 无需翻转，need[1] = ('1'!='0') = true
//   弹出 (0,-1,1): need[1]=true -> 选边 e0，rev 由 true 取反为 false -> need[0]=false
// 根节点 need[0] 为假，排序后返回 [0]
// 【复杂度分析】
// 时间复杂度：O(n log n)，空间复杂度：O(n)，其中 n 为树中节点数。
// ============================================================================

function minimumFlips(n: number, edges: number[][], start: string, target: string): number[] {
    const g: number[][][] = Array.from({ length: n }, () => []);
    for (let i = 0; i < n - 1; i++) {
        const [a, b] = edges[i];
        g[a].push([b, i]);
        g[b].push([a, i]);
    }
    const ans: number[] = [];
    const need: boolean[] = Array(n).fill(false);
    const stk: number[][] = [[0, -1, 0]];
    while (stk.length) {
        const [a, fa, state] = stk.pop()!;
        if (state === 0) {
            // 首次入栈时先压入离开标记 1，再压入全部子节点
            stk.push([a, fa, 1]);
            for (const [b] of g[a]) {
                if (b !== fa) {
                    stk.push([b, a, 0]);
                }
            }
        } else {
            let rev = start[a] !== target[a];
            for (const [b, i] of g[a]) {
                // 离开阶段若子节点 need[b] 为真，则收集边 i 并取反 rev
                if (b !== fa && need[b]) {
                    ans.push(i);
                    rev = !rev;
                }
            }
            need[a] = rev;
        }
    }
    // 根节点需求未清零时返回 [-1]
    if (need[0]) {
        return [-1];
    }
    ans.sort((x, y) => x - y);
    return ans;
}
