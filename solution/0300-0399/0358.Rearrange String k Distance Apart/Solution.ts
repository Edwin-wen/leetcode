// ============================================================================
// 358. K 距离间隔重排字符串 - 方法一：贪心 + 大根堆 + 冷却队列
//
// 【题目描述】
// 给你一个非空的字符串 s 和一个整数 k ，你要将这个字符串 s 中的字母进行重新排列，使得重排后的字符串中相同字母的位置间隔距离 至少 为 k 。如果无法做到，请返回一个空字符串 ""。
//
// 示例 1：
//
// 输入: s = "aabbcc", k = 3
// 输出: "abcabc"
// 解释: 相同的字母在新的字符串中间隔至少 3 个单位距离。
//
// 示例 2:
//
// 输入: s = "aaabc", k = 3
// 输出: ""
// 解释: 没有办法找到可能的重排结果。
//
// 示例 3:
//
// 输入: s = "aaadbbcc", k = 2
// 输出: "abacabcd"
// 解释: 相同的字母在新的字符串中间隔至少 2 个单位距离。
//
// 提示：
//
// - 1 <= s.length <= 3 * 10^5
//
// - s 仅由小写英文字母组成
//
// - 0 <= k <= s.length
//
// 【算法思路】
// 为避免高频字母在末尾堆积导致无法满足至少间隔 k 的要求，应当贪心地优先安排当前剩余次数最多的字母。
// 先统计 26 个字母的出现频次并全部放入大根堆 pq；同时维护一个冷却队列 q。
// 每次从大根堆顶弹出剩余次数最多的字母，写入结果字符串并将其剩余次数减 1 后放入冷却队列 q 尾部；一旦队列长度达到 k，说明队首字母距离上次写入已间隔了至少 k 个位置（或 k=0/1 时直接放行），将其弹出冷却队列，若仍有剩余次数则重新压回大根堆。
// 循环结束后，若结果长度等于原串长度则成功返回，否则说明冷却队列卡死无解，返回空串。
//
// 【图示推演】
// 以 s = 「aabbcc」, k = 3 为例：
//   初始堆: [(2,'a'), (2,'b'), (2,'c')], 队列 q=[]
//   取 'a' -> ans=「a」, q=[(1,'a')] (len<3)
//   取 'b' -> ans=「ab」, q=[(1,'a'), (1,'b')] (len<3)
//   取 'c' -> ans=「abc」, q=[(1,'a'), (1,'b'), (1,'c')] (len==3 -> 弹 'a' 回堆)
//   依次续取 'a','b','c' -> ans=「abcabc」(长度 6 == 6)
//
// 【复杂度分析】
// 时间复杂度：O(n log |Σ|)，其中 n 为字符串长度，字符集大小 |Σ| = 26，每次堆操作耗时 O(log 26)。
// 空间复杂度：O(|Σ|)，堆与冷却队列最多同时保存 26 个字母。
// ============================================================================

export function rearrangeString(s: string, k: number): string {
    const cnt: number[] = Array(26).fill(0);
    for (const c of s) {
        cnt[c.charCodeAt(0) - 'a'.charCodeAt(0)]++;
    }

    const pq = new PriorityQueue<[number, number]>((a, b) => b[0] - a[0]);
    for (let i = 0; i < 26; i++) {
        // 将出现过的字母入大根堆
        if (cnt[i] > 0) {
            pq.enqueue([cnt[i], i]);
        }
    }

    const q: [number, number][] = [];
    const ans: string[] = [];
    while (!pq.isEmpty()) {
        // 弹出剩余数量最多的字符并写入结果
        const [count, idx] = pq.dequeue()!;
        const newCount = count - 1;
        ans.push(String.fromCharCode('a'.charCodeAt(0) + idx));
        q.push([newCount, idx]);
        // 冷却队列满 k 个元素时移出队首
        if (q.length >= k) {
            const [frontCount, frontIdx] = q.shift()!;
            // 若该字符还有剩余次数，重新放回堆中
            if (frontCount > 0) {
                pq.enqueue([frontCount, frontIdx]);
            }
        }
    }
    // 未填满原串长度则返回空串
    return ans.length < s.length ? '' : ans.join('');
}
