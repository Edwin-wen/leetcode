# ============================================================================
# 2166. 设计位集 - 方法一：双数组（原串 + 补串）+ 计数维护
#
# 【算法思路】
# 若 flip() 逐位取反，单次操作需 O(size)，在多次翻转时会超时。因此同时维护当前位串 a 与其按位取反的补串 b，并维护当前 1 的个数 cnt。
# fix/unfix 只需 O(1) 同步修改 a[idx]、b[idx] 与 cnt；flip() 只需 O(1) 交换 a 和 b 的引用并将 cnt 更新为 size - cnt；all/one/count 均可 O(1) 直接通过 cnt 判断，toString() 直接返回 a。
#
# 【图示推演】
# 以 size = 5 为例：
#   初始：a=「00000」, b=「11111」, cnt=0
#   fix(3), fix(1)：a=「01010」, b=「10101」, cnt=2
#   flip()：交换 a, b -> a=「10101」, b=「01010」, cnt=5-2=3
#   unfix(0)：a=「00101」, b=「11010」, cnt=2
#
# 【复杂度分析】
# - 时间复杂度：初始化与 toString 为 O(size)，fix、unfix、flip、all、one、count 均为 O(1)。
# - 空间复杂度：O(size)，用于存储原串 a 与补串 b。
# ============================================================================

class Bitset:
    def __init__(self, size: int):
        # 同时维护当前位列表 a 与其按位取反列表 b
        self.a = ['0'] * size
        self.b = ['1'] * size
        self.cnt = 0

    def fix(self, idx: int) -> None:
        # 原位为 '0' 时置 '1' 并累加 cnt，同步将补串对应位置 '0'
        if self.a[idx] == '0':
            self.a[idx] = '1'
            self.cnt += 1
        self.b[idx] = '0'

    def unfix(self, idx: int) -> None:
        if self.a[idx] == '1':
            self.a[idx] = '0'
            self.cnt -= 1
        self.b[idx] = '1'

    def flip(self) -> None:
        # O(1) 交换 a、b 引用完成全体翻转，并更新 1 的计数
        self.a, self.b = self.b, self.a
        self.cnt = len(self.a) - self.cnt

    def all(self) -> bool:
        return self.cnt == len(self.a)

    def one(self) -> bool:
        return self.cnt > 0

    def count(self) -> int:
        return self.cnt

    def toString(self) -> str:
        return ''.join(self.a)


# Your Bitset object will be instantiated and called as such:
# obj = Bitset(size)
# obj.fix(idx)
# obj.unfix(idx)
# obj.flip()
# param_4 = obj.all()
# param_5 = obj.one()
# param_6 = obj.count()
# param_7 = obj.toString()
