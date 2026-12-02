// clang-format off
// ============================================================================
// 933. 最近的请求次数 - 方法二：二分查找
//
// 【算法思路】
// 因为时间戳 t 严格单调递增，若将历次请求的时间戳顺序保存在线性数组 s 中，则 s 天然有序。
// 每次调用 ping(t) 时，先将 t 追加到数组末尾，再在有序数组 s 中二分查找第一个大于等于 t - 3000 的下标 idx（lower_bound）。
// 下标 idx 及其之后的所有元素都落在闭区间 [t - 3000, t] 内，因此总长度减去 idx 即为所求请求次数。
//
// 【图示推演】
// 假设已有历史数组 s = [1, 100, 3001]，此时调用 ping(3002)：
//   1. 追加 3002 ──> s = [1, 100, 3001, 3002], 长度为 4
//   2. 二分查找下界 target = 3002 - 3000 = 2：
//      s[0]=1 < 2, s[1]=100 >= 2 ──> lower_bound 下标 idx = 1
//   3. 有效后缀长度 = 4 - 1 = 3（对应请求 100, 3001, 3002）。
//
// 【复杂度分析】
// 时间复杂度：每次查询 O(log n)，其中 n 为累计调用 ping 的总次数；空间复杂度：O(n)，保存历史所有请求时间戳。
//
// 【语言实现说明】
// Java 版本预分配容量为 10010 的定长数组 s 配合自增下标 idx 存储时间戳，避免了动态扩容开销。
// ============================================================================
// clang-format on

class RecentCounter {
    private int[] s = new int[10010];
    private int idx;

    public RecentCounter() {
    }

    public int ping(int t) {
        // 将当前时间戳写入定长数组并递增总计数 idx
        s[idx++] = t;
        // 用总数量减去首个 >= t - 3000 的位置得到有效请求数
        return idx - search(t - 3000);
    }

    // 标准二分查找下界：定位满足 s[mid] >= x 的最小索引
    private int search(int x) {
        int left = 0, right = idx;
        while (left < right) {
            int mid = (left + right) >> 1;
            if (s[mid] >= x) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }
}

/**
 * Your RecentCounter object will be instantiated and called as such:
 * RecentCounter obj = new RecentCounter();
 * int param_1 = obj.ping(t);
 */
