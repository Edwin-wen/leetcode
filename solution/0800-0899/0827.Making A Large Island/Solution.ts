// ============================================================================
// 827. 最大人工岛 - 方法一：DFS 岛屿编号 + 枚举填海
// 【算法思路】
// 先遍历整个网格，用 DFS 给每座岛屿分配唯一编号 root（从 1 开始），在二维数组 p[i][j] 中记录每个陆地格子所属的岛屿编号，同时在 cnt[root] 中统计该岛屿的面积，并用最大单岛面积初始化答案 ans（处理全为 1 的情况）。
// 再遍历网格中每个值为 0 的水域格子，收集其上下左右四个相邻格子所属的岛屿编号放入哈希集合 s 去重（避免同一座岛屿被重复累加）。
// 将集合中所有相邻不同岛屿的面积相加再加 1（当前 0 变为 1），更新全局最大面积 ans。
// 【图示推演】
// 以 grid = [[1, 0], [0, 1]] 为例：
//   1. DFS 编号: (0,0) 属岛 1 (cnt[1]=1)，(1,1) 属岛 2 (cnt[2]=1)，初始 ans=1
//   2. 枚举 (0,1)=0: 四邻所属岛屿集合 s = {1, 2} -> 面积 = 1 + cnt[1] + cnt[2] = 3
//   3. 枚举 (1,0)=0: 四邻所属岛屿集合 s = {1, 2} -> 面积 = 3
//   最终返回 ans = 3。
// 【复杂度分析】
// 时间复杂度：O(n^2)，每个格子在 DFS 和枚举阶段各访问常数次。
// 空间复杂度：O(n^2)，用于岛屿编号矩阵 p、面积数组 cnt 和 DFS 递归栈。
// ============================================================================

function largestIsland(grid: number[][]): number {
    const n = grid.length;
    const p = Array.from({ length: n }, () => Array(n).fill(0));
    const cnt = Array(n * n + 1).fill(0);
    const dirs = [-1, 0, 1, 0, -1];
    let root = 0;
    let ans = 0;

    const dfs = (i: number, j: number): number => {
        // DFS 标记当前连通块编号并统计岛屿面积
        p[i][j] = root;
        cnt[root]++;
        for (let k = 0; k < 4; ++k) {
            const x = i + dirs[k];
            const y = j + dirs[k + 1];
            if (x >= 0 && x < n && y >= 0 && y < n && grid[x][y] === 1 && p[x][y] === 0) {
                dfs(x, y);
            }
        }
        return cnt[root];
    };

    for (let i = 0; i < n; ++i) {
        for (let j = 0; j < n; ++j) {
            if (grid[i][j] === 1 && p[i][j] === 0) {
                root++;
                // 为每座岛屿编号并用其面积初始化最大答案
                ans = Math.max(ans, dfs(i, j));
            }
        }
    }

    for (let i = 0; i < n; ++i) {
        for (let j = 0; j < n; ++j) {
            if (grid[i][j] === 0) {
                const s = new Set<number>();
                for (let k = 0; k < 4; ++k) {
                    const x = i + dirs[k];
                    const y = j + dirs[k + 1];
                    if (x >= 0 && x < n && y >= 0 && y < n) {
                        // 使用 Set 去重四邻的岛屿编号，累加面积加 1
                        s.add(p[x][y]);
                    }
                }
                let t = 1;
                for (const x of s) {
                    t += cnt[x];
                }
                ans = Math.max(ans, t);
            }
        }
    }
    return ans;
}
