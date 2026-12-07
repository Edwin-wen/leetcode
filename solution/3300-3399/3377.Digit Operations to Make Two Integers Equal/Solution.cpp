// clang-format off
// ============================================================================
// 3377. 使两个整数相等的数位操作 - 方法一：埃氏筛 + Dijkstra 最短路
// 【题目描述】
// 给你两个整数 n 和 m ，两个整数有 相同的 数位数目。
//
// 你可以执行以下操作 任意 次：
//
// - 从 n 中选择 任意一个 不是 9 的数位，并将它 增加 1 。
//
// - 从 n 中选择 任意一个 不是 0 的数位，并将它 减少 1 。
//
// 任意时刻，整数 n 都不能是一个 质数 ，意味着一开始以及每次操作以后 n 都不能是质数。
//
// 进行一系列操作的代价为 n 在变化过程中 所有 值之和。
//
// 请你返回将 n 变为 m 需要的 最小 代价，如果无法将 n 变为 m ，请你返回 -1 。
//
// 示例 1：
//
// 输入：n = 10, m = 12
//
// 输出：85
//
// 解释：
//
// 我们执行以下操作：
//
// - 增加第一个数位，得到 n = 20 。
//
// - 增加第二个数位，得到 n = 21 。
//
// - 增加第二个数位，得到 n = 22 。
//
// - 减少第一个数位，得到 n = 12 。
//
// 示例 2：
//
// 输入：n = 4, m = 8
//
// 输出：-1
//
// 解释：
//
// 无法将 n 变为 m 。
//
// 示例 3：
//
// 输入：n = 6, m = 2
//
// 输出：-1
//
// 解释：
//
// 由于 2 已经是质数，我们无法将 n 变为 m 。
//
// 提示：
//
// - 1 <= n, m < 10^4
//
// - n 和 m 包含的数位数目相同。
//
// 【算法思路】
// 将每个合法的非质数整数视作图中的节点，每次将某一位加 1 或减 1（不能产生前导零）视作一条有向边，边权为到达的新数值，问题转化为求从 n 到 m 的最小路径点权和。
// 先用埃氏筛预处理 10^5 以内的质数表，若起点 n 或终点 m 为质数则直接返回 -1；随后以 (累计代价, 当前数) 为小顶堆元素执行 Dijkstra，首次弹出 m 时的累计代价即为答案。
// 【图示推演】
// 示例: n = 10, m = 12 (11 为质数不可经过)
// 起点 10 (代价 10) -> 改十位+1 -> 20 (累计 30)
// 20 -> 改个位+1 -> 21 (累计 51) -> 改个位+1 -> 22 (累计 73)
// 22 -> 改十位-1 -> 12 (累计 85) -> 弹出终点 12，返回 85
// 【复杂度分析】
// 时间复杂度：O(M log log M + V * d * log V)，其中 M = 10^5 为筛法上限，V <= 10^4 为状态数，d <= 4 为数位长度。空间复杂度：O(M)。
// ============================================================================
// clang-format on

class Solution {
private:
    vector<bool> sieve;
    // 埃氏筛预处理质数表，用于 O(1) 判断状态是否合法
    void runSieve() {
        sieve.resize(100000, true);
        sieve[0] = false, sieve[1] = false;
        for (int i = 2; i < 1e5; ++i) {
            if (sieve[i]) {
                for (int j = 2 * i; j < 1e5; j += i) {
                    sieve[j] = false;
                }
            }
        }
    }
    int solve(int n, int m) {
        priority_queue<pair<int, int>, vector<pair<int, int>>, greater<pair<int, int>>> pq;
        unordered_set<int> vis;
        // Dijkstra 小顶堆初始化，起点代价为 n 本身
        pq.push({n, n});
        while (!pq.empty()) {
            int sum = pq.top().first, cur = pq.top().second;
            pq.pop();
            if (vis.find(cur) != vis.end()) continue;
            vis.insert(cur);
            if (cur == m) return sum;
            string s = to_string(cur);
            for (int i = 0; i < s.size(); ++i) {
                char c = s[i];
                if (s[i] < '9') {
                    s[i]++;
                    int next = stoi(s);
                    if (!sieve[next] && vis.find(next) == vis.end()) {
                        pq.push({sum + next, next});
                    }
                    s[i] = c;
                }
                // 最高位不能从 1 减为 0，避免产生前导零
                if (s[i] > '0' && !(i == 0 && s[i] == '1')) {
                    s[i]--;
                    int next = stoi(s);
                    if (!sieve[next] && vis.find(next) == vis.end()) {
                        pq.push({sum + next, next});
                    }
                    s[i] = c;
                }
            }
        }
        return -1;
    }

public:
    int minOperations(int n, int m) {
        runSieve();
        if (sieve[n] || sieve[m]) return -1;
        return solve(n, m);
    }
};
