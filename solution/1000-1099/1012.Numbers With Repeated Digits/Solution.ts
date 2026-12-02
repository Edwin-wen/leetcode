// ============================================================================
// 1012. 至少有 1 位重复的数字 - 方法一：状态压缩 + 数位 DP
//
// 【算法思路】
// 正向直接统计有重复数字的个数较繁琐，利用补集思想改为统计 [1, n] 中各位数字互不相同的正整数个数 f(n)，再用 n - f(n) 即得答案。
// 将 n 转为十进制字符串 s，使用数位 DP 记忆化搜索 dfs(i, mask, lead, limit)：i 表示当前填到第 i 位，二进制掩码 mask 记录 0~9 已用过的数字，lead 标记是否仍处于前导零状态，limit 标记当前位是否受 s[i] 上界约束。
// 若处于前导零且当前位填 0，则保持 lead = true 且不更新 mask；否则只能选择 mask 中尚未出现过的数字，并在边界 i == len(s) 时非前导零计 1。
//
// 【图示推演】
// 以 n = 20 为例，s = 「20」，统计无重复数字个数：
// i=0: 填 0 (lead=true, limit=false) -> i=1 可填 0(前导零, 计0) 或 1..9(9个: 1..9)
// i=0: 填 1 (mask=0010, limit=false) -> i=1 可填除 1 外的 0,2..9(9个: 10,12..19)
// i=0: 填 2 (mask=0100, limit=true)  -> i=1 受限只能填 0 (1个: 20)
// 无重复数字总数 f(20) = 9 + 9 + 1 = 19，故至少 1 位重复的数为 20 - 19 = 1（即 11）。
//
// 【复杂度分析】
// 时间复杂度：O(m * 2^10 * 10)，其中 m = O(log n) 为 n 的十进制位数，状态数为 m * 1024，每位枚举最多 10 种数字。
// 空间复杂度：O(m * 2^10)，用于记忆化搜索缓存与递归栈。
// ============================================================================

function numDupDigitsAtMostN(n: number): number {
    const s = n.toString();
    const m = s.length;
    const f = Array.from({ length: m }, () => Array(1 << 10).fill(-1));

    const dfs = (i: number, mask: number, lead: boolean, limit: boolean): number => {
        // 边界条件：排除全前导零的 0，其余无重复数字方案计为 1
        if (i >= m) {
            return lead ? 0 : 1;
        }
        // 无前导零且不受限时读取记忆化数组 f[i][mask]
        if (!lead && !limit && f[i][mask] !== -1) {
            return f[i][mask];
        }
        const up = limit ? parseInt(s[i]) : 9;
        let ans = 0;
        for (let j = 0; j <= up; j++) {
            // 前导零填 0 不更新 mask，维持 lead 为 true
            if (lead && j === 0) {
                ans += dfs(i + 1, mask, true, limit && j === up);
            // 检查第 j 位未出现过后再将该位加入 mask 继续搜索
            } else if (((mask >> j) & 1) === 0) {
                ans += dfs(i + 1, mask | (1 << j), false, limit && j === up);
            }
        }
        if (!lead && !limit) {
            f[i][mask] = ans;
        }
        return ans;
    };

    // 返回 n 与无重复数字总数的差值
    return n - dfs(0, 0, true, true);
}
