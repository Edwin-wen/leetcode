# ============================================================================
# 604. 迭代压缩字符串 - 方法一：解析存储
#
# 【题目描述】
# 设计并实现一个迭代压缩字符串的数据结构。给定的压缩字符串的形式是，每个字母后面紧跟一个正整数，表示该字母在原始未压缩字符串中出现的次数。
#
# 设计一个数据结构，它支持如下两种操作： next 和 hasNext。
#
# - next() - 如果原始字符串中仍有未压缩字符，则返回下一个字符，否则返回空格。
#
# - hasNext() - 如果原始字符串中存在未压缩的的字母，则返回true，否则返回false。
#
# 示例 1：
#
# 输入：
# ["StringIterator", "next", "next", "next", "next", "next", "next", "hasNext", "next", "hasNext"]
# [["L1e2t1C1o1d1e1"], [], [], [], [], [], [], [], [], []]
# 输出：
# [null, "L", "e", "e", "t", "C", "o", true, "d", true]
#
# 解释：
# StringIterator stringIterator = new StringIterator("L1e2t1C1o1d1e1");
# stringIterator.next(); // 返回 "L"
# stringIterator.next(); // 返回 "e"
# stringIterator.next(); // 返回 "e"
# stringIterator.next(); // 返回 "t"
# stringIterator.next(); // 返回 "C"
# stringIterator.next(); // 返回 "o"
# stringIterator.hasNext(); // 返回 True
# stringIterator.next(); // 返回 "d"
# stringIterator.hasNext(); // 返回 True
#
# 提示：
#
# - 1 <= compressedString.length <= 1000
#
# - compressedString 由小写字母、大写字母和数字组成。
#
# - 在 compressedString 中，单个字符的重复次数在 [1,10 ^9] 范围内。
#
# - next 和 hasNext 的操作数最多为 100 。
#
# 【算法思路】
# 在初始化阶段扫描 compressedString，将每个字母与其后紧跟的多位十进制重复次数解析为 (字符, 次数) 二元组存入数组 d，并维护游标 p 指向当前未耗尽的二元组。
# 调用 next() 时检查 hasNext()，取出 d[p] 的字符并将剩余次数减 1；若次数归零则将游标 p 右移一位。
#
# 【图示推演】
# 输入: 「L1e2t1」, 解析为 d = [('L',1), ('e',2), ('t',1)], p = 0
#   next() -> 取 d[0]='L', 次数 1->0, p 移至 1, 返回 'L'
#   next() -> 取 d[1]='e', 次数 2->1, p 仍为 1, 返回 'e'
#   next() -> 取 d[1]='e', 次数 1->0, p 移至 2, 返回 'e'
#   hasNext() -> p=2 < 3 且 d[2].cnt=1 > 0 => true
#
# 【复杂度分析】
# 时间复杂度：初始化 O(n)，next() 与 hasNext() 均为 O(1)；空间复杂度 O(n)，其中 n 为压缩字符串长度。
# ============================================================================

class StringIterator:
    def __init__(self, compressedString: str):
        self.d = []
        self.p = 0
        n = len(compressedString)
        i = 0
        # 遍历字符串，逐组解析字母与紧随其后的数字
        while i < n:
            c = compressedString[i]
            x = 0
            i += 1
            # 连续读取数字字符，累积十进制重复次数
            while i < n and compressedString[i].isdigit():
                x = x * 10 + int(compressedString[i])
                i += 1
            self.d.append([c, x])

    def next(self) -> str:
        # 若已到达末尾则返回空格
        if not self.hasNext():
            return ' '
        ans = self.d[self.p][0]
        self.d[self.p][1] -= 1
        # 当前字符计数减为 0 时推进游标 p
        if self.d[self.p][1] == 0:
            self.p += 1
        return ans

    def hasNext(self) -> bool:
        # 当游标未越界且当前剩余次数大于 0 时存在下一字符
        return self.p < len(self.d) and self.d[self.p][1] > 0


# Your StringIterator object will be instantiated and called as such:
# obj = StringIterator(compressedString)
# param_1 = obj.next()
# param_2 = obj.hasNext()
