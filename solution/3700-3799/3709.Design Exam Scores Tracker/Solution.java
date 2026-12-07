// clang-format off
// ============================================================================
// 3709. 设计考试分数记录器 - 方法一：前缀和 + 二分查找
//
// 【题目描述】
// Alice 经常参加考试，并希望跟踪她的分数以及计算特定时间段内的总分数。
//
// 请实现 ExamTracker 类：
//
// - ExamTracker(): 初始化 ExamTracker 对象。
//
// - void record(int time, int score): Alice 在时间 time 参加了一次新考试，获得了分数 score。
//
// - long long totalScore(int startTime, int endTime): 返回一个整数，表示 Alice 在 startTime 和 endTime（两者都包含）之间参加的所有考试的 总 分数。如果在指定时间间隔内 Alice 没有参加任何考试，则返回 0。
//
// 保证函数调用是按时间顺序进行的。即，
//
// - 对 record() 的调用将按照 严格递增 的 time 进行。
//
// - Alice 永远不会查询需要未来信息的总分数。也就是说，如果最近一次 record() 调用中的 time = t，那么 totalScore() 总是满足 startTime <= endTime <= t 。
//
// 示例 1:
//
// 输入:
//
// ["ExamTracker", "record", "totalScore", "record", "totalScore", "totalScore", "totalScore", "totalScore"]
//
// [[], [1, 98], [1, 1], [5, 99], [1, 3], [1, 5], [3, 4], [2, 5]]
//
// 输出:
//
// [null, null, 98, null, 98, 197, 0, 99]
//
// 解释
//
// ExamTracker examTracker = new ExamTracker();
//
// examTracker.record(1, 98); // Alice 在时间 1 参加了一次新考试，获得了 98 分。
//
// examTracker.totalScore(1, 1); // 在时间 1 和时间 1 之间，Alice 参加了 1 次考试，时间为 1，得分为 98。总分是 98。
//
// examTracker.record(5, 99); // Alice 在时间 5 参加了一次新考试，获得了 99 分。
//
// examTracker.totalScore(1, 3); // 在时间 1 和时间 3 之间，Alice 参加了 1 次考试，时间为 1，得分为 98。总分是 98。
//
// examTracker.totalScore(1, 5); // 在时间 1 和时间 5 之间，Alice 参加了 2 次考试，时间分别为 1 和 5，得分分别为 98 和 99。总分是 98 + 99 = 197。
//
// examTracker.totalScore(3, 4); // 在时间 3 和时间 4 之间，Alice 没有参加任何考试。因此，答案是 0。
//
// examTracker.totalScore(2, 5); // 在时间 2 和时间 5 之间，Alice 参加了 1 次考试，时间为 5，得分为 99。总分是 99。
//
// 提示:
//
// - 1 <= time <= 10^9
//
// - 1 <= score <= 10^9
//
// - 1 <= startTime <= endTime <= t，其中 t 是最近一次调用 record() 时的 time 值。
//
// - 对 record() 的调用将以 严格递增 的 time 进行。
//
// - 在 ExamTracker() 之后，第一个函数调用总是 record()。
//
// - 对 record() 和 totalScore() 的总调用次数最多为 10^5 次。
//
// 【算法思路】
// 1. record 调用按时间严格递增，因此可以用数组 times 顺序保存每次考试时间，并同步用前缀和数组 pre 保存前 i 次考试的总分（初始各放一个哨兵 0 以避免边界判断）。
// 2. 查询 totalScore(startTime, endTime) 时，在有序数组 times 上二分查找第一个 >= startTime 的下标减 1 作为左边界 l，第一个 >= endTime + 1 的下标减 1 作为右边界 r。
// 3. 区间 [startTime, endTime] 内的总分即为 pre[r] - pre[l]。
//
// 【图示推演】
// 示例: record(1, 98), record(5, 99)
//   times = [0, 1, 5], pre = [0, 98, 197]
//   totalScore(1, 3): l = lower_bound(1)-1 = 0, r = lower_bound(4)-1 = 1 -> pre[1]-pre[0] = 98
//   totalScore(2, 5): l = lower_bound(2)-1 = 1, r = lower_bound(6)-1 = 2 -> pre[2]-pre[1] = 99
//
// 【复杂度分析】
// 时间复杂度：record 为 O(1)，totalScore 为 O(log n)，其中 n 为已记录的考试次数。
// 空间复杂度：O(n)，用于存储时间数组与前缀和数组。
// ============================================================================
// clang-format on

class ExamTracker {
    private List<Integer> times = new ArrayList<>();
    private List<Long> pre = new ArrayList<>();

    public ExamTracker() {
        // 初始化哨兵 0，简化区间前缀和相减
        times.add(0);
        pre.add(0L);
    }

    public void record(int time, int score) {
        times.add(time);
        // 追加新考试分数并维护前缀和
        pre.add(pre.getLast() + score);
    }

    public long totalScore(int startTime, int endTime) {
        // 二分定位 [startTime, endTime] 对应的前缀和区间端点
        int l = binarySearch(startTime) - 1;
        int r = binarySearch(endTime + 1) - 1;
        return pre.get(r) - pre.get(l);
    }

    private int binarySearch(int x) {
        int l = 0, r = times.size();
        while (l < r) {
            int mid = (l + r) >> 1;
            if (times.get(mid) >= x) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }
}

/**
 * Your ExamTracker object will be instantiated and called as such:
 * ExamTracker obj = new ExamTracker();
 * obj.record(time,score);
 * long param_2 = obj.totalScore(startTime,endTime);
 */
