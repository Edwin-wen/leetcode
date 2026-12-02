// clang-format off
// ============================================================================
// 2071. 你可以安排的最多任务数目 - 方法一：贪心 + 二分查找
// 【算法思路】
// 可完成的任务数 x 具有单调性，因此可以二分答案 x ∈ [0, min(n, m)]。
// 检验能否完成 x 个任务时，贪心地选择最容易的 x 个任务与力量最大的 x 个工人进行匹配。
// 从弱到强遍历这 x 个工人，用双端队列 q 维护当前工人吃药后能完成的所有未分配任务（按难度升序）：
// 若队首最容易的任务无需吃药即可完成，则直接分配队首；否则必须消耗一片药丸，并贪心地完成队尾最难的任务以留给后续工人更易的任务。
// 【图示推演】
// 示例: tasks = [1, 2, 3], workers = [0, 3, 3], pills = 1, strength = 1
// 检验 x = 3 (全部 3 个工人与 3 个任务):
// j=0 (力量 0): 吃药可达 1 -> 入队 [1] -> 队首 1 > 0 -> 吃药完成队尾 1, p=0
// j=1 (力量 3): 吃药可达 4 -> 入队 [2, 3] -> 队首 2 <= 3 -> 不吃药完成队首 2
// j=2 (力量 3): 队首 3 <= 3 -> 不吃药完成队首 3 -> 全部完成，返回 true
// 【复杂度分析】
// 时间复杂度：O(n log n + m log m + min(n, m) log(min(n, m)))，排序与二分检验。
// 空间复杂度：O(min(n, m))，双端队列最多存储 min(n, m) 个任务。
// ============================================================================
// clang-format on

class Solution {
    private int[] tasks;
    private int[] workers;
    private int strength;
    private int pills;
    private int m;
    private int n;

    public int maxTaskAssign(int[] tasks, int[] workers, int pills, int strength) {
        // 对任务和工人分别升序排序
        Arrays.sort(tasks);
        Arrays.sort(workers);
        this.tasks = tasks;
        this.workers = workers;
        this.strength = strength;
        this.pills = pills;
        n = tasks.length;
        m = workers.length;
        int left = 0, right = Math.min(m, n);
        // 二分查找可完成的最大任务数
        while (left < right) {
            int mid = (left + right + 1) >> 1;
            if (check(mid)) {
                left = mid;
            } else {
                right = mid - 1;
            }
        }
        return left;
    }

    private boolean check(int x) {
        int i = 0;
        Deque<Integer> q = new ArrayDeque<>();
        int p = pills;
        for (int j = m - x; j < m; ++j) {
            // 将当前工人吃药后能完成的任务入队，队列保持任务难度升序
            while (i < x && tasks[i] <= workers[j] + strength) {
                q.offer(tasks[i++]);
            }
            if (q.isEmpty()) {
                return false;
            }
            // 若不吃药能完成队首任务则直接完成，否则吃药完成队尾最难任务
            if (q.peekFirst() <= workers[j]) {
                q.pollFirst();
            } else if (p == 0) {
                return false;
            } else {
                --p;
                q.pollLast();
            }
        }
        return true;
    }
}