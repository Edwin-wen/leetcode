// clang-format off
// ============================================================================
// 3369. 设计数组统计跟踪器 - 方法一：队列 + 哈希表 + 有序结构
// 【算法思路】
// 使用先进先出队列 q 维护元素添加顺序以支持 O(1) 删除最早元素，同时用总和 s 支持 O(1) 计算均值，用哈希表 cnt 统计每个数的出现频次。
// 用有序结构维护所有元素以支持 O(1) 或 O(log n) 查询中位数（偶数个时取较大者），再用按 (-频次, 数值) 排序的有序集合维护众数，每次频次变化时先删旧二元组再插新二元组。
// 【图示推演】
// 操作序列: add(4), add(4), add(2), add(3)
// 队列 q: [4, 4, 2, 3], 总和 s=13 -> getMean() = 13 / 4 = 3
// 有序元素: [2, 3, 4, 4] -> getMedian() 取索引 4/2=2 -> 4
// 频次有序集: [(-2, 4), (-1, 2), (-1, 3)] -> getMode() = 4
// removeFirst() 移除 4 -> 频次集变为 [(-1, 2), (-1, 3), (-1, 4)] -> getMode() = 2
// 【复杂度分析】
// 时间复杂度：addNumber / removeFirstAddedNumber 为 O(log n)，getMean / getMedian / getMode 为 O(1)。空间复杂度：O(n)。
//
// 【语言实现说明】
// 本 Java 实现用对顶堆（大顶堆 small + 小顶堆 large）配合延迟删除 Map 维护中位数，用自定义比较器的 TreeSet 维护众数。
// ============================================================================
// clang-format on

class MedianFinder {
    private final PriorityQueue<Integer> small = new PriorityQueue<>(Comparator.reverseOrder());
    private final PriorityQueue<Integer> large = new PriorityQueue<>();
    private final Map<Integer, Integer> delayed = new HashMap<>();
    private int smallSize;
    private int largeSize;

    public void addNum(int num) {
        if (small.isEmpty() || num <= small.peek()) {
            small.offer(num);
            ++smallSize;
        } else {
            large.offer(num);
            ++largeSize;
        }
        rebalance();
    }

    public Integer findMedian() {
        return smallSize == largeSize ? large.peek() : small.peek();
    }

    // 延迟删除：增加待删计数，若命中堆顶则触发 prune 清理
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

    // 持续弹出堆顶所有已被标记延迟删除的无效元素
    private void prune(PriorityQueue<Integer> pq) {
        while (!pq.isEmpty() && delayed.containsKey(pq.peek())) {
            if (delayed.merge(pq.peek(), -1, Integer::sum) == 0) {
                delayed.remove(pq.peek());
            }
            pq.poll();
        }
    }

    // 调整两堆有效大小，保持 smallSize == largeSize 或 largeSize + 1
    private void rebalance() {
        if (smallSize > largeSize + 1) {
            large.offer(small.poll());
            --smallSize;
            ++largeSize;
            prune(small);
        } else if (smallSize < largeSize) {
            small.offer(large.poll());
            --largeSize;
            ++smallSize;
            prune(large);
        }
    }
}

class StatisticsTracker {
    private final Deque<Integer> q = new ArrayDeque<>();
    private long s;
    private final Map<Integer, Integer> cnt = new HashMap<>();
    private final MedianFinder medianFinder = new MedianFinder();
    private final TreeSet<int[]> ts
        = new TreeSet<>((a, b) -> a[1] == b[1] ? a[0] - b[0] : b[1] - a[1]);

    public StatisticsTracker() {
    }

    public void addNumber(int number) {
        q.offerLast(number);
        s += number;
        // 频次变更时先从 TreeSet 移除旧二元组，更新 cnt 后再重新插入
        ts.remove(new int[] {number, cnt.getOrDefault(number, 0)});
        cnt.merge(number, 1, Integer::sum);
        medianFinder.addNum(number);
        ts.add(new int[] {number, cnt.get(number)});
    }

    public void removeFirstAddedNumber() {
        int number = q.pollFirst();
        s -= number;
        ts.remove(new int[] {number, cnt.get(number)});
        cnt.merge(number, -1, Integer::sum);
        medianFinder.removeNum(number);
        ts.add(new int[] {number, cnt.get(number)});
    }

    public int getMean() {
        return (int) (s / q.size());
    }

    public int getMedian() {
        return medianFinder.findMedian();
    }

    public int getMode() {
        return ts.first()[0];
    }
}
