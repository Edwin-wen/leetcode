# ============================================================================
# 519. 随机翻转矩阵 - 方法一：一维映射 + Fisher-Yates 洗牌哈希表
#
# 【算法思路】
# 将 m x n 矩阵展平为一维下标池 [0, total)，初始 total = m * n。每次 flip() 时把池大小减一，并在剩余范围 [0, total] 内均匀随机抽取索引 x。
# 利用哈希表 mp 记录「被尾端替换过来」的实际一维下标：未出现过的下标默认为其自身；返回映射后的 idx 对应二维坐标 (idx / n, idx % n)，同时把原末尾元素映射到 x 上（等价于把已翻转元素移至池尾），reset() 只需清空哈希表并重置 total。
#
# 【图示推演】
# 以 3 x 1 矩阵为例，初始 total = 3，mp = {}：
# 第 1 次 flip：total 减为 2，若随机 x=1 -> idx=mp.get(1,1)=1 -> mp[1]=mp.get(2,2)=2 -> 返回 [1,0]
# 第 2 次 flip：total 减为 1，池内有效位置 {0->0, 1->2} 等概率抽样
# 若抽到 x=1 -> idx=mp[1]=2 -> mp[1]=mp.get(1,1)=1 -> 返回 [2,0]
#
# 【复杂度分析】
# 单次 flip() 与 reset()（均摊或清空哈希表）时间复杂度 O(1)（reset 按已翻转数 F 释放），空间复杂度 O(F)，其中 F 为调用 flip() 的次数。
# ============================================================================

class Solution:
    def __init__(self, m: int, n: int):
        self.m = m
        self.n = n
        self.total = m * n
        self.mp = {}

    def flip(self) -> list[int]:
        # 先缩减池长度并在 [0, total] 内等概率抽取位置 x
        self.total -= 1
        x = random.randint(0, self.total)
        # 读取 x 映射的真实一维坐标，再将原池尾元素补位到 x
        idx = self.mp.get(x, x)
        self.mp[x] = self.mp.get(self.total, self.total)
        # 一维下标整除与取模还原二维坐标 (r, c)
        return [idx // self.n, idx % self.n]

    def reset(self) -> None:
        self.total = self.m * self.n
        self.mp.clear()


# Your Solution object will be instantiated and called as such:
# obj = Solution(m, n)
# param_1 = obj.flip()
# obj.reset()
