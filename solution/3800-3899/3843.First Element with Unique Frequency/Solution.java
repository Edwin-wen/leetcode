// clang-format off
// ============================================================================
// 3843. 频率唯一的第一个元素 - 方法一：哈希表
//
// 【算法思路】
// 需要找到从左到右第一个满足「自身出现次数在所有不同元素的出现次数中唯一」的元素。
// 使用两层哈希表计数：先用 cnt 统计每个元素的出现次数；再用 freq 统计每种出现次数被多少个不同元素共享；最后按原顺序扫描 nums，遇到首个满足 freq[cnt[x]] == 1 的元素直接返回，若无则返回 -1。
//
// 【图示推演】
// 以 nums = [20, 10, 30, 30] 为例：
//   1. cnt  = {20: 1, 10: 1, 30: 2}
//   2. freq = {1: 2, 2: 1} (频次 1 有 2 个数，频次 2 仅有 1 个数)
//   3. 从左扫描: 20(freq[1]=2), 10(freq[1]=2), 30(freq[2]=1 命中) -> 返回 30。
//
// 【复杂度分析】
// - 时间复杂度：O(n)，三次线性遍历完成两层计数与结果查找。
// - 空间复杂度：O(n)，两个哈希表最多存储 O(n) 个键值对。
// ============================================================================
// clang-format on

class Solution {
    public int firstUniqueFreq(int[] nums) {
        Map<Integer, Integer> cnt = new HashMap<>();
        for (int x : nums) {
            // 统计每个元素在数组中的出现次数 cnt[x]
            cnt.merge(x, 1, Integer::sum);
        }
        Map<Integer, Integer> freq = new HashMap<>();
        for (int v : cnt.values()) {
            // 统计每种出现次数 v 对应的不同元素个数 freq[v]
            freq.merge(v, 1, Integer::sum);
        }
        for (int x : nums) {
            // 按原序查找首个出现频率唯一的元素
            if (freq.get(cnt.get(x)) == 1) {
                return x;
            }
        }
        return -1;
    }
}
