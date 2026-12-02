// clang-format off
// ============================================================================
// 362. 敲击计数器 - 方法一：单调数组 + 二分查找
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