# ============================================================================
# 421. 数组中两个数的最大异或值 - 方法一：0-1 前缀树（Trie）
#
# 【题目描述】
# 给你一个整数数组 nums ，返回 nums[i] XOR nums[j] 的最大运算结果，其中 0 ≤ i ≤ j < n 。
#
# 示例 1：
#
# 输入：nums = [3,10,5,25,2,8]
# 输出：28
# 解释：最大运算结果是 5 XOR 25 = 28.
#
# 示例 2：
#
# 输入：nums = [14,70,53,83,49,91,36,80,92,51,66,70]
# 输出：127
#
# 提示：
#
# - 1 <= nums.length <= 2 * 10^5
#
# - 0 <= nums[i] <= 2^31 - 1
#
# 【算法思路】
# 题目中所有元素满足 0 <= nums[i] < 2^31，可将每个数视作从第 30 位（最高位）到第 0 位（最低位）的 31 位 0-1 二进制串。
# 异或运算想要尽量大，应从最高位起优先取与当前位相反的比特（0 配 1 或 1 配 0 得 1）。
# 建立二叉树形态的 0-1 前缀树：插入每个数后（或全部插入后），再以每个数 x 从高位到低位在树中贪心查询——只要存在 children[v ^ 1] 分支就走相反位并将结果对应第 i 位置 1，否则只能沿同位分支向下。
#
# 【图示推演】
# 以 4 位简化演示 nums = [3(0011), 5(0101)] 插入与查询：
#            root
#            ╱
#           0
#          ╱ ╲
#         0   1    <- 5 与 3 在第 2 位分叉（1 vs 0）
#          ╲ ╱
#          1 0
#   查询 5(0101): 第3位走0(同), 第2位走0(反,+4), 第1位走1(反,+2), 第0位走1(同) -> 异或=6
#
# 【复杂度分析】
# 时间复杂度：O(n log M)，其中 n 为数组长度，M 为元素值域上界（固定 31 位常数，可视为 O(31n)）。
# 空间复杂度：O(n log M)，前缀树最多存储 31n 个节点。
#
# 【语言实现说明】
# Python 版本先将所有数字完整插入使用 __slots__ 优化内存的前缀树，再统一对每个数查询最大异或值。
# ============================================================================

class Trie:
    __slots__ = ("children",)

    def __init__(self):
        self.children: list[Trie | None] = [None, None]

    def insert(self, x: int):
        node = self
        # 按二进制从第 30 位到第 0 位插入字典树
        for i in range(30, -1, -1):
            v = x >> i & 1
            if node.children[v] is None:
                node.children[v] = Trie()
            node = node.children[v]

    def search(self, x: int) -> int:
        node = self
        ans = 0
        for i in range(30, -1, -1):
            v = x >> i & 1
            # 贪心优先匹配相反比特分支以使异或当前位取 1
            if node.children[v ^ 1]:
                ans |= 1 << i
                node = node.children[v ^ 1]
            else:
                node = node.children[v]
        return ans


class Solution:
    def findMaximumXOR(self, nums: list[int]) -> int:
        trie = Trie()
        # 先构建完整字典树，再对每个元素求最大异或值
        for x in nums:
            trie.insert(x)
        return max(trie.search(x) for x in nums)
