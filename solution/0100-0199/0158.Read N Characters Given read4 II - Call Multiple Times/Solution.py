# ============================================================================
# 158. 用 Read4 读取 N 个字符 II - 多次调用 - 方法一：模拟（持久化内部缓冲）
#
# 【算法思路】
# 与 157 题不同，read 可能被连续调用多次；上一次 read4 读进 buf4 但未消费完的字符不能丢弃。
# 因此将 buf4（4 字符缓冲）、i（当前待读指针）和 size（buf4 中有效字符数）作为持久化状态：
# 1. 每次写入目标是凑满 j == n 个字符；
# 2. 当内部缓冲耗尽（i == size）时，再调用 read4(buf4) 补充数据并重置 i = 0；若 size == 0 则文件已结束，跳出；
# 3. 优先消费 buf4[i..size) 中剩余字符写入 buf[j]，直至达到 n 或当前缓冲用尽。
#
# 【图示推演】
# 以 file = 「abcde」, 依次调用 read(buf, 1), read(buf, 2) 为例：
# 第1次 read(1): i==size(0) -> read4 得 「abcd」, size=4, i=0 -> 写入 'a', i=1, 返回 1
# 第2次 read(2): i(1) < size(4)，不调用 read4 -> 直接消费 buf4[1..2] = 「bc」, i=3, 返回 2
#
# 【复杂度分析】
# 时间复杂度：O(n)，单次调用拷贝至多 n 个字符，文件指针全程只前进一次。
# 空间复杂度：O(1)，持久化缓冲区 buf4 大小固定为 4。
# ============================================================================

# The read4 API is already defined for you.
# def read4(buf4: list[str]) -> int:


class Solution:
    def __init__(self):
        self.buf4 = [None] * 4
        self.i = self.size = 0

    def read(self, buf: list[str], n: int) -> int:
        j = 0
        while j < n:
            # 当内部缓冲已消费完时，调用 read4 重新填充并把读指针归零
            if self.i == self.size:
                self.size = read4(self.buf4)
                self.i = 0
                # 读到文件末尾（size == 0）直接跳出循环
                if self.size == 0:
                    break
            # 将缓冲中的未消费字符拷贝到目标数组 buf，直至满足 n 个或缓冲耗尽
            while j < n and self.i < self.size:
                buf[j] = self.buf4[self.i]
                self.i += 1
                j += 1
        return j
