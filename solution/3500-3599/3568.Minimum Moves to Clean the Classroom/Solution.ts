// ============================================================================
// 3568. 清理教室的最少移动 - 方法一：状态压缩 BFS
// 【算法思路】
// 由于垃圾数量 cnt 较小，可用二进制掩码 mask 表示尚未收集的垃圾集合（初始全 1，收集完为 0）。
// 将状态定义为四元组 (i, j, cur_energy, mask)，使用分层 BFS 按步数扩展：遇到障碍 「X」 跳过，遇到重置点 「R」 恢复满能量 energy，否则能量减 1；遇到垃圾 「L」 则将对应位清零。
// 【图示推演】
// 以 classroom = [「S.」, 「XL」], energy = 2 为例（垃圾 (1,1) 编号 0，初始 mask = 1）：
// 步数 0: 状态 (0, 0, e=2, mask=1)
// 步数 1: (0,0) 向右 -> (0, 1, e=1, mask=1)（向下为 「X」 不可达）
// 步数 2: (0,1) 向下 -> (1, 1, e=0, mask=0)，mask == 0 触发返回，最少移动 2 次。
// 【复杂度分析】
// 时间复杂度：O(m · n · energy · 2^cnt)，每个状态最多入队一次。
// 空间复杂度：O(m · n · energy · 2^cnt)，用于四维访问标记数组与 BFS 队列。
// ============================================================================

function minMoves(classroom: string[], energy: number): number {
    const m = classroom.length;
    const n = classroom[0].length;
    const d: number[][] = Array.from({ length: m }, () => Array(n).fill(0));
    let x = 0;
    let y = 0;
    let cnt = 0;
    for (let i = 0; i < m; ++i) {
        for (let j = 0; j < n; ++j) {
            const c = classroom[i][j];
            if (c === 'S') {
                x = i;
                y = j;
            } else if (c === 'L') {
                // 为每个垃圾格分配编号用于位掩码
                d[i][j] = cnt++;
            }
        }
    }
    if (cnt === 0) {
        return 0;
    }
    // 使用 Uint8Array 构建四维访问标记表
    const vis = Array.from({ length: m }, () =>
        Array.from({ length: n }, () =>
            Array.from({ length: energy + 1 }, () => new Uint8Array(1 << cnt)),
        ),
    );
    // 起点以满能量和全 1 垃圾掩码入队
    let q: number[][] = [[x, y, energy, (1 << cnt) - 1]];
    vis[x][y][energy][(1 << cnt) - 1] = 1;
    const dirs = [-1, 0, 1, 0, -1];
    let ans = 0;
    while (q.length) {
        const t = q;
        q = [];
        for (const [i, j, curEnergy, mask] of t) {
            // 所有垃圾均已收集，返回当前步数
            if (mask === 0) {
                return ans;
            }
            if (curEnergy <= 0) {
                continue;
            }
            for (let k = 0; k < 4; ++k) {
                const nx = i + dirs[k];
                const ny = j + dirs[k + 1];
                if (nx >= 0 && nx < m && ny >= 0 && ny < n && classroom[nx][ny] !== 'X') {
                    // 踩到重置格 R 恢复满能量，否则消耗 1 单位能量
                    const nxtEnergy = classroom[nx][ny] === 'R' ? energy : curEnergy - 1;
                    let nxtMask = mask;
                    if (classroom[nx][ny] === 'L') {
                        // 踩到垃圾格 L 时清除对应二进制位
                        nxtMask &= ~(1 << d[nx][ny]);
                    }
                    if (!vis[nx][ny][nxtEnergy][nxtMask]) {
                        vis[nx][ny][nxtEnergy][nxtMask] = 1;
                        q.push([nx, ny, nxtEnergy, nxtMask]);
                    }
                }
            }
        }
        ++ans;
    }
    return -1;
}
