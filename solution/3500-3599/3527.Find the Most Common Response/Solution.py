# ============================================================================
# 3527. 找到最常见的回答 - 方法一：哈希表
# 【算法思路】
# 每天的回答列表中重复项只计一次，因此对每天的回答先使用哈希集合去重，再将去重后的每个回答在全局哈希表 cnt 中频次加 1。
# 统计完成后遍历哈希表 cnt，维护当前最优回答 ans：若当前词频次更高，或频次相同但字典序更小，则更新 ans。
# 【图示推演】
# 以 responses = [[「good」,「ok」,「good」], [「ok」,「bad」], [「bad」]] 为例：
# 1. 每日去重后：[「good」,「ok」], [「ok」,「bad」], [「bad」]
# 2. 全局频次统计：cnt = {「good」:1, 「ok」:2, 「bad」:2}
# 3. 遍历比较：「ok」(2) 与 「bad」(2) 频次相同，「bad」 字典序更小 -> 返回 「bad」
# 【复杂度分析】
# 时间复杂度：O(L)，其中 L 为所有回答字符串的总长度。
# 空间复杂度：O(L)，哈希集合与哈希表存储去重后的字符串。
# ============================================================================

class Solution:
    def findCommonResponse(self, responses: list[list[str]]) -> str:
        cnt = Counter()
        for ws in responses:
            # 对每天的回答集合去重后累加全局频次
            for w in set(ws):
                cnt[w] += 1
        ans = responses[0][0]
        for w, x in cnt.items():
            # 优先取频次最大者，频次相同时取字典序最小者
            if cnt[ans] < x or (cnt[ans] == x and w < ans):
                ans = w
        return ans
