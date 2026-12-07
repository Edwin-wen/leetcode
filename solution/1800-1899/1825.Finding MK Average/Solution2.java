// clang-format off
// ============================================================================
// 1825. 求出 MK 平均值 - 方法二：单有序结构 + 增量维护中间和
//
// 【题目描述】
// 给你两个整数 m 和 k ，以及数据流形式的若干整数。你需要实现一个数据结构，计算这个数据流的 MK 平均值 。
//
// MK 平均值 按照如下步骤计算：
//
// - 如果数据流中的整数少于 m 个，MK 平均值 为 -1 ，否则将数据流中最后 m 个元素拷贝到一个独立的容器中。
//
// - 从这个容器中删除最小的 k 个数和最大的 k 个数。
//
// - 计算剩余元素的平均值，并 向下取整到最近的整数 。
//
// 请你实现 MKAverage 类：
//
// - MKAverage(int m, int k) 用一个空的数据流和两个整数 m 和 k 初始化 MKAverage 对象。
//
// - void addElement(int num) 往数据流中插入一个新的元素 num 。
//
// - int calculateMKAverage() 对当前的数据流计算并返回 MK 平均数 ，结果需 向下取整到最近的整数 。
//
// 示例 1：
//
// 输入：
// ["MKAverage", "addElement", "addElement", "calculateMKAverage", "addElement", "calculateMKAverage", "addElement", "addElement", "addElement", "calculateMKAverage"]
// [[3, 1], [3], [1], [], [10], [], [5], [5], [5], []]
// 输出：
// [null, null, null, -1, null, 3, null, null, null, 5]
//
// 解释：
// MKAverage obj = new MKAverage(3, 1);
// obj.addElement(3); // 当前元素为 [3]
// obj.addElement(1); // 当前元素为 [3,1]
// obj.calculateMKAverage(); // 返回 -1 ，因为 m = 3 ，但数据流中只有 2 个元素
// obj.addElement(10); // 当前元素为 [3,1,10]
// obj.calculateMKAverage(); // 最后 3 个元素为 [3,1,10]
//  // 删除最小以及最大的 1 个元素后，容器为 [3]
//  // [3] 的平均值等于 3/1 = 3 ，故返回 3
// obj.addElement(5); // 当前元素为 [3,1,10,5]
// obj.addElement(5); // 当前元素为 [3,1,10,5,5]
// obj.addElement(5); // 当前元素为 [3,1,10,5,5,5]
// obj.calculateMKAverage(); // 最后 3 个元素为 [5,5,5]
//  // 删除最小以及最大的 1 个元素后，容器为 [5]
//  // [5] 的平均值等于 5/1 = 5 ，故返回 5
//
// 提示：
//
// - 3 <= m <= 10^5
//
// - 1 <= k*2 < m
//
// - 1 <= num <= 10^5
//
// - addElement 与 calculateMKAverage 总操作次数不超过 10^5 次。
//
// 【算法思路】
// 使用队列 q 维护长度为 m 的滑动窗口，并用单一有序结构（SortedList 或值域树状数组）维护窗口内元素的有序分布。
// 窗口首次达到长度 m 时一次性建表并累加排名在 [k, m - k - 1] 内的元素之和 s；
// 之后每加入新元素 num 和弹出队首元素 x 时，根据二者在有序结构中的排名 i 与 k、m - k 的关系，
// O(log m) 增量更新中间和 s，从而 calculateMKAverage 直接 O(1) 返回 s / (m - 2k)。
//
// 【图示推演】
// 窗口满 m 后，新元素 num 排名 i:
//   i < k: num 挤入最小 k 个，原第 k-1 小被挤入中间 -> s += kth(k-1)
//   k <= i <= m-k: num 直接落入中间 -> s += num
//   i > m-k: num 挤入最大 k 个，原第 m-k 小被挤入中间 -> s += kth(m-k)。
//
// 【复杂度分析】
// 时间复杂度：addElement 为 O(log V) 或 O(log m)，calculateMKAverage 为 O(1)。
// 空间复杂度：O(m + V)（树状数组）或 O(m)（SortedList）。
//
// 【语言实现说明】
// 本实现利用元素值域 <= 10^5 的条件，采用值域树状数组配合倍增求第 k 小（kth）来替代有序集合。
// ============================================================================
// clang-format on

class MKAverage {
    private static final int N = 100001;
    private final int m, k;
    private long s;
    private final Deque<Integer> q = new ArrayDeque<>();
    private final int[] c = new int[N];

    public MKAverage(int m, int k) {
        this.m = m;
        this.k = k;
    }

    public void addElement(int num) {
        q.offer(num);
        if (q.size() == m) {
            for (int x : q) {
                update(x, 1);
            }
            for (int i = k; i < m - k; ++i) {
                s += kth(i);
            }
        } else if (q.size() > m) {
            // 根据新元素排名增量更新中间和 s，再写入树状数组
            int i = rank(num);
            if (i < k) {
                s += kth(k - 1);
            } else if (i <= m - k) {
                s += num;
            } else {
                s += kth(m - k);
            }
            update(num, 1);

            int x = q.poll();
            // 根据弹出元素排名增量扣减中间和 s，再从树状数组移除
            i = rank(x);
            if (i < k) {
                s -= kth(k);
            } else if (i <= m - k) {
                s -= x;
            } else {
                s -= kth(m - k);
            }
            update(x, -1);
        }
    }

    public int calculateMKAverage() {
        return q.size() < m ? -1 : (int) (s / (m - k * 2));
    }

    private void update(int x, int d) {
        for (; x < N; x += x & -x) {
            c[x] += d;
        }
    }

    private int query(int x) {
        int ans = 0;
        for (; x > 0; x -= x & -x) {
            ans += c[x];
        }
        return ans;
    }

    private int rank(int x) {
        return query(x - 1);
    }

    // 树状数组上倍增查找 0-based 第 k 小的元素值
    private int kth(int k) {
        int need = k + 1;
        int idx = 0;
        for (int p = 1 << 16; p > 0; p >>= 1) {
            int nxt = idx + p;
            if (nxt < N && c[nxt] < need) {
                need -= c[nxt];
                idx = nxt;
            }
        }
        return idx + 1;
    }
}
