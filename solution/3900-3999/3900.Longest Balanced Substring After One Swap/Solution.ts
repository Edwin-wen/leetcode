// ============================================================================
// 3900. 一次交换后的最长平衡子串 - 方法一：前缀和 + 哈希表
// 【算法思路】
// 将字符 1 视作 +1、字符 0 视作 -1，维护前缀和 pre 并用哈希表 pos 记录每个前缀和出现的所有下标。不交换时，子串平衡等价于两端前缀和相等。
// 允许至多一次交换时，一次跨边界交换可使子串内 1 与 0 的差值改变 2：若前缀和差为 +2（1 比 0 多 2 个）且子串内 0 的个数 (L - 2) / 2 < cnt0，说明串外有 0 可换入；若最早位置 p[0] 不满足，则次早位置 p[1] 对应的子串必满足（因 p[0]+1..p[1] 含外部字符）。差为 -2 同理。
// 【图示推演】
// 以 s = 「100001」（cnt0 = 4, cnt1 = 2）为例，初始 pos[0] = [-1]：
//   i=0('1'): pre=1; i=1('0'): pre=0 -> 不交换长度 1-(-1)=2
//   i=2('0'): pre=-1; i=3('0'): pre=-2 -> 查 pre+2=0 得 p[0]=-1，长度 L=4
//   子串内 1 的个数 (4-2)/2 = 1 < cnt1(2)，串外有 '1' 可换入 -> 更新 ans = 4
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为字符串长度；空间复杂度：O(n)。
// ============================================================================

function longestBalanced(s: string): number {
    const cnt0 = [...s].filter(c => c === '0').length;
    const cnt1 = s.length - cnt0;
    const pos = new Map<number, number[]>();
    pos.set(0, [-1]);
    let ans = 0;
    let pre = 0;
    for (let i = 0; i < s.length; ++i) {
        // 将 1 记为 +1、0 记为 -1 维护前缀和并记录出现位置
        pre += s[i] === '1' ? 1 : -1;
        if (!pos.has(pre)) {
            pos.set(pre, []);
        }
        pos.get(pre)!.push(i);

        // 不交换情况：使用相同前缀和的最早位置更新最长平衡子串
        ans = Math.max(ans, i - pos.get(pre)![0]);
        if (pos.has(pre - 2)) {
            const p = pos.get(pre - 2)!;
            // 差为 +2 时若子串内 0 少于全局 cnt0 则可从串外换入 0，否则退选次早位置
            if ((i - p[0] - 2) >> 1 < cnt0) {
                ans = Math.max(ans, i - p[0]);
            } else if (p.length > 1) {
                ans = Math.max(ans, i - p[1]);
            }
        }

        if (pos.has(pre + 2)) {
            const p = pos.get(pre + 2)!;
            // 差为 -2 时若子串内 1 少于全局 cnt1 则可从串外换入 1，否则退选次早位置
            if ((i - p[0] - 2) >> 1 < cnt1) {
                ans = Math.max(ans, i - p[0]);
            } else if (p.length > 1) {
                ans = Math.max(ans, i - p[1]);
            }
        }
    }
    return ans;
}
