// ============================================================================
// 1519. 子树中标签相同的节点数 - 方法二：显式栈
// 【算法思路】
// 为避免树退化为长链时递归溢出，使用显式栈模拟后序遍历，栈元素为 (节点 i, 父节点 fa, 状态 state)。
// state == 0 表示首次进入：记录进入前计数 ans[i] -= cnt[k]，将 cnt[k] 自增 1，随后压入离开标记 (i, fa, 1) 及所有子节点 (j, i, 0)。
// state == 1 表示子树已遍历完毕：将最新计数加回 ans[i] += cnt[k]，差值即为子树内同标签节点数。
// 【图示推演】
// 以树 0(a)-2(a) 为例：
//   栈初始: [(0,-1,0)]
//   弹出 (0,-1,0): ans[0]=-0, cnt[a]=1, 压入 (0,-1,1), (2,0,0)
//   弹出 (2,0,0):  ans[2]=-1, cnt[a]=2, 压入 (2,0,1)
//   弹出 (2,0,1):  ans[2]+=2 -> 1; 弹出 (0,-1,1): ans[0]+=2 -> 2。
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点入栈、出栈各两次。
// 空间复杂度：O(n)，邻接表与显式栈最多存储 O(n) 个元素。
// ============================================================================

function countSubTrees(n: number, edges: number[][], labels: string): number[] {
    const g: number[][] = Array.from({ length: n }, () => []);
    for (const [a, b] of edges) {
        g[a].push(b);
        g[b].push(a);
    }
    const ans: number[] = Array(n).fill(0);
    const cnt: number[] = Array(26).fill(0);
    const stk: number[][] = [[0, -1, 0]];
    while (stk.length) {
        const [i, fa, state] = stk.pop()!;
        const k = labels.charCodeAt(i) - 97;
        if (state === 0) {
            // 进入节点前记录计数快照
            ans[i] -= cnt[k];
            cnt[k]++;
            // 压入离开标记，确保子节点先处理完毕
            stk.push([i, fa, 1]);
            for (const j of g[i]) {
                if (j !== fa) {
                    stk.push([j, i, 0]);
                }
            }
        } else {
            // 离开节点时加回最新计数，完成差值结算
            ans[i] += cnt[k];
        }
    }
    return ans;
}
