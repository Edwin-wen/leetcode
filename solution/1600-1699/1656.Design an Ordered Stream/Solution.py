# ============================================================================
# 1656. 设计有序流 - 方法一：数组模拟
#
# 【算法思路】
# 使用长度为 n + 1 的数组 data 按编号 1~n 存储字符串，指针 ptr 初始指向 1。
# 每次调用 insert(idKey, value) 时，先将 value 存入 data[idKey]；
# 然后只要 ptr 未越界且 data[ptr] 非空，就不断将 data[ptr] 加入结果列表并将 ptr 右移一位。
#
# 【图示推演】
# 示例：n = 5，ptr = 1
#   insert(3, c): data=[_, _, _, c, _, _]，data[1] 空 -> 返回 []，ptr=1
#   insert(1, a): data=[_, a, _, c, _, _]，连续输出 [a] -> ptr=2
#   insert(2, b): data=[_, a, b, c, _, _]，连续输出 [b, c] -> ptr=4
#
# 【复杂度分析】
# 时间复杂度：均摊 O(1)，n 次插入过程中指针 ptr 总共最多右移 n 次，总时间 O(n)。
# 空间复杂度：O(n)，数组 data 存储最多 n 个字符串。
# ============================================================================

class OrderedStream:
    def __init__(self, n: int):
        # 初始化指针 ptr 为 1，data 按 1~n 存储
        self.ptr = 1
        self.data = [None] * (n + 1)

    def insert(self, idKey: int, value: str) -> list[str]:
        # 写入当前编号对应的值
        self.data[idKey] = value
        ans = []
        # 从 ptr 起连续收集已就绪的值并右移指针
        while self.ptr < len(self.data) and self.data[self.ptr]:
            ans.append(self.data[self.ptr])
            self.ptr += 1
        return ans


# Your OrderedStream object will be instantiated and called as such:
# obj = OrderedStream(n)
# param_1 = obj.insert(idKey,value)
