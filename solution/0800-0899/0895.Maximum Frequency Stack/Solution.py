# ============================================================================
# 895. 最大频率栈 - 方法一：哈希表 + 优先队列（大根堆）
#
# 【算法思路】
# 使用哈希表 cnt 记录每个元素的当前出现次数，并维护一个单调递增的时间戳 ts 来表示元素压栈的新旧程度。
# 每次 push(val) 时，令 cnt[val] 与 ts 均加 1，将三元组 (cnt[val], ts, val) 压入大根堆 q 中（优先按频率降序，频率相同时按时间戳降序）。
# 每次 pop() 时直接弹出堆顶元素，并将该值的频率 cnt[val] 减 1；堆中残留的历史低频记录在后续弹出时自然位于当前最高频或最新记录之后，不会提前生效。
#
# 【图示推演】
# 依次执行 push(5), push(7), push(5), push(7), push(4), push(5)：
# 堆中入队记录 (freq, ts, val)：
# (1,1,5), (1,2,7), (2,3,5), (2,4,7), (1,5,4), (3,6,5)
# pop() 1 -> 堆顶 (3,6,5) 出栈, 返回 5, cnt[5] 变为 2
# pop() 2 -> 堆顶 (2,4,7) 出栈（因 ts=4 > ts=3）, 返回 7, cnt[7] 变为 1
# pop() 3 -> 堆顶 (2,3,5) 出栈, 返回 5, cnt[5] 变为 1
#
# 【复杂度分析】
# 时间复杂度：push 与 pop 均为 O(log n)；空间复杂度 O(n)，其中 n 为入栈操作总次数。
#
# 【语言实现说明】
# Python 的 heapq 为小根堆，因此将频率与时间戳取负后存入 (-freq, -ts, val) 以实现大根堆语义。
# ============================================================================

class FreqStack:
    def __init__(self):
        self.cnt = defaultdict(int)
        self.q = []
        self.ts = 0

    def push(self, val: int) -> None:
        # 递增时间戳与元素频率
        self.ts += 1
        self.cnt[val] += 1
        # 对频率和时间戳取负以利用小根堆模拟大根堆
        heappush(self.q, (-self.cnt[val], -self.ts, val))

    def pop(self) -> int:
        # 弹出堆顶（最高频且最近）元素并扣减其频率
        val = heappop(self.q)[2]
        self.cnt[val] -= 1
        return val


# Your FreqStack object will be instantiated and called as such:
# obj = FreqStack()
# obj.push(val)
# param_2 = obj.pop()
