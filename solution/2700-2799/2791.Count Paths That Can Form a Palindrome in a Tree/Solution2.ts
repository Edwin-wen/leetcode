// ============================================================================
// 2791. 树中可以形成回文的路径数 - 方法二：显式栈 + 状态压缩 + 哈希表
//
// 【算法思路】
// 与方法一的状态压缩与哈希表计数原理相同，用 26 位二进制掩码表示根到当前节点的字母奇偶性。
// 为避免树退化为链时递归 DFS 导致栈溢出，改用显式栈进行先序遍历。
// 每次出栈一个节点 (i, xor)，遍历其子节点计算新掩码 x，先查询哈希表累加合法配对数，再更新哈希表并将子节点入栈。
//
// 【图示推演】
// 初始: stk = [(0, 0)], cnt = {0: 1}
// 出栈 (0, 0) -> 处理子节点 1(mask=c), 2(mask=a)，查表累加并入栈
// 出栈 (2, a) -> 处理子节点 5(mask=ac)，匹配相同或仅差 1 位的已访问掩码
// 每对节点恰好在后访问者入库前被统计一次，顺序不影响总和
//
// 【复杂度分析】
// 时间复杂度 O(n * |Sigma|)，空间复杂度 O(n)，其中 n 为节点数，|Sigma| = 26 为字母表大小。
// ============================================================================

function countPalindromePaths(parent: number[], s: string): number {
    const n = parent.length;
    const g: [number, number][][] = Array.from({ length: n }, () => []);
    for (let i = 1; i < n; ++i) {
        // 建图并把边上的字母转为对应的 26 位二进制掩码
        g[parent[i]].push([i, 1 << (s.charCodeAt(i) - 97)]);
    }
    const cnt: Map<number, number> = new Map();
    cnt.set(0, 1);
    let ans = 0;
    // 使用显式栈模拟先序遍历，避免深递归栈溢出
    const stk: [number, number][] = [[0, 0]];
    while (stk.length) {
        const [i, xor] = stk.pop()!;
        for (const [j, v] of g[i]) {
            // 异或当前边权，得到根到子节点的路径奇偶掩码
            const x = xor ^ v;
            ans += cnt.get(x) || 0;
            for (let k = 0; k < 26; ++k) {
                // 枚举恰好有一位不同的掩码，累加可形成回文的路径数
                ans += cnt.get(x ^ (1 << k)) || 0;
            }
            cnt.set(x, (cnt.get(x) || 0) + 1);
            stk.push([j, x]);
        }
    }
    return ans;
}
