// ============================================================================
// 2349. 设计数字容器系统 - 方法一：哈希表 + 有序集合
//
// 【题目描述】
// 设计一个数字容器系统，可以实现以下功能：
//
// - 在系统中给定下标处 插入 或者 替换 一个数字。
//
// - 返回 系统中给定数字的最小下标。
//
// 请你实现一个 NumberContainers 类：
//
// - NumberContainers() 初始化数字容器系统。
//
// - void change(int index, int number) 在下标 index 处填入 number 。如果该下标 index 处已经有数字了，那么用 number 替换该数字。
//
// - int find(int number) 返回给定数字 number 在系统中的最小下标。如果系统中没有 number ，那么返回 -1 。
//
// 示例：
//
// 输入：
// ["NumberContainers", "find", "change", "change", "change", "change", "find", "change", "find"]
// [[], [10], [2, 10], [1, 10], [3, 10], [5, 10], [10], [1, 20], [10]]
// 输出：
// [null, -1, null, null, null, null, 1, null, 2]
//
// 解释：
// NumberContainers nc = new NumberContainers();
// nc.find(10); // 没有数字 10 ，所以返回 -1 。
// nc.change(2, 10); // 容器中下标为 2 处填入数字 10 。
// nc.change(1, 10); // 容器中下标为 1 处填入数字 10 。
// nc.change(3, 10); // 容器中下标为 3 处填入数字 10 。
// nc.change(5, 10); // 容器中下标为 5 处填入数字 10 。
// nc.find(10); // 数字 10 所在的下标为 1 ，2 ，3 和 5 。因为最小下标为 1 ，所以返回 1 。
// nc.change(1, 20); // 容器中下标为 1 处填入数字 20 。注意，下标 1 处之前为 10 ，现在被替换为 20 。
// nc.find(10); // 数字 10 所在下标为 2 ，3 和 5 。最小下标为 2 ，所以返回 2 。
//
// 提示：
//
// - 1 <= index, number <= 10^9
//
// - 调用 change 和 find 的 总次数 不超过 10^5 次。
//
// 【算法思路】
// 维护两个映射：哈希表 d 记录「下标 -> 当前数字」，哈希表 g 记录「数字 -> 该数字所有下标组成的有序集合」。
// 执行 change(index, number) 时，若 index 原先已有数字 oldNumber，先从 g[oldNumber] 中删除 index，再更新 d[index] = number 并将 index 插入 g[number]；执行 find(number) 时直接取 g[number] 的最小元素即可。
//
// 【图示推演】
// 操作序列：change(2, 10) -> change(1, 10) -> find(10) -> change(1, 20) -> find(10)
// 1. change(2,10), change(1,10): d={2:10, 1:10}, g[10]={1, 2}
// 2. find(10): 取 g[10] 首元 -> 返回 1
// 3. change(1,20): 从 g[10] 删除 1，d[1]=20，加入 g[20]={1} -> g[10]={2}
// 4. find(10): 取 g[10] 首元 -> 返回 2
//
// 【复杂度分析】
// 时间复杂度：change 为 O(log n)，find 为 O(1)（或 O(log n) 取决于有序集合实现）。
// 空间复杂度：O(n)，其中 n 为插入过的下标数量。
// ============================================================================

public class NumberContainers {
    private Dictionary<int, int> d = new Dictionary<int, int>();
    private Dictionary<int, SortedSet<int>> g = new Dictionary<int, SortedSet<int>>();

    public NumberContainers() {
    }

    public void Change(int index, int number) {
        if (d.TryGetValue(index, out int oldNumber)) {
            // 下标已有旧数字时，将其从旧数字的 SortedSet 中移除
            g[oldNumber].Remove(index);
        }
        d[index] = number;
        if (!g.ContainsKey(number)) {
            g[number] = new SortedSet<int>();
        }
        // 将下标加入新数字对应的有序集合
        g[number].Add(index);
    }

    public int Find(int number) {
        if (!g.ContainsKey(number) || g[number].Count == 0) {
            return -1;
        }
        // 返回该数字有序集合中的最小下标
        return g[number].Min;
    }
}

/**
 * Your NumberContainers object will be instantiated and called as such:
 * NumberContainers obj = new NumberContainers();
 * obj.Change(index, number);
 * int param_2 = obj.Find(number);
 */
