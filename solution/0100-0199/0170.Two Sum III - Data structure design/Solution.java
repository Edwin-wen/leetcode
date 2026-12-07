// clang-format off
// ============================================================================
// 170. 两数之和 III - 数据结构设计 - 方法一：哈希表
//
// 【题目描述】
// 设计一个接收整数流的数据结构，该数据结构支持检查是否存在两数之和等于特定值。
//
// 实现 TwoSum 类：
//
// - TwoSum() 使用空数组初始化 TwoSum 对象
//
// - void add(int number) 向数据结构添加一个数 number
//
// - boolean find(int value) 寻找数据结构中是否存在一对整数，使得两数之和与给定的值相等。如果存在，返回 true ；否则，返回 false 。
//
// 示例：
//
// 输入：
// ["TwoSum", "add", "add", "add", "find", "find"]
// [[], [1], [3], [5], [4], [7]]
// 输出：
// [null, null, null, null, true, false]
//
// 解释：
// TwoSum twoSum = new TwoSum();
// twoSum.add(1); // [] --> [1]
// twoSum.add(3); // [1] --> [1,3]
// twoSum.add(5); // [1,3] --> [1,3,5]
// twoSum.find(4); // 1 + 3 = 4，返回 true
// twoSum.find(7); // 没有两个整数加起来等于 7 ，返回 false
//
// 提示：
//
// - -10^5 <= number <= 10^5
//
// - -2^31 <= value <= 2^31 - 1
//
// - 最多调用 10^4 次 add 和 find
//
// 【算法思路】
// 数据结构需支持动态插入（add）和两数之和查询（find）。使用哈希表 cnt 记录每个加入整数的出现频次。
// add(number)：直接将 cnt[number] 自增 1，保证插入为 O(1) 时间。
// find(value)：枚举哈希表中每个去重后的键 x（频次为 v），计算补数 y = value - x。
// 若 y 存在于 cnt 中，还需区分「两数不同（x != y）」与「两数相同（x == y 且 v > 1）」两种情况，防止同一元素被重复使用。
//
// 【图示推演】
// 操作序列: add(1), add(3), add(5), find(4), find(7)
//   三次 add 后 cnt = {1:1, 3:1, 5:1}
//   find(4): 遍历到 x=1, y=4-1=3, 3 in cnt 且 1 != 3 -> 返回 true
//   find(7): x=1->y=6(无), x=3->y=4(无), x=5->y=2(无) -> 返回 false
//
// 【复杂度分析】
// 时间复杂度：add 为 O(1)，find 为 O(n)，其中 n 为当前已添加的不同数字个数。
// 空间复杂度：O(n)，哈希表存储所有出现过的数字及其频次。
// ============================================================================
// clang-format on

class TwoSum {
    private Map<Integer, Integer> cnt = new HashMap<>();

    public TwoSum() {
    }

    public void add(int number) {
        // 使用 merge 累加数字出现频次
        cnt.merge(number, 1, Integer::sum);
    }

    public boolean find(int value) {
        // 遍历去重键集合，查找是否存在配对补数
        for (var e : cnt.entrySet()) {
            int x = e.getKey(), v = e.getValue();
            int y = value - x;
            // 若补数等于自身，必须保证该数字至少被添加过两次
            if (cnt.containsKey(y) && (x != y || v > 1)) {
                return true;
            }
        }
        return false;
    }
}

/**
 * Your TwoSum object will be instantiated and called as such:
 * TwoSum obj = new TwoSum();
 * obj.add(number);
 * boolean param_2 = obj.find(value);
 */