// ============================================================================
// 3528. 单位转换 I - 方法二：显式栈
// 【算法思路】
// 转换关系构成以 0 为根的有向树，当树退化为链时递归 DFS 深度可达 n = 10^5，可能触发栈溢出。
// 改用显式栈迭代遍历，栈中保存二元组 (单位 s, 累计因子 mul)，初始压入 (0, 1)。
// 每次弹出栈顶 (s, mul)，写入 ans[s] = mul，再将 s 的所有后继 (t, (mul * w) % (10^9 + 7)) 压栈直至栈空。
// 【图示推演】
// 以 conversions = [[0, 1, 2], [1, 2, 3]] 为例：
// 1. 初始栈：[(0, 1)]
// 2. 弹出 (0, 1)：ans[0]=1，压入 (1, 2) -> 栈 [(1, 2)]
// 3. 弹出 (1, 2)：ans[1]=2，压入 (2, 6) -> 栈 [(2, 6)]
// 4. 弹出 (2, 6)：ans[2]=6，栈空结束 -> 返回 [1, 2, 6]
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点入栈、出栈各一次。
// 空间复杂度：O(n)，邻接表与显式栈占用 O(n) 空间。
// ============================================================================

function baseUnitConversions(conversions: number[][]): number[] {
    const mod = BigInt(1e9 + 7);
    const n = conversions.length + 1;
    const g: { t: number; w: number }[][] = Array.from({ length: n }, () => []);
    for (const [s, t, w] of conversions) {
        g[s].push({ t, w });
    }
    const ans: number[] = Array(n).fill(0);
    // 显式栈保存 [单位, 累计因子]，避免深递归栈溢出
    const stk: [number, number][] = [[0, 1]];
    while (stk.length) {
        const [s, mul] = stk.pop()!;
        // 记录当前弹出单位的转换结果
        ans[s] = mul;
        for (const { t, w } of g[s]) {
            // 利用 BigInt 精确计算累乘取模并压入后继节点
            stk.push([t, Number((BigInt(mul) * BigInt(w)) % mod)]);
        }
    }
    return ans;
}
