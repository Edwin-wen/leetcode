// clang-format off
// ============================================================================
// 2653. 滑动子数组的美丽值 - 方法二：双优先队列（大小根堆） + 延迟删除
// 【题目描述】
// 给你一个长度为 n 的整数数组 nums ，请你求出每个长度为 k 的子数组的 美丽值 。
//
// 一个子数组的 美丽值 定义为：如果子数组中第 x 小整数 是 负数 ，那么美丽值为第 x 小的数，否则美丽值为 0 。
//
// 请你返回一个包含 n - k + 1 个整数的数组，依次 表示数组中从第一个下标开始，每个长度为 k 的子数组的 美丽值 。
//
// -
//
// 子数组指的是数组中一段连续 非空 的元素序列。
//
// 示例 1：
//
// 输入：nums = [1,-1,-3,-2,3], k = 3, x = 2
// 输出：[-1,-2,-2]
// 解释：总共有 3 个 k = 3 的子数组。
// 第一个子数组是 [1, -1, -3] ，第二小的数是负数 -1 。
// 第二个子数组是 [-1, -3, -2] ，第二小的数是负数 -2 。
// 第三个子数组是 [-3, -2, 3] ，第二小的数是负数 -2 。
//
// 示例 2：
//
// 输入：nums = [-1,-2,-3,-4,-5], k = 2, x = 2
// 输出：[-1,-2,-3,-4]
// 解释：总共有 4 个 k = 2 的子数组。
// [-1, -2] 中第二小的数是负数 -1 。
// [-2, -3] 中第二小的数是负数 -2 。
// [-3, -4] 中第二小的数是负数 -3 。
// [-4, -5] 中第二小的数是负数 -4 。
//
// 示例 3：
//
// 输入：nums = [-3,1,2,-3,0,-3], k = 2, x = 1
// 输出：[-3,0,-3,-3,-3]
// 解释：总共有 5 个 k = 2 的子数组。
// [-3, 1] 中最小的数是负数 -3 。
// [1, 2] 中最小的数不是负数，所以美丽值为 0 。
// [2, -3] 中最小的数是负数 -3 。
// [-3, 0] 中最小的数是负数 -3 。
// [0, -3] 中最小的数是负数 -3 。
//
// 提示：
//
// - n == nums.length
//
// - 1 <= n <= 10^5
//
// - 1 <= k <= n
//
// - 1 <= x <= k
//
// - -50 <= nums[i] <= 50
//
// 【算法思路】
// 只将窗口中的负数放入对偶堆 MedianFinder 中：大根堆 small 维护当前最小的至多 x 个负数，小根堆 large 维护其余负数。
// 借助延迟删除哈希表 delayed 与逻辑大小 smallSize/largeSize 处理滑出窗口的负数，并通过 prune 惰性清理堆顶已删除元素，通过 rebalance 维持 smallSize == min(总负数个数, x)。
// 每次查询时，若 smallSize == x 则 small 堆顶即为第 x 小的负数，否则返回 0。
// 【图示推演】
// nums = [1, -1, -3, -2, 3], k = 3, x = 2：
//   初始窗口 [1, -1, -3]: 仅插入负数 -> small=[-1, -3], large=[] -> smallSize=2 -> top=-1
//   滑入 -2 滑出 1: 插入 -2 -> small=[-2, -3], large=[-1] -> top=-2
//   滑入 3 滑出 -1: 标记 delayed[-1]=1 并清理 -> small=[-2, -3] -> top=-2
// 【复杂度分析】
// 时间复杂度：O(n log k)，每个元素至多入堆出堆常数次。
// 空间复杂度：O(k)，双堆与延迟删除表最多保存窗口内元素。
// ============================================================================
// clang-format on

class MedianFinder {
    // small 为大根堆存最小的 x 个负数，large 为小根堆存其余负数
    private PriorityQueue<Integer> small = new PriorityQueue<>(Comparator.reverseOrder());
    private PriorityQueue<Integer> large = new PriorityQueue<>();
    private Map<Integer, Integer> delayed = new HashMap<>();
    private int smallSize;
    private int largeSize;
    private int x;

    public MedianFinder(int x) {
        this.x = x;
    }

    public void addNum(int num) {
        if (smallSize < x || num <= small.peek()) {
            small.offer(num);
            ++smallSize;
        } else {
            large.offer(num);
            ++largeSize;
        }
        rebalance();
    }

    public int find() {
        return smallSize == x ? small.peek() : 0;
    }

    public void removeNum(int num) {
        delayed.merge(num, 1, Integer::sum);
        if (num <= small.peek()) {
            --smallSize;
            if (num == small.peek()) {
                prune(small);
            }
        } else {
            --largeSize;
            if (num == large.peek()) {
                prune(large);
            }
        }
        rebalance();
    }

    private void prune(PriorityQueue<Integer> pq) {
        // 惰性清理堆顶已标记延迟删除的元素
        while (!pq.isEmpty() && delayed.containsKey(pq.peek())) {
            if (delayed.merge(pq.peek(), -1, Integer::sum) == 0) {
                delayed.remove(pq.peek());
            }
            pq.poll();
        }
    }

    private void rebalance() {
        // 平衡两堆逻辑大小，保证查询时 small.peek() 即第 x 小负数
        if (smallSize > x) {
            large.offer(small.poll());
            --smallSize;
            ++largeSize;
            prune(small);
        } else if (smallSize < x && largeSize > 0) {
            small.offer(large.poll());
            --largeSize;
            ++smallSize;
            prune(large);
        }
    }
}

class Solution {
    public int[] getSubarrayBeauty(int[] nums, int k, int x) {
        MedianFinder finder = new MedianFinder(x);
        for (int i = 0; i < k; ++i) {
            if (nums[i] < 0) {
                finder.addNum(nums[i]);
            }
        }
        int n = nums.length;
        int[] ans = new int[n - k + 1];
        ans[0] = finder.find();
        for (int i = k; i < n; ++i) {
            if (nums[i] < 0) {
                finder.addNum(nums[i]);
            }
            if (nums[i - k] < 0) {
                finder.removeNum(nums[i - k]);
            }
            ans[i - k + 1] = finder.find();
        }
        return ans;
    }
}