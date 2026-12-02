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
