# ============================================================================
# 705. 设计哈希集合 - 方法一：静态布尔数组直接寻址
#
# 【题目描述】
# 不使用任何内建的哈希表库设计一个哈希集合（HashSet）。
#
# 实现 MyHashSet 类：
#
# - void add(key) 向哈希集合中插入值 key 。
#
# - bool contains(key) 返回哈希集合中是否存在这个值 key 。
#
# - void remove(key) 将给定值 key 从哈希集合中删除。如果哈希集合中没有这个值，什么也不做。
#
# 示例：
#
# 输入：
# ["MyHashSet", "add", "add", "contains", "contains", "add", "contains", "remove", "contains"]
# [[], [1], [2], [1], [3], [2], [2], [2], [2]]
# 输出：
# [null, null, null, true, false, null, true, null, false]
#
# 解释：
# MyHashSet myHashSet = new MyHashSet();
# myHashSet.add(1); // set = [1]
# myHashSet.add(2); // set = [1, 2]
# myHashSet.contains(1); // 返回 True
# myHashSet.contains(3); // 返回 False ，（未找到）
# myHashSet.add(2); // set = [1, 2]
# myHashSet.contains(2); // 返回 True
# myHashSet.remove(2); // set = [1]
# myHashSet.contains(2); // 返回 False ，（已移除）
#
# 提示：
#
# - 0 <= key <= 10^6
#
# - 最多调用 10^4 次 add、remove 和 contains
#
# 【算法思路】
# 题目中键值 key 为非负整数且范围限定在 [0, 10^6] 内，因此可以直接将 key 本身作为数组下标，实现「直接寻址表」。
# 预先开辟长度为 1000001 的布尔数组 data，初始全部置为 false，表示集合为空。
# add(key) 将 data[key] 设为 true；remove(key) 将 data[key] 设为 false；contains(key) 直接返回 data[key] 的真假值。无需任何哈希计算或冲突处理。
#
# 【图示推演】
# 示例：add(1) -> add(2) -> contains(1) -> contains(3) -> remove(2) -> contains(2)
#   初始: data[1]=F, data[2]=F, data[3]=F
#   add(1), add(2) -> data[1]=T, data[2]=T
#   contains(1)=T, contains(3)=F
#   remove(2) -> data[2]=F -> contains(2)=F
#
# 【复杂度分析】
# - 时间复杂度：add、remove、contains 单次操作均为严格 O(1)。
# - 空间复杂度：O(U)，其中 U = 1000001 为键值域大小。
# ============================================================================

class MyHashSet:
    def __init__(self):
        # 分配长度为 1000001 的布尔列表作为直接寻址表
        self.data = [False] * 1000001

    def add(self, key: int) -> None:
        # O(1) 标记 key 已加入
        self.data[key] = True

    def remove(self, key: int) -> None:
        # O(1) 标记 key 已移除
        self.data[key] = False

    def contains(self, key: int) -> bool:
        # 直接查表返回 key 是否存在
        return self.data[key]


# Your MyHashSet object will be instantiated and called as such:
# obj = MyHashSet()
# obj.add(key)
# obj.remove(key)
# param_3 = obj.contains(key)
