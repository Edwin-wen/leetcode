// ============================================================================
// 3311. 构造符合图结构的二维矩阵 - 方法一：按度数构造首行 + 逐行递推
// 【算法思路】
// 网格图中每个节点的度数直接刻画了其位置：度为 1 必为单列/单行网格的端点；若无度为 1 且无度为 4，则是两列（或两行）网格，两个相邻的度为 2 节点构成首行；否则存在内部 4 度点，从一个 2 度角出发沿度数 < 4 的边界点走到下一个 2 度角即得首行。
// 确定首行 row 后，后续每一行中每个格子正下方的节点恰好是上一行对应节点尚未访问过的唯一邻居，因此标记当前行已访问并逐行向下推导，即可在 O(n) 时间内构造出完整矩阵。
// 【图示推演】
// n = 9 (3x3 网格): 度为 2 的角点有 4 个，度为 3 的边点有 4 个，度为 4 的中心点有 1 个
// 构造首行: 从某 2 度角 8 出发 -> 沿度 < 4 的边走到 6 (度3) -> 到达另一 2 度角 3 => row = [8, 6, 3]
// 第 2 行: 分别取 8, 6, 3 未访问的唯一邻居 -> [7, 4, 2]
// 第 3 行: 分别取 7, 4, 2 未访问的唯一邻居 -> [1, 0, 5]
// 【复杂度分析】
// 时间复杂度：O(n)，网格图边数小于 2n，建图与逐行构造均为线性。
// 空间复杂度：O(n)，用于存储邻接表、访问标记和结果矩阵。
// ============================================================================

function constructGridLayout(n: number, edges: number[][]): number[][] {
    const g: number[][] = Array.from({ length: n }, () => []);
    for (const [u, v] of edges) {
        g[u].push(v);
        g[v].push(u);
    }

    const deg: number[] = Array(5).fill(-1);
    // 记录不同度数对应的代表节点
    for (let x = 0; x < n; x++) {
        deg[g[x].length] = x;
    }

    let row: number[] = [];
    // 按是否存在度为 1 或度为 4 的节点分三种情况构造首行
    if (deg[1] !== -1) {
        row.push(deg[1]);
    } else if (deg[4] === -1) {
        let x = deg[2];
        for (const y of g[x]) {
            if (g[y].length === 2) {
                row.push(x, y);
                break;
            }
        }
    } else {
        let x = deg[2];
        row.push(x);
        let pre = x;
        x = g[x][0];
        while (g[x].length > 2) {
            row.push(x);
            for (const y of g[x]) {
                if (y !== pre && g[y].length < 4) {
                    pre = x;
                    x = y;
                    break;
                }
            }
        }
        row.push(x);
    }

    const ans: number[][] = [row];
    const vis: boolean[] = Array(n).fill(false);
    const rowSize = row.length;

    // 逐行递推：每个节点未访问的邻居即为下一行对应位置的节点
    for (let i = 0; i < Math.floor(n / rowSize) - 1; i++) {
        for (const x of row) {
            vis[x] = true;
        }
        const nxt: number[] = [];
        for (const x of row) {
            for (const y of g[x]) {
                if (!vis[y]) {
                    nxt.push(y);
                    break;
                }
            }
        }
        ans.push(nxt);
        row = nxt;
    }

    return ans;
}
