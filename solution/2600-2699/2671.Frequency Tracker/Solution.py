# ============================================================================
# 2671. 频率跟踪器 - 方法一：双哈希表
#
# 【算法思路】
# 维护两个哈希表：cnt[x] 记录数字 x 当前出现的次数，freq[f] 记录「出现次数恰好为 f」的不同数字有多少个。
# 在 add 或 deleteOne 修改 cnt[number] 前，先把旧频次在 freq 中的计数减 1，更新 cnt[number] 后再把新频次在 freq 中的计数加 1；hasFrequency(f) 只需 O(1) 判断 freq[f] > 0。
#
# 【图示推演】
# 初始：cnt = {}, freq = {}
# 1. add(3)          -> cnt[3]: 0->1, freq[0]--, freq[1]++ => freq[1]=1
# 2. add(3)          -> cnt[3]: 1->2, freq[1]--, freq[2]++ => freq[1]=0, freq[2]=1
# 3. hasFrequency(2) -> freq[2] == 1 > 0 => 返回 true
# 4. deleteOne(3)    -> cnt[3]: 2->1, freq[2]--, freq[1]++ => freq[2]=0, freq[1]=1
#
# 【复杂度分析】
# - 时间复杂度：O(1)，add、deleteOne、hasFrequency 均为常数次哈希表操作。
# - 空间复杂度：O(n)，n 为不同数字的个数。
# ============================================================================

class FrequencyTracker:
    def __init__(self):
        self.cnt = defaultdict(int)
        self.freq = defaultdict(int)

    def add(self, number: int) -> None:
        # 将旧频次的计数减 1，再递增 cnt 并增加新频次计数
        self.freq[self.cnt[number]] -= 1
        self.cnt[number] += 1
        self.freq[self.cnt[number]] += 1

    def deleteOne(self, number: int) -> None:
        # 仅当 number 在集合中存在时才执行删除与频次更新
        if self.cnt[number]:
            self.freq[self.cnt[number]] -= 1
            self.cnt[number] -= 1
            self.freq[self.cnt[number]] += 1

    def hasFrequency(self, frequency: int) -> bool:
        # O(1) 检查是否存在出现次数为 frequency 的数字
        return self.freq[frequency] > 0


# Your FrequencyTracker object will be instantiated and called as such:
# obj = FrequencyTracker()
# obj.add(number)
# obj.deleteOne(number)
# param_3 = obj.hasFrequency(frequency)
