// clang-format off
// ============================================================================
// 1405. 最长快乐字符串 - 方法一：贪心 + 优先队列
// 【题目描述】
// 如果字符串中不含有任何 'aaa'，'bbb' 或 'ccc' 这样的字符串作为子串，那么该字符串就是一个「快乐字符串」。
//
// 给你三个整数 a，b ，c，请你返回 任意一个 满足下列全部条件的字符串 s：
//
// - s 是一个尽可能长的快乐字符串。
//
// - s 中 最多 有a 个字母 'a'、b 个字母 'b'、c 个字母 'c' 。
//
// - s 中只含有 'a'、'b' 、'c' 三种字母。
//
// 如果不存在这样的字符串 s ，请返回一个空字符串 ""。
//
// 示例 1：
//
// 输入：a = 1, b = 1, c = 7
// 输出："ccaccbcc"
// 解释："ccbccacc" 也是一种正确答案。
//
// 示例 2：
//
// 输入：a = 2, b = 2, c = 1
// 输出："aabbc"
//
// 示例 3：
//
// 输入：a = 7, b = 1, c = 0
// 输出："aabaa"
// 解释：这是该测试用例的唯一正确答案。
//
// 提示：
//
// - 0 <= a, b, c <= 100
//
// - a + b + c > 0
//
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
// clang-format on

class Solution {
    public String longestDiverseString(int a, int b, int c) {
        // 按剩余字符数构建大根堆
        Queue<int[]> pq = new PriorityQueue<>((x, y) -> y[1] - x[1]);
        if (a > 0) {
            pq.offer(new int[] {'a', a});
        }
        if (b > 0) {
            pq.offer(new int[] {'b', b});
        }
        if (c > 0) {
            pq.offer(new int[] {'c', c});
        }

        StringBuilder sb = new StringBuilder();
        while (pq.size() > 0) {
            int[] cur = pq.poll();
            int n = sb.length();
            // 末尾已有两个相同字符时，改取次多字符打断
            if (n >= 2 && sb.codePointAt(n - 1) == cur[0] && sb.codePointAt(n - 2) == cur[0]) {
                if (pq.size() == 0) {
                    break;
                }
                int[] next = pq.poll();
                // 追加次多字符并放回未用完的字符
                sb.append((char) next[0]);
                if (next[1] > 1) {
                    next[1]--;
                    pq.offer(next);
                }
                pq.offer(cur);
            } else {
                sb.append((char) cur[0]);
                if (cur[1] > 1) {
                    cur[1]--;
                    pq.offer(cur);
                }
            }
        }

        return sb.toString();
    }
}