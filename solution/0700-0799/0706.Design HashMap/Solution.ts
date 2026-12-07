// ============================================================================
// 706. 设计哈希映射 - 方法一：静态数组实现
//
// 【题目描述】
// 不使用任何内建的哈希表库设计一个哈希映射（HashMap）。
//
// 实现 MyHashMap 类：
//
// - MyHashMap() 用空映射初始化对象
//
// - void put(int key, int value) 向 HashMap 插入一个键值对 (key, value) 。如果 key 已经存在于映射中，则更新其对应的值 value 。
//
// - int get(int key) 返回特定的 key 所映射的 value ；如果映射中不包含 key 的映射，返回 -1 。
//
// - void remove(key) 如果映射中存在 key 的映射，则移除 key 和它所对应的 value 。
//
// 示例：
//
// 输入：
// ["MyHashMap", "put", "put", "get", "get", "put", "get", "remove", "get"]
// [[], [1, 1], [2, 2], [1], [3], [2, 1], [2], [2], [2]]
// 输出：
// [null, null, null, 1, -1, null, 1, null, -1]
//
// 解释：
// MyHashMap myHashMap = new MyHashMap();
// myHashMap.put(1, 1); // myHashMap 现在为 [[1,1]]
// myHashMap.put(2, 2); // myHashMap 现在为 [[1,1], [2,2]]
// myHashMap.get(1); // 返回 1 ，myHashMap 现在为 [[1,1], [2,2]]
// myHashMap.get(3); // 返回 -1（未找到），myHashMap 现在为 [[1,1], [2,2]]
// myHashMap.put(2, 1); // myHashMap 现在为 [[1,1], [2,1]]（更新已有的值）
// myHashMap.get(2); // 返回 1 ，myHashMap 现在为 [[1,1], [2,1]]
// myHashMap.remove(2); // 删除键为 2 的数据，myHashMap 现在为 [[1,1]]
// myHashMap.get(2); // 返回 -1（未找到），myHashMap 现在为 [[1,1]]
//
// 提示：
//
// - 0 <= key, value <= 10^6
//
// - 最多调用 10^4 次 put、get 和 remove 方法
//
// 【算法思路】
// 题目中键 key 与值 value 均位于非负区间 [0, 10^6]，且合法值非负，因此可以选用 -1 作为「键不存在」的哨兵标志。
// 预先开辟长度为 1000001 的整型数组 data，构造时将所有位置初始化为 -1。
// put(key, value) 直接令 data[key] = value；get(key) 直接返回 data[key]（未放入或已删除的位置恰好为 -1）；remove(key) 将 data[key] 恢复为 -1 即可。
//
// 【图示推演】
// 示例：put(1, 1) -> put(2, 2) -> get(1) -> get(3) -> put(2, 1) -> remove(2) -> get(2)
//   初始: data[*] = -1
//   put(1,1), put(2,2) -> data[1]=1, data[2]=2
//   get(1)=1, get(3)=-1
//   put(2,1) -> data[2]=1
//   remove(2) -> data[2]=-1 -> get(2)=-1
//
// 【复杂度分析】
// - 时间复杂度：put、get、remove 每次操作均为严格 O(1)。
// - 空间复杂度：O(U)，其中 U = 1000001 为键的值域大小。
// ============================================================================

class MyHashMap {
    data: Array<number>;
    constructor() {
        // 初始化长度为 10^6 + 1 的数组，默认填充哨兵 -1
        this.data = new Array(10 ** 6 + 1).fill(-1);
    }

    put(key: number, value: number): void {
        // 写入或更新键 key 对应的值
        this.data[key] = value;
    }

    get(key: number): number {
        // 直接按索引读取映射值
        return this.data[key];
    }

    remove(key: number): void {
        // 恢复为 -1 删除该键
        this.data[key] = -1;
    }
}

/**
 * Your MyHashMap object will be instantiated and called as such:
 * var obj = new MyHashMap()
 * obj.put(key,value)
 * var param_2 = obj.get(key)
 * obj.remove(key)
 */
