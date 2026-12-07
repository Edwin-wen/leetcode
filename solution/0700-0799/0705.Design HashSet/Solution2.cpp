// clang-format off
// ============================================================================
// 705. 设计哈希集合 - 方法二：数组嵌套链表（拉链法哈希表）
//
// 【题目描述】
// 不使用任何内建的哈希表库设计一个哈希集合（HashSet）。
//
// 实现 MyHashSet 类：
//
// - void add(key) 向哈希集合中插入值 key 。
//
// - bool contains(key) 返回哈希集合中是否存在这个值 key 。
//
// - void remove(key) 将给定值 key 从哈希集合中删除。如果哈希集合中没有这个值，什么也不做。
//
// 示例：
//
// 输入：
// ["MyHashSet", "add", "add", "contains", "contains", "add", "contains", "remove", "contains"]
// [[], [1], [2], [1], [3], [2], [2], [2], [2]]
// 输出：
// [null, null, null, true, false, null, true, null, false]
//
// 解释：
// MyHashSet myHashSet = new MyHashSet();
// myHashSet.add(1); // set = [1]
// myHashSet.add(2); // set = [1, 2]
// myHashSet.contains(1); // 返回 True
// myHashSet.contains(3); // 返回 False ，（未找到）
// myHashSet.add(2); // set = [1, 2]
// myHashSet.contains(2); // 返回 True
// myHashSet.remove(2); // set = [1]
// myHashSet.contains(2); // 返回 False ，（已移除）
//
// 提示：
//
// - 0 <= key <= 10^6
//
// - 最多调用 10^4 次 add、remove 和 contains
//
// 【算法思路】
// 当键值域 U 远大于实际插入元素个数时，静态数组会造成较大空间浪费。采用拉链法（链地址法）构建定长桶哈希表，取桶数 SIZE = 1000，哈希函数为 hash(key) = key % SIZE。
// 每个桶底层是一个链表，用来存放哈希到同一桶位的所有冲突键：
// - contains(key)：定位到桶 idx = key % SIZE，线性遍历该桶链表查找是否存在 key；
// - add(key)：若尚未包含 key，则将 key 插入对应桶的链表中；
// - remove(key)：在对应桶的链表中找到并删除 key。
//
// 【图示推演】
// 假设 SIZE = 1000：
//   add(1)    -> idx = 1    -> data[1] = [1]
//   add(1001) -> idx = 1    -> data[1] = [1, 1001]（哈希冲突拉链存储）
//   contains(1001) -> 定位桶 1 顺序查找 -> 命中返回 true
//   remove(1) -> 定位桶 1 删除节点 1 -> data[1] = [1001]
//
// 【复杂度分析】
// - 时间复杂度：单次操作期望 O(n / SIZE)，其中 n 为当前集合元素个数，SIZE = 1000 为桶数。
// - 空间复杂度：O(n + SIZE)，桶数组占 O(SIZE)，所有链表节点共占 O(n)。
// ============================================================================
// clang-format on

class MyHashSet {
private:
    int size = 1000;
    vector<list<int>> data;

public:
    MyHashSet()
        : data(size) {
    }

    void add(int key) {
        // 避免在冲突链表中重复插入相同键
        if (contains(key)) {
            return;
        }
        // 计算桶索引并将新键追加到对应链表尾部
        int idx = hash(key);
        data[idx].push_back(key);
    }

    void remove(int key) {
        if (!contains(key)) {
            return;
        }
        int idx = hash(key);
        // 调用链表 remove 从对应桶中删除目标键
        data[idx].remove(key);
    }

    bool contains(int key) {
        // 定位所在桶并顺序扫描链表判断是否存在 key
        int idx = hash(key);
        for (auto it = data[idx].begin(); it != data[idx].end(); it++) {
            if ((*it) == key) {
                return true;
            }
        }
        return false;
    }

    int hash(int key) {
        // 取模散列将任意非负整数映射到 [0, size-1] 桶位
        return key % size;
    }
};

/**
 * Your MyHashSet object will be instantiated and called as such:
 * MyHashSet* obj = new MyHashSet();
 * obj->add(key);
 * obj->remove(key);
 * bool param_3 = obj->contains(key);
 */