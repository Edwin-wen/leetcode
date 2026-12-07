// clang-format off
// ============================================================================
// 2080. 区间内查询数字的频率 - 方法一：哈希表 + 二分查找
//
// 【题目描述】
// 请你设计一个数据结构，它能求出给定子数组内一个给定值的 频率 。
//
// 子数组中一个值的 频率 指的是这个子数组中这个值的出现次数。
//
// 请你实现 RangeFreqQuery 类：
//
// - RangeFreqQuery(int[] arr) 用下标从 0 开始的整数数组 arr 构造一个类的实例。
//
// - int query(int left, int right, int value) 返回子数组 arr[left...right] 中 value 的 频率 。
//
// 一个 子数组 指的是数组中一段连续的元素。arr[left...right] 指的是 nums 中包含下标 left 和 right 在内 的中间一段连续元素。
//
// 示例 1：
//
// 输入：
// ["RangeFreqQuery", "query", "query"]
// [[[12, 33, 4, 56, 22, 2, 34, 33, 22, 12, 34, 56]], [1, 2, 4], [0, 11, 33]]
// 输出：
// [null, 1, 2]
//
// 解释：
// RangeFreqQuery rangeFreqQuery = new RangeFreqQuery([12, 33, 4, 56, 22, 2, 34, 33, 22, 12, 34, 56]);
// rangeFreqQuery.query(1, 2, 4); // 返回 1 。4 在子数组 [33, 4] 中出现 1 次。
// rangeFreqQuery.query(0, 11, 33); // 返回 2 。33 在整个子数组中出现 2 次。
//
// 提示：
//
// - 1 <= arr.length <= 10^5
//
// - 1 <= arr[i], value <= 10^4
//
// - 0 <= left <= right < arr.length
//
// - 调用 query 不超过 10^5 次。
//
// 【算法思路】
// 1. 数组 arr 静态不变，但需要频繁查询区间 [left, right] 内某值 value 的出现次数。
// 2. 构造时遍历 arr，用哈希表 g 记录每个值出现的所有下标，由于按顺序遍历，每个下标列表天然升序。
// 3. 查询时若 value 不在哈希表中直接返回 0；否则在对应下标列表中两次二分查找：第一个 >= left 的位置 l 与第一个 > right（即 >= right + 1）的位置 r，二者之差 r - l 即为区间内频率。
//
// 【图示推演】
// arr = [12, 33, 4, 56, 22, 2, 34, 33, 22, 12, 34, 56]
// g[33] = [1, 7]   (升序下标列表)
// query(0, 11, 33):
//   l = lower_bound([1, 7], 0)  = 0  (指向下标 1)
//   r = lower_bound([1, 7], 12) = 2  (指向末尾)
//   频率 = r - l = 2 - 0 = 2
//
// 【复杂度分析】
// 时间复杂度：构造 O(n)，单次查询 O(log n)，其中 n 为数组长度。
// 空间复杂度：O(n)，哈希表共存储 n 个下标。
// ============================================================================
// clang-format on

class RangeFreqQuery {
    private Map<Integer, List<Integer>> g = new HashMap<>();

    public RangeFreqQuery(int[] arr) {
        for (int i = 0; i < arr.length; ++i) {
            // 初始化并追加该值对应的升序下标
            g.computeIfAbsent(arr[i], k -> new ArrayList<>()).add(i);
        }
    }

    public int query(int left, int right, int value) {
        if (!g.containsKey(value)) {
            return 0;
        }
        var idx = g.get(value);
        // 二分查找 left 位置，若返回负值则转换为应插入下标
        int l = Collections.binarySearch(idx, left);
        l = l < 0 ? -l - 1 : l;
        // 二分查找 right + 1 位置，计算区间内元素个数
        int r = Collections.binarySearch(idx, right + 1);
        r = r < 0 ? -r - 1 : r;
        return r - l;
    }
}

/**
 * Your RangeFreqQuery object will be instantiated and called as such:
 * RangeFreqQuery obj = new RangeFreqQuery(arr);
 * int param_1 = obj.query(left,right,value);
 */