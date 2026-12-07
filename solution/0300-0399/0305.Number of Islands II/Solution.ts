// ============================================================================
// 305. 岛屿数量 II - 方法一：并查集动态维护连通分量
//
// 【题目描述】
// 给你一个大小为 m x n 的二维二进制网格 grid 。网格表示一个地图，其中，0 表示水，1 表示陆地。最初，grid 中的所有单元格都是水单元格（即，所有单元格都是 0）。
//
// 可以通过执行 addLand 操作，将某个位置的水转换成陆地。给你一个数组 positions ，其中 positions[i] = [r_i, c_i] 是要执行第 i 次操作的位置 (r_i, c_i) 。
//
// 返回一个整数数组 answer ，其中 answer[i] 是将单元格 (r_i, c_i) 转换为陆地后，地图中岛屿的数量。
//
// 岛屿 的定义是被「水」包围的「陆地」，通过水平方向或者垂直方向上相邻的陆地连接而成。你可以假设地图网格的四边均被无边无际的「水」所包围。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：m = 3, n = 3, positions = [[0,0],[0,1],[1,2],[2,1]]
// 输出：[1,1,2,3]
// 解释：
// 起初，二维网格 grid 被全部注入「水」。（0 代表「水」，1 代表「陆地」）
// - 操作 #1：addLand(0, 0) 将 grid[0][0] 的水变为陆地。此时存在 1 个岛屿。
// - 操作 #2：addLand(0, 1) 将 grid[0][1] 的水变为陆地。此时存在 1 个岛屿。
// - 操作 #3：addLand(1, 2) 将 grid[1][2] 的水变为陆地。此时存在 2 个岛屿。
// - 操作 #4：addLand(2, 1) 将 grid[2][1] 的水变为陆地。此时存在 3 个岛屿。
//
// 示例 2：
//
// 输入：m = 1, n = 1, positions = [[0,0]]
// 输出：[1]
//
// 提示：
//
// - 1 <= m, n, positions.length <= 10^4
//
// - 1 <= m * n <= 10^4
//
// - positions[i].length == 2
//
// - 0 <= r_i < m
//
// - 0 <= c_i < n
//
// 进阶：你可以设计一个时间复杂度 O(k log(mn)) 的算法解决此问题吗？（其中 k == positions.length）
//
// 【算法思路】
// 网格初始全为水，随着 addLand 操作逐步将坐标 (i, j) 变成陆地，需要实时返回当前岛屿连通块数量 cnt。
// 使用并查集（带路径压缩与按集合大小合并）维护所有陆地格子（将二维坐标 (i, j) 映射为一维编号 i * n + j）。
// 每次操作处理坐标 (i, j)：
// 1. 若 grid[i][j] 已是陆地，则重复添加不改变连通结构，直接记录当前 cnt；
// 2. 否则标记 grid[i][j] = 1，新陆地自成一岛令 cnt++，随后检查上下左右四个邻居：若邻格在界内且也是陆地，尝试用并查集合并两者；每成功合并两个原本不同的连通块，岛屿数 cnt--。
//
// 【图示推演】
// 示例：m = 3, n = 3, positions = [[0,0], [0,1], [1,2], [2,1]]
// add(0,0): cnt=1, 无陆地邻居 -> ans=[1]
// add(0,1): cnt=2, 邻格(0,0)是陆地且合并成功 -> cnt=1 -> ans=[1, 1]
// add(1,2): cnt=2, 四邻无陆地 -> ans=[1, 1, 2]
// add(2,1): cnt=3, 四邻无陆地 -> ans=[1, 1, 2, 3]
//
// 【复杂度分析】
// - 时间复杂度：O(k * α(mn))，k 为 positions 长度，每次最多触发 4 次并查集操作，α 为反阿克曼函数。
// - 空间复杂度：O(mn)，网格标记数组与并查集父指针、大小数组均需 O(mn) 空间。
// ============================================================================

class UnionFind {
    p: number[];
    size: number[];
    constructor(n: number) {
        this.p = Array(n)
            .fill(0)
            .map((_, i) => i);
        this.size = Array(n).fill(1);
    }

    find(x: number): number {
        // 路径压缩查找根节点
        if (this.p[x] !== x) {
            this.p[x] = this.find(this.p[x]);
        }
        return this.p[x];
    }

    // 合并两个网格位置对应的岛屿集合
    union(a: number, b: number): boolean {
        const [pa, pb] = [this.find(a), this.find(b)];
        if (pa === pb) {
            return false;
        }
        if (this.size[pa] > this.size[pb]) {
            this.p[pb] = pa;
            this.size[pa] += this.size[pb];
        } else {
            this.p[pa] = pb;
            this.size[pb] += this.size[pa];
        }
        return true;
    }
}

function numIslands2(m: number, n: number, positions: number[][]): number[] {
    const grid: number[][] = Array.from({ length: m }, () => Array(n).fill(0));
    const uf = new UnionFind(m * n);
    const ans: number[] = [];
    const dirs: number[] = [-1, 0, 1, 0, -1];
    let cnt = 0;
    for (const [i, j] of positions) {
        // 如果 (i, j) 已是陆地则无需变更，直接记录 cnt
        if (grid[i][j]) {
            ans.push(cnt);
            continue;
        }
        grid[i][j] = 1;
        ++cnt;
        for (let k = 0; k < 4; ++k) {
            const [x, y] = [i + dirs[k], j + dirs[k + 1]];
            if (x < 0 || x >= m || y < 0 || y >= n || !grid[x][y]) {
                continue;
            }
            // 向四邻尝试合并连通块，成功合并一次则岛屿数减 1
            if (uf.union(i * n + j, x * n + y)) {
                --cnt;
            }
        }
        ans.push(cnt);
    }
    return ans;
}
