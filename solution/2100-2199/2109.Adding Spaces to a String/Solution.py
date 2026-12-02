# ============================================================================
# 2109. 向字符串添加空格 - 方法一：双指针
# 【算法思路】
# 数组 spaces 严格递增，表示在原字符串 s 的哪些下标字符之前插入空格。
# 使用双指针 i 遍历字符串 s，指针 j 指向下一个待插入空格的目标下标 spaces[j]：
# 每当 i == spaces[j] 时，先向结果缓冲追加一个空格并令 j 自增，再追加字符 s[i]，从而避免原地插入带来的 O(n^2) 搬移开销。
# 【图示推演】
# 示例: s = 「EnjoyYourCoffee」, spaces = [5, 9]
# i=0..4: 追加 「Enjoy」, j 停在 0 (spaces[0]=5)
# i=5 == spaces[0]: 先追加 ' ' 且 j=1，再追加 'Y' -> 「Enjoy Y」
# i=6..8: 追加 「our」 -> 「Enjoy Your」
# i=9 == spaces[1]: 先追加 ' ' 且 j=2，再追加 'C' -> 最终 「Enjoy Your Coffee」
# 【复杂度分析】
# 时间复杂度：O(n + m)，其中 n 为 s 的长度，m 为 spaces 的长度。
# 空间复杂度：O(n + m)，用于存储构造后的结果字符串。
# ============================================================================

class Solution:
    def addSpaces(self, s: str, spaces: list[int]) -> str:
        ans = []
        j = 0
        for i, c in enumerate(s):
            # 若下标 i 等于下一个空格插入点 spaces[j]，先追加空格并右移 j
            if j < len(spaces) and i == spaces[j]:
                ans.append(' ')
                j += 1
            # 追加当前字符 c，最后统一 join 拼接
            ans.append(c)
        return ''.join(ans)
