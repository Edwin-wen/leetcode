// ============================================================================
// 947. 移除最多的同行或同列石头 - 方法三：广度优先搜索
// 【算法思路】
// 将同行或同列的石头之间连一条无向边，构建邻接表。每个连通分量最终只能保留 1 块石头，因此答案为总石头数减去连通分量个数。
// 维护未访问石头集合 set，每次从未访问集合中取一块石头出发做 BFS，将其所在连通块的所有石头标记并移出 set，每完成一次 BFS 连通分量数加 1（即 ans 减 1）。
// 【图示推演】
// 例：stones = [[0,0], [0,2], [1,1], [2,0], [2,2]]（共 5 块）
// 建图后：{0, 1, 3, 4} 互相连通，{2} 独立
// 第 1 次 BFS 访问 {0,1,3,4} -> ans 从 5 减为 4
// 第 2 次 BFS 访问 {2} -> ans 减为 3，最终返回 3。
// 【复杂度分析】
// 时间复杂度：O(n^2)，建图与遍历边。空间复杂度：O(n^2)，存储邻接表。
// ============================================================================

function removeStones(stones: number[][]): number {
    const n = stones.length;
    const g: number[][] = Array.from({ length: n }, () => []);

    for (let i = 0; i < n; i++) {
        const [y, x] = stones[i];
        for (let j = i + 1; j < n; j++) {
            // 同行或同列的石头之间连边建图
            if (y === stones[j][0] || x === stones[j][1]) {
                g[i].push(j);
                g[j].push(i);
            }
        }
    }

    const bfs = (i: number) => {
        const seen = new Set<number>();

        let q = [i];
        while (q.length) {
            const qNext: number[] = [];

            for (const i of q) {
                if (seen.has(i)) continue;
                seen.add(i);
                // BFS 扩展时将已访问石头从未访问集合中删除
                set.delete(i);
                qNext.push(...g[i]);
            }

            q = qNext;
        }
    };

    const set = new Set(Array.from({ length: n }, (_, i) => i));
    let ans = n;
    for (const i of set) {
        bfs(i);
        // 每个连通块保留 1 块石头，将 ans 减 1
        ans--;
    }

    return ans;
}
