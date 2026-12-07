// clang-format off
// ============================================================================
// 379. 电话目录管理系统 - 方法一：哈希集合维护可用号码池
//
// 【题目描述】
// 设计一个电话目录管理系统，一开始有 maxNumbers 个位置能够储存号码。系统应该存储号码，检查某个位置是否为空，并清空给定的位置。
//
// 实现 PhoneDirectory 类：
//
// - PhoneDirectory(int maxNumbers) 电话目录初始有 maxNumbers 个可用位置。
//
// - int get() 提供一个未分配给任何人的号码。如果没有可用号码则返回 -1。
//
// - bool check(int number) 如果位置 number 可用返回 true 否则返回 false。
//
// - void release(int number) 回收或释放位置 number。
//
// 示例 1：
//
// 输入：
// ["PhoneDirectory", "get", "get", "check", "get", "check", "release", "check"]
// [[3], [], [], [2], [], [2], [2], [2]]
// 输出：
// [null, 0, 1, true, 2, false, null, true]
//
// 解释：
// PhoneDirectory phoneDirectory = new PhoneDirectory(3);
// phoneDirectory.get(); // 它可以返回任意可用的数字。这里我们假设它返回 0。
// phoneDirectory.get(); // 假设它返回 1。
// phoneDirectory.check(2); // 数字 2 可用，所以返回 true。
// phoneDirectory.get(); // 返回剩下的唯一一个数字 2。
// phoneDirectory.check(2); // 数字 2 不再可用，所以返回 false。
// phoneDirectory.release(2); // 将数字 2 释放回号码池。
// phoneDirectory.check(2); // 数字 2 重新可用，返回 true。
//
// 提示：
//
// - 1 <= maxNumbers <= 10^4
//
// - 0 <= number < maxNumbers
//
// - get，check 和 release 最多被调用 2 * 10^4 次。
//
// 【算法思路】
// 电话目录共有 0 到 maxNumbers - 1 这 maxNumbers 个号码，需要支持 O(1) 的分配 get、查询 check 与回收 release。
// 使用哈希集合 available 维护当前所有尚未分配的空闲号码，初始化时将 0 .. maxNumbers - 1 全部放入集合：
//   - get()：若 available 为空则返回 -1；否则从集合中任取并移除一个元素返回；
//   - check(number)：直接判断 number 是否存在于 available 中；
//   - release(number)：将 number 重新插入 available（若本就空闲，集合自动去重无副作用）。
//
// 【图示推演】
// 示例 maxNumbers = 3，初始 available = {0, 1, 2}：
//   get() -> 取出 0，available = {1, 2}
//   get() -> 取出 1，available = {2}
//   check(2) -> 2 在集合中 -> true
//   get() -> 取出 2，available = {}；此时若再 get() 返回 -1
//   release(2) -> available = {2} -> check(2) 返回 true。
//
// 【复杂度分析】
// 时间复杂度：初始化 O(maxNumbers)，get、check、release 均为均摊 O(1)；空间复杂度：O(maxNumbers)。
// ============================================================================
// clang-format on

class PhoneDirectory {
    private Set<Integer> available = new HashSet<>();

    public PhoneDirectory(int maxNumbers) {
        for (int i = 0; i < maxNumbers; ++i) {
            // 初始化把全部可用编号放入 HashSet
            available.add(i);
        }
    }

    public int get() {
        if (available.isEmpty()) {
            return -1;
        }
        // 通过迭代器获取一个可用号码并从集合中移除
        int x = available.iterator().next();
        available.remove(x);
        return x;
    }

    public boolean check(int number) {
        // 判断 number 是否处于可用集合中
        return available.contains(number);
    }

    public void release(int number) {
        // 释放号码即将其加回可用集合
        available.add(number);
    }
}

/**
 * Your PhoneDirectory object will be instantiated and called as such:
 * PhoneDirectory obj = new PhoneDirectory(maxNumbers);
 * int param_1 = obj.get();
 * boolean param_2 = obj.check(number);
 * obj.release(number);
 */