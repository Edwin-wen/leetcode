// clang-format off
// ============================================================================
// 703. 数据流中的第 K 大元素 - 方法一：优先队列（小根堆）
//
// 【题目描述】
// 设计一个找到数据流中第 k 大元素的类（class）。注意是排序后的第 k 大元素，不是第 k 个不同的元素。
//
// 请实现 KthLargest 类：
//
// - KthLargest(int k, int[] nums) 使用整数 k 和整数流 nums 初始化对象。
//
// - int add(int val) 将 val 插入数据流 nums 后，返回当前数据流中第 k 大的元素。
//
// 示例 1：
//
// 输入：
//
// ["KthLargest", "add", "add", "add", "add", "add"]
//
// [[3, [4, 5, 8, 2]], [3], [5], [10], [9], [4]]
//
// 输出：[null, 4, 5, 5, 8, 8]
//
// 解释：
//
// KthLargest kthLargest = new KthLargest(3, [4, 5, 8, 2]);
//
// kthLargest.add(3); // 返回 4
//
// kthLargest.add(5); // 返回 5
//
// kthLargest.add(10); // 返回 5
//
// kthLargest.add(9); // 返回 8
//
// kthLargest.add(4); // 返回 8
//
// 示例 2：
//
// 输入：
//
// ["KthLargest", "add", "add", "add", "add"]
//
// [[4, [7, 7, 7, 7, 8, 3]], [2], [10], [9], [9]]
//
// 输出：[null, 7, 7, 7, 8]
//
// 解释：
//
// KthLargest kthLargest = new KthLargest(4, [7, 7, 7, 7, 8, 3]);
//
// kthLargest.add(2); // 返回 7
//
// kthLargest.add(10); // 返回 7
//
// kthLargest.add(9); // 返回 7
//
// kthLargest.add(9); // 返回 8
//
// 提示：
//
// - 0 <= nums.length <= 10^4
//
// - 1 <= k <= nums.length + 1
//
// - -10^4 <= nums[i] <= 10^4
//
// - -10^4 <= val <= 10^4
//
// - 最多调用 add 方法 10^4 次
//
// 【算法思路】
// 要动态追踪数据流中第 k 大的元素，只需实时保留迄今为止出现过的「最大的 k 个元素」，更小的历史元素绝不可能再次成为第 k 大，可以直接丢弃。
// 使用一个大小上限为 k 的小根堆 minQ 来保存这最大的 k 个数：堆顶恰好是这 k 个数中最小的一个，即全数据流的第 k 大元素。
// 初始化时依次将 nums 中所有元素调用 add 加入小根堆；每次 add(val) 时先将 val 入堆，若堆大小超过 k 则立即弹出堆顶最小值，随后直接返回堆顶即可。
//
// 【图示推演】
// 示例：k = 3, nums = [4, 5, 8, 2]
// 初始化依次 add：
//   +4 -> [4]; +5 -> [4,5]; +8 -> [4,5,8]; +2 -> [2,4,5,8] 超 3 弹 2 -> 堆 [4,5,8]
// 后续调用：
//   add(3)  -> [3,4,5,8] 弹 3 -> 堆 [4,5,8] -> 堆顶 4
//   add(5)  -> [4,5,5,8] 弹 4 -> 堆 [5,5,8] -> 堆顶 5
//   add(10) -> [5,5,8,10] 弹 5 -> 堆 [5,8,10] -> 堆顶 5
//
// 【复杂度分析】
// - 时间复杂度：初始化 O(n log k)，单次 add 操作 O(log k)，其中 n 为初始数组 nums 长度。
// - 空间复杂度：O(k)，小根堆中最多同时维护 k + 1 个元素。
// ============================================================================
// clang-format on

class KthLargest {
    private PriorityQueue<Integer> minQ;
    private int k;

    public KthLargest(int k, int[] nums) {
        this.k = k;
        minQ = new PriorityQueue<>(k);
        // 构造时将初始数组元素逐个插入小根堆
        for (int x : nums) {
            add(x);
        }
    }

    public int add(int val) {
        // 新元素入堆
        minQ.offer(val);
        // 堆大小超出 k 时弹出最小元素，确保堆中仅存最大的 k 个值
        if (minQ.size() > k) {
            minQ.poll();
        }
        // 堆顶即为实时第 k 大元素
        return minQ.peek();
    }
}

/**
 * Your KthLargest object will be instantiated and called as such:
 * KthLargest obj = new KthLargest(k, nums);
 * int param_1 = obj.add(val);
 */