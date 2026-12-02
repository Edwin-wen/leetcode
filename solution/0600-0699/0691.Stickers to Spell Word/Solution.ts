// ============================================================================
// 691. 贴纸拼词 - 方法一：BFS + 状态压缩
//
// 【算法思路】
// 由于 target 长度 n 不超过 15，可以用一个 n 位二进制掩码 cur 表示 target 中各字符的拼写进度：第 i 位为 1 表示 target[i] 已被拼出，0 表示尚未拼出。
// 将问题转化为在状态空间 [0, 2^n - 1] 上寻找从初始状态 0 到目标全集状态 (1 << n) - 1 的最短路径，利用广度优先搜索（BFS）按贴纸张数逐层扩展即可。
// 每一层对队首状态 cur 枚举所有贴纸 s：统计 s 的字母频次，贪心地把 s 中的可用字符尽可能匹配并点亮 cur 中尚未覆盖的 target 字符位，得到新状态 nxt；若 nxt 未访问过则入队并标记。首次弹出全集状态时的层数即为最少贴纸数。
//
// 【图示推演】
// 示例：stickers = [「with」, 「example」, 「science」], target = 「thehat」(n=6, 目标掩码 111111 = 63)
// 层 0: 队列 [000000]
// 层 1（用 1 张贴纸）:
//   +「with」   -> 匹配 t,h,t -> 110001
//   +「example」-> 匹配 e,a   -> 001010
// 层 2（从 110001 再用 1 张）:
//   +「with」   -> 再补 h     -> 110101
//   +「example」-> 补 e,a     -> 111011
// 层 3: 从 111011 +「with」补 h -> 111111（命中目标全集，返回 3）
//
// 【复杂度分析】
// - 时间复杂度：O(2^n * m * (l + n))，最多访问 2^n 个状态，每个状态遍历 m 张贴纸并统计长度 l、匹配长度 n。
// - 空间复杂度：O(2^n)，访问标记数组与 BFS 队列最多存储 2^n 个状态。
// ============================================================================

function minStickers(stickers: string[], target: string): number {
    const n = target.length;
    // 初始化 BFS 队列，状态 0 代表没有任何字符被拼出
    const q: number[] = [0];
    const vis: boolean[] = Array(1 << n).fill(false);
    vis[0] = true;
    for (let ans = 0; q.length; ++ans) {
        const qq: number[] = [];
        for (const cur of q) {
            // 若已覆盖 target 全部字符则返回当前步数 ans
            if (cur === (1 << n) - 1) {
                return ans;
            }
            for (const s of stickers) {
                // 统计贴纸 s 的字符频次数组
                const cnt: number[] = Array(26).fill(0);
                for (const c of s) {
                    cnt[c.charCodeAt(0) - 97]++;
                }
                let nxt = cur;
                for (let i = 0; i < n; ++i) {
                    const j = target.charCodeAt(i) - 97;
                    // 若 target 第 i 位未拼出且贴纸有余量，则更新新状态 nxt
                    if (((cur >> i) & 1) === 0 && cnt[j]) {
                        nxt |= 1 << i;
                        cnt[j]--;
                    }
                }
                // 若 nxt 尚未访问，记录并加入下一层扩展列表 qq
                if (!vis[nxt]) {
                    vis[nxt] = true;
                    qq.push(nxt);
                }
            }
        }
        q.splice(0, q.length, ...qq);
    }
    return -1;
}
