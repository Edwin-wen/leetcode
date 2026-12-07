// ============================================================================
// 380. O(1) 时间插入、删除和获取随机元素 - 方法一：哈希表 + 动态数组（尾交换删除）
//
// 【题目描述】
// 实现RandomizedSet 类：
//
// - RandomizedSet() 初始化 RandomizedSet 对象
//
// - bool insert(int val) 当元素 val 不存在时，向集合中插入该项，并返回 true ；否则，返回 false 。
//
// - bool remove(int val) 当元素 val 存在时，从集合中移除该项，并返回 true ；否则，返回 false 。
//
// - int getRandom() 随机返回现有集合中的一项（测试用例保证调用此方法时集合中至少存在一个元素）。每个元素应该有 相同的概率 被返回。
//
// 你必须实现类的所有函数，并满足每个函数的 平均 时间复杂度为 O(1) 。
//
// 示例：
//
// 输入
// ["RandomizedSet", "insert", "remove", "insert", "getRandom", "remove", "insert", "getRandom"]
// [[], [1], [2], [2], [], [1], [2], []]
// 输出
// [null, true, false, true, 2, true, false, 2]
//
// 解释
// RandomizedSet randomizedSet = new RandomizedSet();
// randomizedSet.insert(1); // 向集合中插入 1 。返回 true 表示 1 被成功地插入。
// randomizedSet.remove(2); // 返回 false ，表示集合中不存在 2 。
// randomizedSet.insert(2); // 向集合中插入 2 。返回 true 。集合现在包含 [1,2] 。
// randomizedSet.getRandom(); // getRandom 应随机返回 1 或 2 。
// randomizedSet.remove(1); // 从集合中移除 1 ，返回 true 。集合现在包含 [2] 。
// randomizedSet.insert(2); // 2 已在集合中，所以返回 false 。
// randomizedSet.getRandom(); // 由于 2 是集合中唯一的数字，getRandom 总是返回 2 。
//
// 提示：
//
// - -2^31 <= val <= 2^31 - 1
//
// - 最多调用 insert、remove 和 getRandom 函数 2 * 10^5 次
//
// - 在调用 getRandom 方法时，数据结构中 至少存在一个 元素。
//
// 【算法思路】
// 为了同时满足 O(1) 插入、O(1) 删除与 O(1) 等概率随机读取，将动态数组 q 与哈希表 d 配合使用：
//   - q 连续存储当前集合中的所有元素，用于 O(1) 按随机下标读取；
//   - d 记录每个元素 val 在数组 q 中对应的下标，用于 O(1) 判重与定位。
// 核心操作：
//   1）insert(val)：若 val 已在 d 中返回 false；否则记录 d[val] = len(q)，并把 val 追加到 q 末尾；
//   2）remove(val)：若 val 不在 d 中返回 false；否则查出下标 i = d[val]，
//      用 q 的末尾元素 last 覆盖 q[i]，并更新 d[last] = i，然后弹出 q 末尾并从 d 中删除 val
//      （注意先更新 d[last] 再删除 val，即使 val 本身就是末尾元素也能正确移除）；
//   3）getRandom()：在 [0, len(q) - 1] 内均匀随机生成一个下标并返回 q[idx]。
//
// 【图示推演】
// 操作序列：insert(10), insert(20), insert(30), remove(10)：
//   三次 insert 后：q = [10, 20, 30], d = {10:0, 20:1, 30:2}
//   remove(10)：查得 i = 0，末尾元素为 30
//     更新 d[30] = 0，覆盖 q[0] = 30 -> q = [30, 20, 30]
//     弹出 q 尾并删除 d[10] -> q = [30, 20], d = {30:0, 20:1}。
//
// 【复杂度分析】
// 时间复杂度：insert、remove、getRandom 均为均摊 O(1)；空间复杂度：O(n)，其中 n 为当前集合元素个数。
// ============================================================================

public class RandomizedSet {
    private Dictionary<int, int> d = new Dictionary<int, int>();
    private List<int> q = new List<int>();

    public RandomizedSet() {

    }

    public bool Insert(int val) {
        if (d.ContainsKey(val)) {
            return false;
        }
        // 在字典中记录 val 的存放下标，再追加至列表末尾
        d.Add(val, q.Count);
        q.Add(val);
        return true;
    }

    public bool Remove(int val) {
        if (!d.ContainsKey(val)) {
            return false;
        }
        // 用列表末尾元素填补待删位置 i 并同步修改其字典下标
        int i = d[val];
        d[q[q.Count - 1]] = i;
        q[i] = q[q.Count - 1];
        q.RemoveAt(q.Count - 1);
        // 先更新被换元素下标再移除 val，确保待删元素为末尾元素时同样正确
        d.Remove(val);
        return true;
    }

    public int GetRandom() {
        // 在 [0, q.Count) 范围内等概率随机取一个元素
        return q[new Random().Next(0, q.Count)];
    }
}

/**
 * Your RandomizedSet object will be instantiated and called as such:
 * RandomizedSet obj = new RandomizedSet();
 * bool param_1 = obj.Insert(val);
 * bool param_2 = obj.Remove(val);
 * int param_3 = obj.GetRandom();
 */
