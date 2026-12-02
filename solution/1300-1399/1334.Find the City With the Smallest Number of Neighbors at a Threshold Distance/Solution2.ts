// ============================================================================
// 1334. 阈值距离内邻居最少的城市 - 方法二：Floyd 算法
// 【算法思路】
// 使用 Floyd-Warshall 全源最短路算法，初始化邻接矩阵 g 并令 g[k][k] = 0，依次枚举中转点 k、起点 i、终点 j 进行松弛：g[i][j] = min(g[i][j], g[i][k] + g[k][j])。
// 求出任意两点间最短距离后，从编号 n-1 倒序向 0 统计每行不超过 distanceThreshold 的城市数，严格更小时更新答案。
// 【图示推演】
// 示例: n = 4, edges = [[0,1,3],[1,2,1],[1,3,4],[2,3,1]], threshold = 4
// Floyd 松弛后最短路矩阵:
// row 0: [0, 3, 4, 5] -> <=4 的个数为 3
// row 1: [3, 0, 1, 2] -> <=4 的个数为 4
// row 2: [4, 1, 0, 1] -> <=4 的个数为 4
// row 3: [5, 2, 1, 0] -> <=4 的个数为 3 -> 倒序遍历保留编号更大的 ans = 3
// 【复杂度分析】
// 时间复杂度：O(n^3)，三重循环完成全源最短路松弛。
// 空间复杂度：O(n^2)，存储全源最短距离矩阵 g。
// ============================================================================

function findTheCity(n: number, edges: number[][], distanceThreshold: number): number {
    const g: number[][] = Array.from({ length: n }, () => Array(n).fill(Infinity));
    for (const [f, t, w] of edges) {
        g[f][t] = g[t][f] = w;
    }
    // Floyd 三重循环更新全源最短距离矩阵
    for (let k = 0; k < n; ++k) {
        g[k][k] = 0;
        for (let i = 0; i < n; ++i) {
            for (let j = 0; j < n; ++j) {
                // 尝试通过中转点 k 缩短 i 到 j 的距离
                g[i][j] = Math.min(g[i][j], g[i][k] + g[k][j]);
            }
        }
    }

    let ans = n,
        cnt = n + 1;
    // 倒序统计阈值内可达数并维护最优城市编号
    for (let i = n - 1; i >= 0; --i) {
        const t = g[i].filter(x => x <= distanceThreshold).length;
        if (t < cnt) {
            cnt = t;
            ans = i;
        }
    }
    return ans;
}
