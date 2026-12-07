// ============================================================================
// 2071. 你可以安排的最多任务数目 - 方法一：贪心 + 二分查找
// 【题目描述】
// 给你 n 个任务和 m 个工人。每个任务需要一定的力量值才能完成，需要的力量值保存在下标从 0 开始的整数数组 tasks 中，第 i 个任务需要 tasks[i] 的力量才能完成。每个工人的力量值保存在下标从 0 开始的整数数组 workers 中，第 j 个工人的力量值为 workers[j] 。每个工人只能完成 一个 任务，且力量值需要 大于等于 该任务的力量要求值（即 workers[j] >= tasks[i] ）。
//
// 除此以外，你还有 pills 个神奇药丸，可以给 一个工人的力量值 增加 strength 。你可以决定给哪些工人使用药丸，但每个工人 最多 只能使用 一片 药丸。
//
// 给你下标从 0 开始的整数数组tasks 和 workers 以及两个整数 pills 和 strength ，请你返回 最多 有多少个任务可以被完成。
//
// 示例 1：
//
// 输入：tasks = [3,2,1], workers = [0,3,3], pills = 1, strength = 1
// 输出：3
// 解释：
// 我们可以按照如下方案安排药丸：
// - 给 0 号工人药丸。
// - 0 号工人完成任务 2（0 + 1 >= 1）
// - 1 号工人完成任务 1（3 >= 2）
// - 2 号工人完成任务 0（3 >= 3）
//
// 示例 2：
//
// 输入：tasks = [5,4], workers = [0,0,0], pills = 1, strength = 5
// 输出：1
// 解释：
// 我们可以按照如下方案安排药丸：
// - 给 0 号工人药丸。
// - 0 号工人完成任务 0（0 + 5 >= 5）
//
// 示例 3：
//
// 输入：tasks = [10,15,30], workers = [0,10,10,10,10], pills = 3, strength = 10
// 输出：2
// 解释：
// 我们可以按照如下方案安排药丸：
// - 给 0 号和 1 号工人药丸。
// - 0 号工人完成任务 0（0 + 10 >= 10）
// - 1 号工人完成任务 1（10 + 10 >= 15）
//
// 示例 4：
//
// 输入：tasks = [5,9,8,5,9], workers = [1,6,4,2,6], pills = 1, strength = 5
// 输出：3
// 解释：
// 我们可以按照如下方案安排药丸：
// - 给 2 号工人药丸。
// - 1 号工人完成任务 0（6 >= 5）
// - 2 号工人完成任务 2（4 + 5 >= 8）
// - 4 号工人完成任务 3（6 >= 5）
//
// 提示：
//
// - n == tasks.length
//
// - m == workers.length
//
// - 1 <= n, m <= 5 * 10^4
//
// - 0 <= pills <= m
//
// - 0 <= tasks[i], workers[j], strength <= 10^9
//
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
//
// 【语言实现说明】
// 使用定长数组配合 head/tail 指针手写双端队列，避免 JS 数组 shift() 的 O(n) 开销。
// ============================================================================

function maxTaskAssign(
    tasks: number[],
    workers: number[],
    pills: number,
    strength: number,
): number {
    tasks.sort((a, b) => a - b);
    workers.sort((a, b) => a - b);

    const n = tasks.length;
    const m = workers.length;

    const check = (x: number): boolean => {
        // 用定长数组和 head/tail 指针手写 O(1) 双端队列
        const dq = new Array<number>(x);
        let head = 0;
        let tail = 0;
        const empty = () => head === tail;
        const pushBack = (val: number) => {
            dq[tail++] = val;
        };
        const popFront = () => {
            head++;
        };
        const popBack = () => {
            tail--;
        };
        const front = () => dq[head];

        let i = 0;
        let p = pills;

        for (let j = m - x; j < m; j++) {
            // 将当前工人吃药后可完成的任务依次压入队尾
            while (i < x && tasks[i] <= workers[j] + strength) {
                pushBack(tasks[i]);
                i++;
            }

            if (empty()) return false;

            // 能不吃药则完成队首最易任务，否则消耗药丸完成队尾最难任务
            if (front() <= workers[j]) {
                popFront();
            } else {
                if (p === 0) return false;
                p--;
                popBack();
            }
        }
        return true;
    };

    let [left, right] = [0, Math.min(n, m)];
    // 二分查找能够完成的最大任务数
    while (left < right) {
        const mid = (left + right + 1) >> 1;
        if (check(mid)) left = mid;
        else right = mid - 1;
    }
    return left;
}
