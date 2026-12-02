// ============================================================================
// 733. 图像渲染 - 方法二：广度优先搜索 (BFS)
//
// 【算法思路】
// 先检查初始颜色 oc = image[sr][sc] 是否已等于 color，若相等直接返回避免死循环。
// 将起点 (sr, sc) 染色为 color 并入队，随后不断弹出队首坐标，检查上下左右四个邻居。
// 若邻居在网格范围内且颜色仍为 oc，则在入队前立刻将其染色为 color（入队即标记，防止同一格子被多次入队）。
//
// 【图示推演】
// image = [[1,1,1],[1,1,0],[1,0,1]], (1,1) 染 2 入队
// 第 1 层弹出 (1,1): 同色邻居 (0,1), (1,0) 染 2 入队
// 第 2 层弹出 (0,1),(1,0): 邻居 (0,0), (0,2), (2,0) 染 2 入队
// 第 3 层弹出剩余节点无新同色邻居，队列清空 -> [[2,2,2],[2,2,0],[2,0,1]]
//
// 【复杂度分析】
// 时间复杂度 O(mn)，空间复杂度 O(mn)（队列空间），其中 m、n 为图像行数和列数。
// ============================================================================

function floodFill(image: number[][], sr: number, sc: number, color: number): number[][] {
    // 起点颜色已是 color 时直接退出，防止重复扫描
    if (image[sr][sc] === color) {
        return image;
    }

    const oc = image[sr][sc];
    // 记录原色 oc 后立即把起点染成 color 并入队
    image[sr][sc] = color;

    const q: [number, number][] = [];
    q.push([sr, sc]);

    const dirs = [-1, 0, 1, 0, -1];
    const [m, n] = [image.length, image[0].length];

    while (q.length > 0) {
        const [a, b] = q.shift()!;
        for (let k = 0; k < 4; ++k) {
            const x = a + dirs[k];
            const y = b + dirs[k + 1];
            // 逐一探测四邻域，将同为原色 oc 的网格点入队并染成 color
            if (x >= 0 && x < m && y >= 0 && y < n && image[x][y] === oc) {
                q.push([x, y]);
                image[x][y] = color;
            }
        }
    }

    return image;
}
