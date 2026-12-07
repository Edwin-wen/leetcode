// ============================================================================
// 3528. 单位转换 I - 方法一：DFS
// 【算法思路】
// n 个单位由 n - 1 条从 0 可达的有向转换关系连接，构成一棵以 0 为根的有向树。
// 使用邻接表 g 存储每个源单位 s 到目标单位 t 的转换因子 w，从根节点 0（累计转换因子 mul = 1）出发进行深度优先搜索。
// 访问节点 s 时记录 ans[s] = mul，并递归访问所有子节点 t，传递 (mul * w) % (10^9 + 7)。
// 【图示推演】
// 以 conversions = [[0, 1, 2], [1, 2, 3]] 为例：
// 有向树结构：0 --(*2)--> 1 --(*3)--> 2
// 1. dfs(0, 1): ans[0] = 1
// 2. dfs(1, 1*2=2): ans[1] = 2
// 3. dfs(2, 2*3=6): ans[2] = 6 -> 返回 [1, 2, 6]
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为单位数量，每个节点与每条边各访问一次。
// 空间复杂度：O(n)，邻接表与递归调用栈均占用 O(n) 空间。
// ============================================================================

function baseUnitConversions(conversions: number[][]): number[] {
    const mod = BigInt(1e9 + 7);
    const n = conversions.length + 1;
    const g: { t: number; w: number }[][] = Array.from({ length: n }, () => []);
    for (const [s, t, w] of conversions) {
        // 构建有向树邻接表
        g[s].push({ t, w });
    }
    const ans: number[] = Array(n).fill(0);
    const dfs = (s: number, mul: number) => {
        // 记录单位 0 到当前单位 s 的转换值
        ans[s] = mul;
        for (const { t, w } of g[s]) {
            // 使用 BigInt 防止大整数乘法精度丢失后再取模
            dfs(t, Number((BigInt(mul) * BigInt(w)) % mod));
        }
    };
    dfs(0, 1);
    return ans;
}
