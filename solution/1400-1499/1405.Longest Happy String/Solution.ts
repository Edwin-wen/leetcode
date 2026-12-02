// ============================================================================
// 1405. 最长快乐字符串 - 方法一：贪心 + 优先队列
// 【算法思路】
// 为了构造尽可能长且不含 「aaa」、「bbb」、「ccc」 的字符串，贪心策略是每次优先选用当前剩余数量最多的字符。
// 使用大根堆维护 (字符, 剩余次数)：每次弹出堆顶 cur，若结果末尾已有两个连续的 cur，则改弹次多字符 nxt 追加以打断连续，并将剩余次数大于 0 的元素重新入堆；若堆已空无法打断则结束构造。
// 【图示推演】
// 以 a=1, b=1, c=7 为例，堆初始为 [(c,7), (a,1), (b,1)]：
// 1~2 步：连续取 c -> ans=「cc」，堆=[(c,5), (a,1), (b,1)]
// 3 步：末尾为 「cc」，改取次多 a -> ans=「cca」，堆=[(c,5), (b,1)]
// 4~5 步：连续取 c -> ans=「ccacc」，6 步改取 b -> 「ccaccb」，7~8 步取 c -> 「ccaccbcc」
// 此时末尾为 「cc」 且堆中无其他字符，停止返回 「ccaccbcc」
// 【复杂度分析】
// 时间复杂度：O((a + b + c) log 3) = O(a + b + c)；空间复杂度：O(1)（不含返回值）。
// ============================================================================

function longestDiverseString(a: number, b: number, c: number): string {
    // 按剩余字符数构建大根堆
    const pq = new PriorityQueue<number[]>((a, b) => b[1] - a[1]);

    if (a > 0) pq.enqueue(['a'.charCodeAt(0), a]);
    if (b > 0) pq.enqueue(['b'.charCodeAt(0), b]);
    if (c > 0) pq.enqueue(['c'.charCodeAt(0), c]);

    const sb: number[] = [];

    while (!pq.isEmpty()) {
        const cur = pq.dequeue();
        const n = sb.length;

        // 末尾已有两个相同字符时，改取次多字符打断
        if (n >= 2 && sb[n - 1] === cur[0] && sb[n - 2] === cur[0]) {
            if (pq.isEmpty()) break;

            const next = pq.dequeue();
            // 追加次多字符并将未用完的字符重新入堆
            sb.push(next[0]);

            if (next[1] > 1) {
                next[1]--;
                pq.enqueue(next);
            }
            pq.enqueue(cur);
        } else {
            sb.push(cur[0]);
            if (cur[1] > 1) {
                cur[1]--;
                pq.enqueue(cur);
            }
        }
    }

    return String.fromCharCode(...sb);
}
