# ============================================================================
# 1405. 最长快乐字符串 - 方法一：贪心 + 优先队列
# 【算法思路】
# 为了构造尽可能长且不含 「aaa」、「bbb」、「ccc」 的字符串，贪心策略是每次优先选用当前剩余数量最多的字符。
# 使用大根堆维护 (字符, 剩余次数)：每次弹出堆顶 cur，若结果末尾已有两个连续的 cur，则改弹次多字符 nxt 追加以打断连续，并将剩余次数大于 0 的元素重新入堆；若堆已空无法打断则结束构造。
# 【图示推演】
# 以 a=1, b=1, c=7 为例，堆初始为 [(c,7), (a,1), (b,1)]：
# 1~2 步：连续取 c -> ans=「cc」，堆=[(c,5), (a,1), (b,1)]
# 3 步：末尾为 「cc」，改取次多 a -> ans=「cca」，堆=[(c,5), (b,1)]
# 4~5 步：连续取 c -> ans=「ccacc」，6 步改取 b -> 「ccaccb」，7~8 步取 c -> 「ccaccbcc」
# 此时末尾为 「cc」 且堆中无其他字符，停止返回 「ccaccbcc」
# 【复杂度分析】
# 时间复杂度：O((a + b + c) log 3) = O(a + b + c)；空间复杂度：O(1)（不含返回值）。
# ============================================================================

class Solution:
    def longestDiverseString(self, a: int, b: int, c: int) -> str:
        h = []
        if a > 0:
            # 用负频次模拟大根堆
            heappush(h, [-a, 'a'])
        if b > 0:
            heappush(h, [-b, 'b'])
        if c > 0:
            heappush(h, [-c, 'c'])

        ans = []
        while len(h) > 0:
            cur = heappop(h)
            # 末尾已有两个相同字符时，改取次多字符打断
            if len(ans) >= 2 and ans[-1] == cur[1] and ans[-2] == cur[1]:
                if len(h) == 0:
                    break
                nxt = heappop(h)
                # 追加次多字符并将未用完的字符重新入堆
                ans.append(nxt[1])
                if -nxt[0] > 1:
                    nxt[0] += 1
                    heappush(h, nxt)
                heappush(h, cur)
            else:
                ans.append(cur[1])
                if -cur[0] > 1:
                    cur[0] += 1
                    heappush(h, cur)

        return ''.join(ans)
