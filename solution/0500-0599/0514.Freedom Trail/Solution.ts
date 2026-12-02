// ============================================================================
// 514. 自由之路 - 方法一：动态规划
//
// 【算法思路】
// 预处理 ring 中每个字母出现的所有下标列表 pos[c]。设 key 长 m、ring 长 n，定义 f[i][j] 为拼写完 key[0..i] 且指针恰好停在 ring[j] 处的最少总步数。
// 首字符从下标 0 旋转至 j 并确认，故 f[0][j] = min(j, n - j) + 1；对于 i >= 1，从上一字符的所有合法位置 k 转移：f[i][j] = min(f[i-1][k] + min(|j-k|, n - |j-k|) + 1)，答案为 f[m-1] 的最小值。
//
// 【图示推演】
// 以 ring = 「godding」(n = 7), key = 「gd」(m = 2) 为例：
// pos['g'] = [0, 6], pos['d'] = [2, 3]
// i=0 ('g'): f[0][0] = min(0, 7)+1 = 1, f[0][6] = min(6, 1)+1 = 2
// i=1 ('d'): j=2 由 k=0 转移得 1 + min(2, 5) + 1 = 4（最小），返回 4
//
// 【复杂度分析】
// 时间复杂度 O(m * n^2)，空间复杂度 O(m * n)。
// ============================================================================

function findRotateSteps(ring: string, key: string): number {
    const m: number = key.length;
    const n: number = ring.length;
    const pos: number[][] = Array.from({ length: 26 }, () => []);
    for (let i = 0; i < n; ++i) {
        // 收集 ring 中各字符对应的下标位置
        const j: number = ring.charCodeAt(i) - 'a'.charCodeAt(0);
        pos[j].push(i);
    }

    const f: number[][] = Array.from({ length: m }, () => Array(n).fill(1 << 30));
    for (const j of pos[key.charCodeAt(0) - 'a'.charCodeAt(0)]) {
        // 初始化拼出首字符且指针停在 j 的步数
        f[0][j] = Math.min(j, n - j) + 1;
    }

    for (let i = 1; i < m; ++i) {
        for (const j of pos[key.charCodeAt(i) - 'a'.charCodeAt(0)]) {
            for (const k of pos[key.charCodeAt(i - 1) - 'a'.charCodeAt(0)]) {
                // 枚举前驱位置 k 转移更新 f[i][j]，加上最小环形步长与确认键 1 步
                f[i][j] = Math.min(
                    f[i][j],
                    f[i - 1][k] + Math.min(Math.abs(j - k), n - Math.abs(j - k)) + 1,
                );
            }
        }
    }

    let ans: number = 1 << 30;
    for (const j of pos[key.charCodeAt(m - 1) - 'a'.charCodeAt(0)]) {
        ans = Math.min(ans, f[m - 1][j]);
    }
    return ans;
}
