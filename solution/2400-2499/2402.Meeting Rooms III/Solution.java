// clang-format off
// ============================================================================
// 2402. 会议室 III - 方法一：双优先队列（小根堆）模拟
// 【算法思路】
// 将所有会议按开始时间升序排序，使用两个小根堆模拟会议室调度：idle 按房间编号维护当前空闲的会议室，busy 按 (结束时间, 房间编号) 维护正在使用中的会议室。
// 处理每场会议 [s, e) 时，先把 busy 中结束时间 <= s 的会议室归还 idle；若 idle 非空则取编号最小者并安排至时刻 e；否则取出 busy 中最早结束的会议室，将会议顺延至 原结束时间 + (e - s)。最后统计使用次数最多的最小编号房间。
// 【图示推演】
// 以 n = 2, meetings = [[0,10],[1,5],[2,7],[3,4]] 为例：
//   [0,10): idle={0,1} -> 分配 0，busy={(10,0)}, cnt=[1,0]
//   [1,5):  idle={1}   -> 分配 1，busy={(5,1),(10,0)}, cnt=[1,1]
//   [2,7):  idle={}    -> 弹出 (5,1) 顺延时长 5，busy={(10,0),(10,1)}, cnt=[1,2]
//   [3,4):  idle={}    -> 弹出 (10,0) 顺延时长 1，busy={(10,1),(11,0)}, cnt=[2,2]
//   房间 0 和 1 均举办 2 次，返回较小编号 0
// 【复杂度分析】
// 时间复杂度：O(m log m + m log n)，排序会议耗时 O(m log m)，每场会议至多进行常数次大小为 n 的堆操作。
// 空间复杂度：O(n)（不含排序栈空间），两个堆与计数数组最多存储 n 个会议室。
// ============================================================================
// clang-format on

class Solution {
    public int mostBooked(int n, int[][] meetings) {
        Arrays.sort(meetings, (a, b) -> a[0] - b[0]);
        PriorityQueue<long[]> busy = new PriorityQueue<>(
            (a, b) -> a[0] == b[0] ? Long.compare(a[1], b[1]) : Long.compare(a[0], b[0]));
        PriorityQueue<Integer> idle = new PriorityQueue<>();
        for (int i = 0; i < n; ++i) {
            idle.offer(i);
        }
        int[] cnt = new int[n];
        for (var v : meetings) {
            int s = v[0], e = v[1];
            // 将在时刻 s 及之前结束的占用会议室放回 idle 堆
            while (!busy.isEmpty() && busy.peek()[0] <= s) {
                idle.offer((int) busy.poll()[1]);
            }
            int i = 0;
            // 存在空闲会议室时取编号最小者安排会议
            if (!idle.isEmpty()) {
                i = idle.poll();
                busy.offer(new long[] {e, i});
            } else {
                var x = busy.poll();
                i = (int) x[1];
                // 所有会议室均忙碌时，顺延至最早结束房间的结束时刻
                busy.offer(new long[] {x[0] + e - s, i});
            }
            ++cnt[i];
        }
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            if (cnt[ans] < cnt[i]) {
                ans = i;
            }
        }
        return ans;
    }
}