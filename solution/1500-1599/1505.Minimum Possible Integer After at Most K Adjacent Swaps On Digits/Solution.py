# ============================================================================
# 1505. 最多 K 次交换相邻数位后得到的最小整数 - 方法一：贪心算法 + 树状数组
# 【题目描述】
# 给定一个字符串 num 表示非常大的整数和一个整数 k。你可以交换这个整数相邻数位的数字 最多 k 次。
#
# 请你返回你能得到的最小整数，并以字符串形式返回。
#
# 示例 1：
#
# [图示见题面]
#
# 输入：num = "4321", k = 4
# 输出："1342"
# 解释：4321 通过 4 次交换相邻数位得到最小整数的步骤如上图所示。
#
# 示例 2：
#
# 输入：num = "100", k = 1
# 输出："010"
# 解释：输出可以包含前导 0 ，但输入保证不会有前导 0 。
#
# 示例 3：
#
# 输入：num = "36789", k = 1000
# 输出："36789"
# 解释：不需要做任何交换。
#
# 提示：
#
# - 1 <= num.length <= 3 * 10^4
#
# - num 只包含 数字 且不含有 前导 0 。
#
# - 1 <= k <= 10^9
#
# 【算法思路】
# 按高位到低位贪心构造答案：对当前目标位置 i，依次尝试数字 v = 0..9 的最早未用原位置 j。若将 j 移动到位置 i 所需交换次数 dist <= k，则选用该数字并扣减 k。
# 原位置 j 在被前面若干操作移动后，实际位置等于 j 加上其右侧已被提前移走的数位个数（即 tree.query(n) - tree.query(j)），因此 dist = tree.query(n) - tree.query(j) + j - i，用树状数组在 O(log n) 内维护即可。
# 【图示推演】
# num = 「4321」, k = 4, pos = {1:[4], 2:[3], 3:[2], 4:[1]}
# i=1: 尝试 v=1(j=4), dist = 0 + 4 - 1 = 3 <= 4 -> 选 1, k=1, update(4, 1)
# i=2: 尝试 v=2(j=3), 右侧4已移走 -> dist = 1 + 3 - 2 = 2 > 1; 尝试 v=3(j=2), dist = 1 + 2 - 2 = 1 <= 1 -> 选 3, k=0
# 剩余 k=0 按原序取 4, 2 -> 最终结果 「1342」
# 【复杂度分析】
# 时间复杂度：O(n log n)，空间复杂度：O(n)，其中 n 为字符串长度。
# ============================================================================

class BinaryIndexedTree:
    def __init__(self, n):
        self.n = n
        self.c = [0] * (n + 1)

    @staticmethod
    def lowbit(x):
        return x & -x

    def update(self, x, delta):
        while x <= self.n:
            self.c[x] += delta
            x += BinaryIndexedTree.lowbit(x)

    def query(self, x):
        s = 0
        while x:
            s += self.c[x]
            x -= BinaryIndexedTree.lowbit(x)
        return s


class Solution:
    def minInteger(self, num: str, k: int) -> str:
        pos = defaultdict(deque)
        for i, v in enumerate(num, 1):
            # 按数字 0..9 分组记录 1-based 原始下标队列
            pos[int(v)].append(i)
        ans = []
        n = len(num)
        tree = BinaryIndexedTree(n)
        for i in range(1, n + 1):
            for v in range(10):
                q = pos[v]
                if q:
                    j = q[0]
                    # 利用树状数组统计 j 右侧已移走的元素数，求得真实交换次数 dist
                    dist = tree.query(n) - tree.query(j) + j - i
                    if dist <= k:
                        k -= dist
                        q.popleft()
                        ans.append(str(v))
                        # 更新树状数组，标记原位置 j 已被取走
                        tree.update(j, 1)
                        break
        return ''.join(ans)
