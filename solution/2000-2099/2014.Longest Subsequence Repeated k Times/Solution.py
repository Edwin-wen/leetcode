# ============================================================================
# 2014. 重复 K 次的最长子序列 - 方法一：BFS + 贪心校验
#
# 【算法思路】
# 因为 n < 8k，重复 k 次的子序列长度至多为 7，且每个组成字符在 s 中至少出现 k 次；先筛选出频次 >= k 的字符按字典序升序存入 cs。
# 从空串出发进行 BFS：每次从队首取出合法前缀 cur，依次按升序尝试在末尾追加 cs 中的字符得到 nxt，并用双指针 check(nxt, k) 判断 nxt*k 是否为 s 的子序列。
# 由于 BFS 按长度从小到大、同长度按字典序从小到大扩展，最后一个通过校验的 nxt 必然是最长且字典序最大的答案。
#
# 【图示推演】
# 以 s = 「letsleetcode」, k = 2 为例，频次 >= 2 的字符 cs = ['e', 'l', 't']：
#   长度 1 合法：e, l, t
#   长度 2 合法：et, le, lt, te
#   长度 3 合法：ete, let（最后入队，字典序更大） ==> 返回 「let」
#
# 【复杂度分析】
# 时间复杂度：O(n * Σ 合法候选串数)，其中长度不超过 7 且候选字符数不超过 7，合法状态数极少。
# 空间复杂度：O(合法候选串数)。
# ============================================================================

class Solution:
    def longestSubsequenceRepeatedK(self, s: str, k: int) -> str:
        # 双指针判断 t 在 s 中是否可作为子序列匹配满 k 次
        def check(t: str, k: int) -> bool:
            i = 0
            for c in s:
                if c == t[i]:
                    i += 1
                    if i == len(t):
                        k -= 1
                        if k == 0:
                            return True
                        i = 0
            return False

        cnt = Counter(s)
        # 过滤出出现次数 >= k 的候选字符（按字典序升序）
        cs = [c for c in ascii_lowercase if cnt[c] >= k]
        q = deque([""])
        ans = ""
        while q:
            cur = q.popleft()
            for c in cs:
                nxt = cur + c
                # BFS 逐层扩展，最后通过校验的 nxt 即为最长且字典序最大解
                if check(nxt, k):
                    ans = nxt
                    q.append(nxt)
        return ans
