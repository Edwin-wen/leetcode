// ============================================================================
// 1871. 跳跃游戏 VII - 方法一：动态规划 + 前缀和优化
//
// 【算法思路】
// 1. 定义 f[i] 表示下标 i 是否可达（初始 f[0] = true），pre[i + 1] 表示 f[0..i] 中可达位置的前缀和（初始 pre[1] = 1）。
// 2. 遍历 i ∈ [1, n - 1]：若 s[i] == '0'，则 i 可达当且仅当跳跃来源区间 [l, r] = [max(0, i - maxJump), i - minJump] 非空且区间内存在至少一个可达点。
// 3. 利用前缀和在 O(1) 内判定 pre[r + 1] - pre[l] > 0，随后更新 pre[i + 1] = pre[i] + f[i]，最终返回 f[n - 1]。
//
// 【图示推演】
// 以 s = 「011010」, minJump = 2, maxJump = 3 为例：
//   i=0: f[0]=T, pre=[0, 1]
//   i=1,2: s[i]='1' -> f=F, pre=[0, 1, 1, 1]
//   i=3('0'): 来源 [0, 1], pre[2]-pre[0]=1 > 0 -> f[3]=T, pre[4]=2
//   i=5('0'): 来源 [2, 3], pre[4]-pre[2]=1 > 0 -> f[5]=T -> 返回 true
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个位置 O(1) 转移，其中 n 为字符串长度。
// - 空间复杂度：O(n)，存储状态数组 f 与前缀和数组 pre。
// ============================================================================

/**
 * @param {string} s
 * @param {number} minJump
 * @param {number} maxJump
 * @return {boolean}
 */
var canReach = function (s, minJump, maxJump) {
    const n = s.length;
    const pre = Array(n + 1).fill(0);
    pre[1] = 1;
    const f = Array(n).fill(false);
    f[0] = true;
    for (let i = 1; i < n; ++i) {
        if (s[i] === '0') {
            // 计算能跳到 i 的来源区间 [l, r]
            const [l, r] = [Math.max(0, i - maxJump), i - minJump];
            // 通过前缀和 O(1) 判断区间内是否存在可达点
            f[i] = l <= r && pre[r + 1] - pre[l] > 0;
        }
        // 更新前缀和 pre[i + 1]
        pre[i + 1] = pre[i] + (f[i] ? 1 : 0);
    }
    return f[n - 1];
};
