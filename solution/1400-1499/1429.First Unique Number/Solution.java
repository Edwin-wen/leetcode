// clang-format off
// ============================================================================
// 1429. 第一个唯一数字 - 方法一：哈希表 + 有序集合（OrderedDict / LinkedHashSet）
// 【题目描述】
// 给定一系列整数，插入一个队列中，找出队列中第一个唯一整数。
//
// 实现 FirstUnique 类：
//
// - FirstUnique(int[] nums) 用数组里的数字初始化队列。
//
// - int showFirstUnique() 返回队列中的 第一个唯一 整数的值。如果没有唯一整数，返回 -1。（译者注：此方法不移除队列中的任何元素）
//
// - void add(int value) 将 value 插入队列中。
//
// 示例 1：
//
// 输入：
// ["FirstUnique","showFirstUnique","add","showFirstUnique","add","showFirstUnique","add","showFirstUnique"]
// [[[2,3,5]],[],[5],[],[2],[],[3],[]]
// 输出：
// [null,2,null,2,null,3,null,-1]
// 解释：
// FirstUnique firstUnique = new FirstUnique([2,3,5]);
// firstUnique.showFirstUnique(); // 返回 2
// firstUnique.add(5); // 此时队列为 [2,3,5,5]
// firstUnique.showFirstUnique(); // 返回 2
// firstUnique.add(2); // 此时队列为 [2,3,5,5,2]
// firstUnique.showFirstUnique(); // 返回 3
// firstUnique.add(3); // 此时队列为 [2,3,5,5,2,3]
// firstUnique.showFirstUnique(); // 返回 -1
//
// 示例 2：
//
// 输入：
// ["FirstUnique","showFirstUnique","add","add","add","add","add","showFirstUnique"]
// [[[7,7,7,7,7,7]],[],[7],[3],[3],[7],[17],[]]
// 输出：
// [null,-1,null,null,null,null,null,17]
// 解释：
// FirstUnique firstUnique = new FirstUnique([7,7,7,7,7,7]);
// firstUnique.showFirstUnique(); // 返回 -1
// firstUnique.add(7); // 此时队列为 [7,7,7,7,7,7,7]
// firstUnique.add(3); // 此时队列为 [7,7,7,7,7,7,7,3]
// firstUnique.add(3); // 此时队列为 [7,7,7,7,7,7,7,3,3]
// firstUnique.add(7); // 此时队列为 [7,7,7,7,7,7,7,3,3,7]
// firstUnique.add(17); // 此时队列为 [7,7,7,7,7,7,7,3,3,7,17]
// firstUnique.showFirstUnique(); // 返回 17
//
// 示例 3：
//
// 输入：
// ["FirstUnique","showFirstUnique","add","showFirstUnique"]
// [[[809]],[],[809],[]]
// 输出：
// [null,809,null,-1]
// 解释：
// FirstUnique firstUnique = new FirstUnique([809]);
// firstUnique.showFirstUnique(); // 返回 809
// firstUnique.add(809); // 此时队列为 [809,809]
// firstUnique.showFirstUnique(); // 返回 -1
//
// 提示：
//
// - 1
//
// - 1
//
// - 1
//
// - 最多调用 5000 次 showFirstUnique 和 add 。
//
// 【算法思路】
// 需要同时支持动态插入与 O(1) 查询「最早出现且当前仅出现一次的数字」。
// 使用哈希表 cnt 记录每个数字的累计出现频次，同时使用保持插入顺序的集合 unique（Java 的 LinkedHashSet、Python 的 OrderedDict）实时维护当前所有频次恰为 1 的数字。
// 调用 add(value) 时递增 cnt[value]：若频次变为 1 则加入 unique 尾部；若频次大于 1 则立即从 unique 中删除。调用 showFirstUnique() 时，直接返回 unique 的首个元素（为空则返回 -1）。
// 【图示推演】
// 初始化 [2, 3, 5] -> cnt={2:1, 3:1, 5:1}, unique=[2, 3, 5]
// showFirstUnique() -> 队首 2
// add(5) -> cnt[5]=2, 从 unique 删除 5 -> unique=[2, 3]
// add(2) -> cnt[2]=2, 从 unique 删除 2 -> unique=[3]
// showFirstUnique() -> 队首 3
// 【复杂度分析】
// 时间复杂度：初始化 O(n)，showFirstUnique 与 add 均为 O(1)。
// 空间复杂度：O(n + q)，其中 n 为初始数组长度，q 为 add 调用次数。
// ============================================================================
// clang-format on

class FirstUnique {
    private Map<Integer, Integer> cnt = new HashMap<>();
    private Set<Integer> unique = new LinkedHashSet<>();

    public FirstUnique(int[] nums) {
        for (int v : nums) {
            cnt.put(v, cnt.getOrDefault(v, 0) + 1);
        }
        for (int v : nums) {
            if (cnt.get(v) == 1) {
                // 将初始仅出现一次的元素按顺序存入 LinkedHashSet
                unique.add(v);
            }
        }
    }

    public int showFirstUnique() {
        // O(1) 返回有序集合中的首个唯一元素
        return unique.isEmpty() ? -1 : unique.iterator().next();
    }

    public void add(int value) {
        cnt.put(value, cnt.getOrDefault(value, 0) + 1);
        if (cnt.get(value) == 1) {
            // 频次首次为 1 时加入有序集合，重复出现时立即移除
            unique.add(value);
        } else {
            unique.remove(value);
        }
    }
}

/**
 * Your FirstUnique object will be instantiated and called as such:
 * FirstUnique obj = new FirstUnique(nums);
 * int param_1 = obj.showFirstUnique();
 * obj.add(value);
 */