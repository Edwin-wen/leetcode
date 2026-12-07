# ============================================================================
# 307. 区域和检索 - 数组可修改 - 方法一：树状数组（Fenwick 树）
#
# 【题目描述】
# 给你一个数组 nums ，请你完成两类查询。
#
# - 其中一类查询要求 更新 数组 nums 下标对应的值
#
# - 另一类查询要求返回数组 nums 中索引 left 和索引 right 之间（ 包含 ）的nums元素的 和 ，其中 left <= right
#
# 实现 NumArray 类：
#
# - NumArray(int[] nums) 用整数数组 nums 初始化对象
#
# - void update(int index, int val) 将 nums[index] 的值 更新 为 val
#
# - int sumRange(int left, int right) 返回数组 nums 中索引 left 和索引 right 之间（ 包含 ）的nums元素的 和 （即，nums[left] + nums[left + 1], ..., nums[right]）
#
# 示例 1：
#
# 输入：
# ["NumArray", "sumRange", "update", "sumRange"]
# [[[1, 3, 5]], [0, 2], [1, 2], [0, 2]]
# 输出：
# [null, 9, null, 8]
#
# 解释：
# NumArray numArray = new NumArray([1, 3, 5]);
# numArray.sumRange(0, 2); // 返回 1 + 3 + 5 = 9
# numArray.update(1, 2); // nums = [1,2,5]
# numArray.sumRange(0, 2); // 返回 1 + 2 + 5 = 8
#
# 提示：
#
# - 1 <= nums.length <= 3 * 10^4
#
# - -100 <= nums[i] <= 100
#
# - 0 <= index < nums.length
#
# - -100 <= val <= 100
#
# - 0 <= left <= right < nums.length
#
# - 调用 update 和 sumRange 方法次数不大于 3 * 10^4
#
# 【算法思路】
# 相比 303 题，本题增加了单点修改 update(index, val) 操作。如果维护普通前缀和数组，每次修改都会退化为 O(n)。
# 树状数组（Binary Indexed Tree）利用二进制低位 lowbit(x) = x & -x 维护区间动态前缀和（下标 1-based）：
# - 单点增量更新 update(x, delta)：沿 x += x & -x 向上把增量 delta 累加到所有包含位置 x 的树状节点；
# - 前缀和查询 query(x)：沿 x -= x & -x 向下累加各管辖区间和，求得 [1, x] 的总和。
# 因此 sumRange(left, right) = query(right + 1) - query(left)；update(index, val) 时先用 sumRange(index, index) 查出旧值 prev，再对位置 index + 1 施加差值 val - prev。
#
# 【图示推演】
# 示例：nums = [1, 3, 5], 1-based 树状数组 c 管辖关系：
#   c[1]=nums[0]=1, c[2]=c[1]+nums[1]=4, c[3]=nums[2]=5
# sumRange(0, 2) = query(3) - query(0) = (c[3]+c[2]) - 0 = 5 + 4 = 9
# update(1, 2) -> delta = 2 - 3 = -1 -> update(2, -1) 更新 c[2]=3 -> query(3)=5+3=8
#
# 【复杂度分析】
# - 时间复杂度：初始化 O(n log n)，单次 update 与 sumRange 均为 O(log n)。
# - 空间复杂度：O(n)，树状数组 c 占用长度为 n + 1 的空间。
# ============================================================================

class BinaryIndexedTree:
    __slots__ = ["n", "c"]

    def __init__(self, n):
        self.n = n
        self.c = [0] * (n + 1)

    def update(self, x: int, delta: int):
        # 沿 x += x & -x 向上更新受影响的树状数组节点
        while x <= self.n:
            self.c[x] += delta
            x += x & -x

    def query(self, x: int) -> int:
        s = 0
        # 沿 x -= x & -x 汇总前缀 [1, x] 的和
        while x > 0:
            s += self.c[x]
            x -= x & -x
        return s


class NumArray:
    __slots__ = ["tree"]

    def __init__(self, nums: list[int]):
        self.tree = BinaryIndexedTree(len(nums))
        for i, v in enumerate(nums, 1):
            self.tree.update(i, v)

    def update(self, index: int, val: int) -> None:
        # 先取得 index 处旧值，再提交差值更新
        prev = self.sumRange(index, index)
        self.tree.update(index + 1, val - prev)

    def sumRange(self, left: int, right: int) -> int:
        # 利用前缀和作差求区间和
        return self.tree.query(right + 1) - self.tree.query(left)


# Your NumArray object will be instantiated and called as such:
# obj = NumArray(nums)
# obj.update(index,val)
# param_2 = obj.sumRange(left,right)
