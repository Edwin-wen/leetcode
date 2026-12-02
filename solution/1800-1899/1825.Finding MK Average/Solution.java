// clang-format off
// ============================================================================
// 1825. 求出 MK 平均值 - 方法一：三有序集合 + 队列
//
// 【算法思路】
// 维护一个长度不超过 m 的队列 q 记录窗口内元素顺序，以及三个有序集合 lo、mid、hi：
// lo 维护最小的 k 个元素，hi 维护最大的 k 个元素，mid 维护中间 m - 2k 个元素并用 s 实时记录 mid 的元素和。
// 每次 addElement 先按值插入对应集合并入队；若队列长度超过 m 则弹出队首并从所属集合删除；
// 最后通过四组 while 循环在 lo/hi 与 mid 之间搬移极值元素，使 lo 与 hi 大小重新恢复为 k。查询直接返回 s / (m - 2k)。
//
// 【图示推演】
// 示例: m = 3, k = 1
//   加入 3, 1, 10 -> 平衡后 lo={1}, mid={3}(s=3), hi={10} -> MKAverage = 3
//   加入 5, 弹出 3 -> 平衡后 lo={1}, mid={5}(s=5), hi={10} -> MKAverage = 5。
//
// 【复杂度分析】
// 时间复杂度：addElement 为 O(log m)，calculateMKAverage 为 O(1)。
// 空间复杂度：O(m)，队列与三个有序集合共存储 m 个元素。
// ============================================================================
// clang-format on

class MKAverage {

    private int m, k;
    private long s;
    private int size1, size3;
    private Deque<Integer> q = new ArrayDeque<>();
    private TreeMap<Integer, Integer> lo = new TreeMap<>();
    private TreeMap<Integer, Integer> mid = new TreeMap<>();
    private TreeMap<Integer, Integer> hi = new TreeMap<>();

    public MKAverage(int m, int k) {
        this.m = m;
        this.k = k;
    }

    public void addElement(int num) {
        // 按值域将新元素插入对应 TreeMap 并维护计数与中间和
        if (lo.isEmpty() || num <= lo.lastKey()) {
            lo.merge(num, 1, Integer::sum);
            ++size1;
        } else if (hi.isEmpty() || num >= hi.firstKey()) {
            hi.merge(num, 1, Integer::sum);
            ++size3;
        } else {
            mid.merge(num, 1, Integer::sum);
            s += num;
        }
        q.offer(num);
        // 窗口超长时弹出队首元素并从所属 TreeMap 中移除
        if (q.size() > m) {
            int x = q.poll();
            if (lo.containsKey(x)) {
                if (lo.merge(x, -1, Integer::sum) == 0) {
                    lo.remove(x);
                }
                --size1;
            } else if (hi.containsKey(x)) {
                if (hi.merge(x, -1, Integer::sum) == 0) {
                    hi.remove(x);
                }
                --size3;
            } else {
                if (mid.merge(x, -1, Integer::sum) == 0) {
                    mid.remove(x);
                }
                s -= x;
            }
        }
        // 在 lo、hi 与 mid 之间搬移极值元素使两端大小恢复为 k
        for (; size1 > k; --size1) {
            int x = lo.lastKey();
            if (lo.merge(x, -1, Integer::sum) == 0) {
                lo.remove(x);
            }
            mid.merge(x, 1, Integer::sum);
            s += x;
        }
        for (; size3 > k; --size3) {
            int x = hi.firstKey();
            if (hi.merge(x, -1, Integer::sum) == 0) {
                hi.remove(x);
            }
            mid.merge(x, 1, Integer::sum);
            s += x;
        }
        for (; size1 < k && !mid.isEmpty(); ++size1) {
            int x = mid.firstKey();
            if (mid.merge(x, -1, Integer::sum) == 0) {
                mid.remove(x);
            }
            s -= x;
            lo.merge(x, 1, Integer::sum);
        }
        for (; size3 < k && !mid.isEmpty(); ++size3) {
            int x = mid.lastKey();
            if (mid.merge(x, -1, Integer::sum) == 0) {
                mid.remove(x);
            }
            s -= x;
            hi.merge(x, 1, Integer::sum);
        }
    }

    public int calculateMKAverage() {
        return q.size() < m ? -1 : (int) (s / (q.size() - k * 2));
    }
}

/**
 * Your MKAverage object will be instantiated and called as such:
 * MKAverage obj = new MKAverage(m, k);
 * obj.addElement(num);
 * int param_2 = obj.calculateMKAverage();
 */