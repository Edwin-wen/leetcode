# ============================================================================
# 524. 通过删除字母匹配到字典里最长单词 - 方法一：双指针判断子序列
#
# 【算法思路】
# 将问题拆解为：遍历 dictionary 中的每个候选词 t，判断 t 是否能够通过删除 s 中的若干字符得到，即判定 t 是否为 s 的子序列。
# 子序列判定使用双指针：指针 i 指向 t，指针 j 指向 s；当 t[i] == s[j] 时同时右移，否则仅右移 j；最终若 i == len(t) 则匹配成功。
# 在所有匹配成功的单词中，按「长度更长优先、长度相等时字典序更小优先」的规则持续更新答案 ans。
#
# 【图示推演】
# 示例：s = 「abpcplea」, dictionary = [「ale」, 「apple」, 「monkey」, 「plea」]
# t=「ale」   : 子序列匹配成功，ans 更新为 「ale」(len=3)
# t=「apple」 : 子序列匹配成功，len=5 > 3，ans 更新为 「apple」
# t=「monkey」: 匹配失败；t=「plea」: len=4 < 5 不更新 -> 返回 「apple」
#
# 【复杂度分析】
# - 时间复杂度：O(d * (m + n))，其中 d 为字典长度，m = |s|，n 为字典中单词平均长度。
# - 空间复杂度：O(1)，除返回值及少量指针变量外无额外空间开销（Rust 版将字符转为 Vec<char> 占用 O(m + n) 辅助空间）。
# ============================================================================

class Solution:
    def findLongestWord(self, s: str, dictionary: list[str]) -> str:
        # 双指针检验 s 是否为 t 的子序列
        def check(s: str, t: str) -> bool:
            m, n = len(s), len(t)
            i = j = 0
            while i < m and j < n:
                if s[i] == t[j]:
                    i += 1
                j += 1
            return i == m

        ans = ""
        # 遍历字典中的候选单词
        for t in dictionary:
            # 匹配成功且长度更优或等长时字典序更小，则更新 ans
            if check(t, s) and (len(ans) < len(t) or (len(ans) == len(t) and ans > t)):
                ans = t
        return ans
