# ============================================================================
# 1206. 设计跳表 - 方法一：多层索引链表（概率跳表）
# 【题目描述】
# 不使用任何库函数，设计一个 跳表 。
#
# 跳表 是在 O(log(n)) 时间内完成增加、删除、搜索操作的数据结构。跳表相比于树堆与红黑树，其功能与性能相当，并且跳表的代码长度相较下更短，其设计思想与链表相似。
#
# 例如，一个跳表包含 [30, 40, 50, 60, 70, 90] ，然后增加 80、45 到跳表中，以下图的方式操作：
#
# [图示见题面]
#
# 跳表中有很多层，每一层是一个短的链表。在第一层的作用下，增加、删除和搜索操作的时间复杂度不超过 O(n)。跳表的每一个操作的平均时间复杂度是 O(log(n))，空间复杂度是 O(n)。
#
# 了解更多 : https://oi-wiki.org/ds/skiplist/
#
# 在本题中，你的设计应该要包含这些函数：
#
# - bool search(int target) : 返回target是否存在于跳表中。
#
# - void add(int num): 插入一个元素到跳表。
#
# - bool erase(int num): 在跳表中删除一个值，如果 num 不存在，直接返回false. 如果存在多个 num ，删除其中任意一个即可。
#
# 注意，跳表中可能存在多个相同的值，你的代码需要处理这种情况。
#
# 示例 1:
#
# 输入
# ["Skiplist", "add", "add", "add", "search", "add", "search", "erase", "erase", "search"]
# [[], [1], [2], [3], [0], [4], [1], [0], [1], [1]]
# 输出
# [null, null, null, null, false, null, true, false, true, false]
#
# 解释
# Skiplist skiplist = new Skiplist();
# skiplist.add(1);
# skiplist.add(2);
# skiplist.add(3);
# skiplist.search(0); // 返回 false
# skiplist.add(4);
# skiplist.search(1); // 返回 true
# skiplist.erase(0); // 返回 false，0 不在跳表中
# skiplist.erase(1); // 返回 true
# skiplist.search(1); // 返回 false，1 已被擦除
#
# 提示:
#
# - 0 <= num, target <= 2 * 10^4
#
# - 调用search, add, erase操作次数不大于 5 * 10^4
#
# 【算法思路】
# 1. 维护带虚拟头节点 head 的多层有序链表，每层作为下层的稀疏索引；findClosest 在当前层向右滑动至最后一个严格小于 target 的前驱节点。
# 2. search/add/erase 均从最高层 level - 1 逐层向下定位前驱：add 以概率 p 随机生成新节点层高 lv 并逐层插入；erase 在每层断开首个值等于 num 的节点并在末尾收缩空高层。
# 【图示推演】
# L2: head ----------------> 50 --------> null
# L1: head -------> 30 ----> 50 ---> 70 -> null
# L0: head -> 10 -> 30 -> 40 -> 50 -> 70 -> null
# search(40): L2停head -> L1停30 -> L0停30，查 next=40 命中!
# 【复杂度分析】
# 时间复杂度：search/add/erase 期望均为 O(log n)；空间复杂度：期望 O(n)。
# ============================================================================

class Node:
    __slots__ = ['val', 'next']

    def __init__(self, val: int, level: int):
        self.val = val
        self.next = [None] * level


class Skiplist:
    max_level = 32
    p = 0.25

    def __init__(self):
        self.head = Node(-1, self.max_level)
        self.level = 0

    def search(self, target: int) -> bool:
        curr = self.head
        for i in range(self.level - 1, -1, -1):
            # 在当前层向右移动至严格小于 target 的最右节点
            curr = self.find_closest(curr, i, target)
            if curr.next[i] and curr.next[i].val == target:
                return True
        return False

    def add(self, num: int) -> None:
        curr = self.head
        level = self.random_level()
        node = Node(num, level)
        self.level = max(self.level, level)
        for i in range(self.level - 1, -1, -1):
            curr = self.find_closest(curr, i, num)
            # 当前层在随机层高范围内时，将新节点链入该层
            if i < level:
                node.next[i] = curr.next[i]
                curr.next[i] = node

    def erase(self, num: int) -> bool:
        curr = self.head
        ok = False
        for i in range(self.level - 1, -1, -1):
            curr = self.find_closest(curr, i, num)
            if curr.next[i] and curr.next[i].val == num:
                curr.next[i] = curr.next[i].next[i]
                ok = True
        # 删除后收缩顶部不再包含节点的空层
        while self.level > 1 and self.head.next[self.level - 1] is None:
            self.level -= 1
        return ok

    def find_closest(self, curr: Node, level: int, target: int) -> Node:
        while curr.next[level] and curr.next[level].val < target:
            curr = curr.next[level]
        return curr

    def random_level(self) -> int:
        level = 1
        while level < self.max_level and random.random() < self.p:
            level += 1
        return level


# Your Skiplist object will be instantiated and called as such:
# obj = Skiplist()
# param_1 = obj.search(target)
# obj.add(num)
# param_3 = obj.erase(num)
