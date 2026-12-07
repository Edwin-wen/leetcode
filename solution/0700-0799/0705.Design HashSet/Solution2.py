# ============================================================================
# 705. 设计哈希集合 - 方法二：数组嵌套链表（拉链法哈希表）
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
# 当键值域 U 远大于实际插入元素个数时，静态数组会造成较大空间浪费。采用拉链法（链地址法）构建定长桶哈希表，取桶数 SIZE = 1000，哈希函数为 hash(key) = key % SIZE。
# 每个桶底层是一个链表，用来存放哈希到同一桶位的所有冲突键：
# - contains(key)：定位到桶 idx = key % SIZE，线性遍历该桶链表查找是否存在 key；
# - add(key)：若尚未包含 key，则将 key 插入对应桶的链表中；
# - remove(key)：在对应桶的链表中找到并删除 key。
#
# 【图示推演】
# 假设 SIZE = 1000：
#   add(1)    -> idx = 1    -> data[1] = [1]
#   add(1001) -> idx = 1    -> data[1] = [1, 1001]（哈希冲突拉链存储）
#   contains(1001) -> 定位桶 1 顺序查找 -> 命中返回 true
#   remove(1) -> 定位桶 1 删除节点 1 -> data[1] = [1001]
#
# 【复杂度分析】
# - 时间复杂度：单次操作期望 O(n / SIZE)，其中 n 为当前集合元素个数，SIZE = 1000 为桶数。
# - 空间复杂度：O(n + SIZE)，桶数组占 O(SIZE)，所有链表节点共占 O(n)。
# ============================================================================

class MyHashSet:
    def __init__(self):
        self.size = 1000
        self.data = [[] for _ in range(self.size)]

    def add(self, key: int) -> None:
        # 若集合中已有 key 则跳过重复插入
        if self.contains(key):
            return
        idx = self.hash(key)
        self.data[idx].append(key)

    def remove(self, key: int) -> None:
        if not self.contains(key):
            return
        # 定位到对应桶并在列表中移除 key
        idx = self.hash(key)
        self.data[idx].remove(key)

    def contains(self, key: int) -> bool:
        # 计算桶下标后顺序比对桶内元素
        idx = self.hash(key)
        return any(v == key for v in self.data[idx])

    def hash(self, key) -> int:
        return key % self.size


# Your MyHashSet object will be instantiated and called as such:
# obj = MyHashSet()
# obj.add(key)
# obj.remove(key)
# param_3 = obj.contains(key)
