// ============================================================================
// 911. 在线选举 - 方法一：二分查找
//
// 【题目描述】
// 给你两个整数数组 persons 和 times 。在选举中，第 i 张票是在时刻为 times[i] 时投给候选人 persons[i] 的。
//
// 对于发生在时刻 t 的每个查询，需要找出在 t 时刻在选举中领先的候选人的编号。
//
// 在 t 时刻投出的选票也将被计入我们的查询之中。在平局的情况下，最近获得投票的候选人将会获胜。
//
// 实现 TopVotedCandidate 类：
//
// - TopVotedCandidate(int[] persons, int[] times) 使用 persons 和 times 数组初始化对象。
//
// - int q(int t) 根据前面描述的规则，返回在时刻 t 在选举中领先的候选人的编号。
//
// 示例：
//
// 输入：
// ["TopVotedCandidate", "q", "q", "q", "q", "q", "q"]
// [[[0, 1, 1, 0, 0, 1, 0], [0, 5, 10, 15, 20, 25, 30]], [3], [12], [25], [15], [24], [8]]
// 输出：
// [null, 0, 1, 1, 0, 0, 1]
//
// 解释：
// TopVotedCandidate topVotedCandidate = new TopVotedCandidate([0, 1, 1, 0, 0, 1, 0], [0, 5, 10, 15, 20, 25, 30]);
// topVotedCandidate.q(3); // 返回 0 ，在时刻 3 ，票数分布为 [0] ，编号为 0 的候选人领先。
// topVotedCandidate.q(12); // 返回 1 ，在时刻 12 ，票数分布为 [0,1,1] ，编号为 1 的候选人领先。
// topVotedCandidate.q(25); // 返回 1 ，在时刻 25 ，票数分布为 [0,1,1,0,0,1] ，编号为 1 的候选人领先。（在平局的情况下，1 是最近获得投票的候选人）。
// topVotedCandidate.q(15); // 返回 0
// topVotedCandidate.q(24); // 返回 0
// topVotedCandidate.q(8); // 返回 1
//
// 提示：
//
// - 1 <= persons.length <= 5000
//
// - times.length == persons.length
//
// - 0 <= persons[i] < persons.length
//
// - 0 <= times[i] <= 10^9
//
// - times 是一个严格递增的有序数组
//
// - times[0] <= t <= 10^9
//
// - 每个测试用例最多调用 10^4 次 q
//
// 【算法思路】
// 1. 预处理阶段：由于 times 严格递增，顺序遍历每张选票，用数组或哈希表 cnt 统计各候选人票数，用 cur 记录当前领先者。
// 2. 平局规则为最近获得投票者获胜，因此当 cnt[p] >= cnt[cur] 时更新 cur = p，并将每个投票时刻的领先者存入 wins[i]。
// 3. 查询阶段 q(t)：在有序数组 times 中二分查找最后一个 <= t 的下标 i（即第一个 > t 的位置减 1），返回 wins[i]。
//
// 【图示推演】
// persons = [0, 1, 1, 0, 0, 1, 0], times = [0, 5, 10, 15, 20, 25, 30]：
//   预处理 wins = [0, 1, 1, 0, 0, 1, 0]
//   q(12): times 中 <= 12 的最大时刻为 10 (下标 2) -> wins[2] = 1
//   q(24): times 中 <= 24 的最大时刻为 20 (下标 4) -> wins[4] = 0
//
// 【复杂度分析】
// - 时间复杂度：初始化 O(n)，单次查询 O(log n)。
// - 空间复杂度：O(n)，用于存储每个时刻的领先者 wins 与票数统计 cnt。
// ============================================================================

class TopVotedCandidate {
    private times: number[];
    private wins: number[];

    constructor(persons: number[], times: number[]) {
        const n = persons.length;
        this.times = times;
        this.wins = new Array<number>(n).fill(0);
        const cnt: Array<number> = new Array<number>(n).fill(0);
        let cur = 0;
        for (let i = 0; i < n; ++i) {
            const p = persons[i];
            cnt[p]++;
            // 平局时最近得票者领先，故用 <= 判断是否更新领先者
            if (cnt[cur] <= cnt[p]) {
                cur = p;
            }
            // 记录第 i 次投票时刻的当前领先候选人
            this.wins[i] = cur;
        }
    }

    q(t: number): number {
        const search = (t: number): number => {
            let l = 0,
                r = this.times.length;
            // 手写二分查找第一个严格大于 t 的位置
            while (l < r) {
                const mid = (l + r) >> 1;
                if (this.times[mid] > t) {
                    r = mid;
                } else {
                    l = mid + 1;
                }
            }
            return l;
        };
        // 减 1 得到最后一个 <= t 的投票时刻下标
        const i = search(t) - 1;
        return this.wins[i];
    }
}

/**
 * Your TopVotedCandidate object will be instantiated and called as such:
 * var obj = new TopVotedCandidate(persons, times)
 * var param_1 = obj.q(t)
 */
