// clang-format off
// ============================================================================
// 2532. 过桥的时间 - 方法一：四个优先队列 + 事件驱动模拟
// 【题目描述】
// 共有 k 位工人计划将 n 个箱子从右侧的（旧）仓库移动到左侧的（新）仓库。给你两个整数 n 和 k，以及一个二维整数数组 time ，数组的大小为 k x 4 ，其中 time[i] = [right_i, pick_i, left_i, put_i] 。
//
// 一条河将两座仓库分隔，只能通过一座桥通行。旧仓库位于河的右岸，新仓库在河的左岸。开始时，所有 k 位工人都在桥的左侧等待。为了移动这些箱子，第 i 位工人（下标从 0 开始）可以：
//
// - 从左岸（新仓库）跨过桥到右岸（旧仓库），用时 right_i 分钟。
//
// - 从旧仓库选择一个箱子，并返回到桥边，用时 pick_i 分钟。不同工人可以同时搬起所选的箱子。
//
// - 从右岸（旧仓库）跨过桥到左岸（新仓库），用时 left_i 分钟。
//
// - 将箱子放入新仓库，并返回到桥边，用时 put_i 分钟。不同工人可以同时放下所选的箱子。
//
// 如果满足下面任一条件，则认为工人 i 的 效率低于 工人 j ：
//
// - left_i + right_i > left_j + right_j
//
// - left_i + right_i == left_j + right_j 且 i > j
//
// 工人通过桥时需要遵循以下规则：
//
// - 同时只能有一名工人过桥。
//
// - 当桥梁未被使用时，优先让右侧 效率最低 的工人（已经拿起盒子的工人）过桥。如果不是，优先让左侧 效率最低 的工人通过。
//
// - 如果左侧已经派出足够的工人来拾取所有剩余的箱子，则 不会 再从左侧派出工人。
//
// 请你返回最后一个箱子 到达桥左侧 的时间。
//
// 示例 1：
//
// 输入：n = 1, k = 3, time = [[1,1,2,1],[1,1,3,1],[1,1,4,1]]
//
// 输出：6
//
// 解释：
//
// 从 0 到 1 分钟：工人 2 通过桥到达右侧。
// 从 1 到 2 分钟：工人 2 从右侧仓库拿起箱子。
// 从 2 到 6 分钟：工人 2 通过桥到达左侧。
// 从 6 到 7 分钟：工人 2 向左侧仓库放下箱子。
// 整个过程在 7 分钟后结束。我们返回 6 因为该问题要求的是最后一名工人到达桥梁左侧的时间。
//
// 示例 2：
//
// 输入：n = 3, k = 2, time = [[1,5,1,8],[10,10,10,10]]
//
// 输出：37
//
// 解释：
//
// [图示见题面]
//
// 最后一个盒子在37秒时到达左侧。请注意，我们并 没有 放下最后一个箱子，因为那样会花费更多时间，而且它们已经和工人们一起在左边。
//
// 提示：
//
// - 1 <= n, k <= 10^4
//
// - time.length == k
//
// - time[i].length == 4
//
// - 1 <= left_i, pick_i, right_i, put_i <= 1000
//
// 【算法思路】
// 先按效率从高到低（left + right 升序，相同时原下标升序）对工人排序，排序后下标越大效率越低、过桥优先级越高。
// 使用四个优先队列模拟状态：waitInLeft / waitInRight（大根堆，按效率最低优先）存放两岸等待过桥的工人；workInLeft / workInRight（小根堆，按完成时刻最早优先）存放正在仓库装卸箱子的工人。
// 事件驱动推进时钟 cur：每轮先把完成时刻 <= cur 的装卸工人移回对应等待堆；若两岸均无等待过桥者，直接将 cur 快进到最早的装卸完成时刻；否则优先让右岸等待者过桥（若所有箱子已搬完且右岸无人，直接返回 cur），若右岸无人且还有剩余箱子 n > 0 则派左岸等待者过桥并令 n 减 1。
// 【图示推演】
// 以 n=1, k=3, time=[[1,1,2,1],[1,1,3,1],[1,1,4,1]] 为例（排序后 0,1,2 效率递减）：
//   t=0: 派效率最低的工人 2 左->右 (耗时 1)，n=0，t=1 开始 pick (完成于 t=2)
//   t=1: 无等待者 -> 快进 cur=2 -> 工人 2 进入 waitInRight
//   t=2: 工人 2 右->左 (耗时 4) -> cur=6，此时 n=0 且右岸空 -> 返回 6。
// 【复杂度分析】
// 时间复杂度：O((n + k) log k)；空间复杂度：O(k)。
// ============================================================================
// clang-format on

class Solution {
    public int findCrossingTime(int n, int k, int[][] time) {
        int[][] t = new int[k][5];
        for (int i = 0; i < k; ++i) {
            int[] x = time[i];
            t[i] = new int[] {x[0], x[1], x[2], x[3], i};
        }
        // 按过桥总耗时升序、原下标升序排序，下标越大效率越低
        Arrays.sort(t, (a, b) -> {
            int x = a[0] + a[2], y = b[0] + b[2];
            return x == y ? a[4] - b[4] : x - y;
        });
        int cur = 0;
        PriorityQueue<Integer> waitInLeft = new PriorityQueue<>((a, b) -> b - a);
        PriorityQueue<Integer> waitInRight = new PriorityQueue<>((a, b) -> b - a);
        PriorityQueue<int[]> workInLeft = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        PriorityQueue<int[]> workInRight = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        for (int i = 0; i < k; ++i) {
            waitInLeft.offer(i);
        }
        while (true) {
            while (!workInLeft.isEmpty()) {
                int[] p = workInLeft.peek();
                if (p[0] > cur) {
                    break;
                }
                waitInLeft.offer(workInLeft.poll()[1]);
            }
            while (!workInRight.isEmpty()) {
                int[] p = workInRight.peek();
                if (p[0] > cur) {
                    break;
                }
                waitInRight.offer(workInRight.poll()[1]);
            }
            boolean leftToGo = n > 0 && !waitInLeft.isEmpty();
            boolean rightToGo = !waitInRight.isEmpty();
            // 当前两岸均无可过桥工人，将时钟快进到最早的装卸完成时刻
            if (!leftToGo && !rightToGo) {
                int nxt = 1 << 30;
                if (!workInLeft.isEmpty()) {
                    nxt = Math.min(nxt, workInLeft.peek()[0]);
                }
                if (!workInRight.isEmpty()) {
                    nxt = Math.min(nxt, workInRight.peek()[0]);
                }
                cur = nxt;
                continue;
            }
            // 右岸等待者优先过桥；若已无剩余箱子且右岸清空则返回 cur
            if (rightToGo) {
                int i = waitInRight.poll();
                cur += t[i][2];
                if (n == 0 && waitInRight.isEmpty() && workInRight.isEmpty()) {
                    return cur;
                }
                workInLeft.offer(new int[] {cur + t[i][3], i});
            } else {
                // 左岸派出效率最低的工人去右岸搬运下一个箱子
                int i = waitInLeft.poll();
                cur += t[i][0];
                --n;
                workInRight.offer(new int[] {cur + t[i][1], i});
            }
        }
    }
}