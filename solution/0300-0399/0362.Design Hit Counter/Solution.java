// clang-format off
// ============================================================================
// 362. 敲击计数器 - 方法一：单调数组 + 二分查找
//
// 【题目描述】
// 设计一个敲击计数器，使它可以统计在过去 5 分钟内被敲击次数。（即过去 300 秒）
//
// 您的系统应该接受一个时间戳参数 timestamp (单位为 秒 )，并且您可以假定对系统的调用是按时间顺序进行的(即 timestamp 是单调递增的)。几次撞击可能同时发生。
//
// 实现 HitCounter 类:
//
// - HitCounter() 初始化命中计数器系统。
//
// - void hit(int timestamp) 记录在 timestamp ( 单位为秒 )发生的一次命中。在同一个 timestamp 中可能会出现几个点击。
//
// - int getHits(int timestamp) 返回 timestamp 在过去 5 分钟内(即过去 300 秒)的命中次数。
//
// 示例 1:
//
// 输入：
// ["HitCounter", "hit", "hit", "hit", "getHits", "hit", "getHits", "getHits"]
// [[], [1], [2], [3], [4], [300], [300], [301]]
// 输出：
// [null, null, null, null, 3, null, 4, 3]
//
// 解释：
// HitCounter counter = new HitCounter();
// counter.hit(1);// 在时刻 1 敲击一次。
// counter.hit(2);// 在时刻 2 敲击一次。
// counter.hit(3);// 在时刻 3 敲击一次。
// counter.getHits(4);// 在时刻 4 统计过去 5 分钟内的敲击次数, 函数返回 3 。
// counter.hit(300);// 在时刻 300 敲击一次。
// counter.getHits(300); // 在时刻 300 统计过去 5 分钟内的敲击次数，函数返回 4 。
// counter.getHits(301); // 在时刻 301 统计过去 5 分钟内的敲击次数，函数返回 3 。
//
// 提示:
//
// - 1 <= timestamp <= 2 * 10^9
//
// - 所有对系统的调用都是按时间顺序进行的（即 timestamp 是单调递增的）
//
// - hit and getHits 最多被调用 300 次
//
// 进阶: 如果每秒的敲击次数是一个很大的数字，你的计数器可以应对吗？
//
// 【算法思路】
// 题目保证调用时的 timestamp 单调非递减递增，因此可以用一个有序数组 ts 按时间顺序追加每次敲击的时间戳。
// 查询时刻 timestamp 过去 5 分钟（300 秒）内的敲击次数，即统计区间 [timestamp - 299, timestamp] 内记录的个数。
// 由于数组中所有元素均不超过当前 timestamp，只需二分查找第一个大于等于 timestamp - 300 + 1 的下标 pos，
// 数组总长度减去 pos 即为窗口内的敲击次数。
//
// 【图示推演】
// 操作序列：hit(1), hit(2), hit(3), getHits(4), hit(300), getHits(300), getHits(301)
//   hit(1..3) 后 ts = [1, 2, 3]
//   getHits(4)：下界 4 - 299 = -295，二分得 pos = 0，返回 3 - 0 = 3
//   hit(300) 后 ts = [1, 2, 3, 300]
//   getHits(300)：下界 300 - 299 = 1，二分得 pos = 0，返回 4 - 0 = 4
//   getHits(301)：下界 301 - 299 = 2，二分得 pos = 1（指向 2），返回 4 - 1 = 3
//
// 【复杂度分析】
// 时间复杂度：hit 为均摊 O(1)，getHits 为 O(log n)；空间复杂度：O(n)，其中 n 为总敲击次数。
// ============================================================================
// clang-format on

class HitCounter {
    private List<Integer> ts = new ArrayList<>();

    public HitCounter() {
    }

    public void hit(int timestamp) {
        // 按调用顺序追加时间戳，维护列表单调性
        ts.add(timestamp);
    }

    public int getHits(int timestamp) {
        // 二分找到窗口左边界 timestamp - 299 对应的首个下标
        int l = search(timestamp - 300 + 1);
        return ts.size() - l;
    }

    private int search(int x) {
        int l = 0, r = ts.size();
        // 左闭右开二分查找第一个大于等于 x 的元素位置
        while (l < r) {
            int mid = (l + r) >> 1;
            // 当前元素满足 >= x，收缩右边界以寻找最左位置
            if (ts.get(mid) >= x) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }
}

/**
 * Your HitCounter object will be instantiated and called as such:
 * HitCounter obj = new HitCounter();
 * obj.hit(timestamp);
 * int param_2 = obj.getHits(timestamp);
 */