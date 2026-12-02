// ============================================================================
// 1631. 最小体力消耗路径 - 方法二：二分答案 + BFS
// 【算法思路】
// 若存在最大高度差不超过 h 的路径，则对任意更大阈值也必然存在，可行性关于 h 具有单调性。
// 在 [0, 10^6] 上二分体力消耗上限 mid：每次通过 BFS 仅沿高度差 <= mid 的边从 (0, 0) 搜索，若能到达 (m-1, n-1) 则收缩右边界 r = mid，否则收缩左边界 l = mid + 1。
// 【图示推演】
// 以 heights = [[1,2,2],[3,8,2],[5,3,5]] 为例：
// 二分试探 mid = 1：仅走差值 <= 1 的边无法到达 (2, 2) -> l = 2
// 二分试探 mid = 2：路径 (0,0)->(1,0)->(2,0)->(2,1)->(2,2) 差值均 <= 2 -> 可达，r = 2
// 区间收敛 l = r = 2 -> 返回 2
// 【复杂度分析】
// 时间复杂度：O(mn log M)，其中 M = 10^6 为高度差上界，二分 O(log M) 次，每次 BFS 耗时 O(mn)。
// 空间复杂度：O(mn)，BFS 队列与访问标记数组。
//
// 【语言实现说明】
// TypeScript 实现使用栈（q.pop()）进行迭代 DFS 检验连通性，与 BFS 同样在 O(mn) 内完成单次可行性判定。
// ============================================================================

function minimumEffortPath(heights: number[][]): number {
    const check = (h: number): boolean => {
        const m = heights.length;
        const n = heights[0].length;
        const vis: boolean[][] = Array.from({ length: m }, () => Array(n).fill(false));
        const dirs: number[] = [-1, 0, 1, 0, -1];
        const q: [number, number][] = [[0, 0]];
        vis[0][0] = true;

        while (q.length > 0) {
            // 使用栈进行迭代 DFS，检验高度差不超过 h 时能否到达终点
            const [i, j] = q.pop()!;
            if (i === m - 1 && j === n - 1) {
                return true;
            }

            for (let k = 0; k < 4; ++k) {
                const x = i + dirs[k];
                const y = j + dirs[k + 1];
                if (
                    x >= 0 &&
                    x < m &&
                    y >= 0 &&
                    y < n &&
                    !vis[x][y] &&
                    // 仅沿高度差不超过 h 的边扩展
                    Math.abs(heights[x][y] - heights[i][j]) <= h
                ) {
                    q.push([x, y]);
                    vis[x][y] = true;
                }
            }
        }
        return false;
    };

    let [l, r] = [0, 10 ** 6];
    while (l < r) {
        // 二分查找满足连通条件的最小阈值
        const mid = (l + r) >> 1;
        if (check(mid)) {
            r = mid;
        } else {
            l = mid + 1;
        }
    }
    return l;
}
