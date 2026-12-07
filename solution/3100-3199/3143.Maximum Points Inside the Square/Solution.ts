// ============================================================================
// 3143. 正方形中的最多点数 - 方法一：哈希表 + 排序
//
// 【算法思路】
// 以原点为中心、边平行于坐标轴的正方形，其半边长为 d 时，能包含所有满足 max(|x|, |y|) <= d 的点（切比雪夫距离）。
// 按切比雪夫距离 key = max(|x|, |y|) 将所有点分桶并按 key 从小到大遍历：每层依次检查该层所有点的标签是否已在之前或本层出现过，若出现重复则该层及更大正方形均不合法，立即返回已累计点数；否则将本层点数全部计入答案。
//
// 【图示推演】
// 示例：points = [[2,2],[-1,-2],[-4,4],[-3,1],[3,-3]], s = 「abdca」
//   按切比雪夫距离 max(|x|,|y|) 分桶排序：
//     d = 2: 点 0 (「a」), 点 1 (「b」) -> 标签均未重复，vis={a,b}，ans = 2
//     d = 3: 点 3 (「c」), 点 4 (「a」) -> 「a」 已在 vis 中，冲突！立即返回 ans = 2
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，按切比雪夫距离排序或有序映射插入耗时 O(n log n)，n 为点数。
// 空间复杂度：O(n)，用于按距离分桶存储所有点的下标。
// ============================================================================

function maxPointsInsideSquare(points: number[][], s: string): number {
    const n = points.length;
    const g: Map<number, number[]> = new Map();
    for (let i = 0; i < n; ++i) {
        const [x, y] = points[i];
        // 计算切比雪夫距离作为包含该点的最小正方形半边长
        const key = Math.max(Math.abs(x), Math.abs(y));
        if (!g.has(key)) {
            g.set(key, []);
        }
        g.get(key)!.push(i);
    }
    // 对所有半边长升序排序，逐层检查
    const keys = Array.from(g.keys()).sort((a, b) => a - b);
    const vis: boolean[] = Array(26).fill(false);
    let ans = 0;
    for (const key of keys) {
        const idx = g.get(key)!;
        for (const i of idx) {
            const j = s.charCodeAt(i) - 'a'.charCodeAt(0);
            // 一旦出现重复标签即终止扩张并返回已有点数
            if (vis[j]) {
                return ans;
            }
            vis[j] = true;
        }
        ans += idx.length;
    }
    return ans;
}
