// clang-format off
// ============================================================================
// 433. 最小基因变化 - 方法一：广度优先搜索（BFS）
//
// 【算法思路】
// 将每个合法的 8 位基因序列视为图中的一个节点，若两个基因序列恰好有 1 个字符不同，则在它们之间连一条边。
// 求从 startGene 到 endGene 的最少变化次数，等价于在无权图中求最短路径，因此使用广度优先搜索（BFS）。
// 从 startGene 出发按步数逐层扩展，每次在基因库 bank 中寻找尚未访问且与当前基因恰好相差 1 个字符的序列加入队列并标记已访问，首次到达 endGene 时的搜索深度即为最小变化次数。
//
// 【图示推演】
// 以 start=「AACCGGTT」, end=「AAACGGTA」, bank=[「AACCGGTA」,「AACCGCTA」,「AAACGGTA」]：
//   深度 0: 「AACCGGTT」
//   深度 1: 匹配差 1 位的「AACCGGTA」（改第 8 位 T->A）
//   深度 2: 匹配差 1 位的「AAACGGTA」（改第 3 位 C->A） == endGene -> 返回 2
//
// 【复杂度分析】
// 时间复杂度：O(L * m^2) 或按字符替换视作 O(C * L * m)，其中 L = 8 为基因长度，m 为 bank 大小。
// 空间复杂度：O(L * m)，队列与已访问集合 vis 最多存储 bank 中全部序列。
// ============================================================================
// clang-format on

class Solution {
public:
    int minMutation(string startGene, string endGene, vector<string>& bank) {
        queue<pair<string, int>> q{{{startGene, 0}}};
        unordered_set<string> vis = {startGene};
        while (!q.empty()) {
            auto [gene, depth] = q.front();
            q.pop();
            // 首次出队目标基因时，当前 BFS 深度即是最少变化次数
            if (gene == endGene) {
                return depth;
            }
            for (const string& next : bank) {
                // 统计当前基因与库中候选基因的差异位数（初值 c=2 相当于允许至多 1 处不同）
                int c = 2;
                for (int k = 0; k < 8 && c; ++k) {
                    c -= gene[k] != next[k];
                }
                // 由于 bank 中序列互异，vis 排除了相同基因（c=2），故 c!=0 即恰好相差 1 位
                if (c && !vis.contains(next)) {
                    vis.insert(next);
                    q.push({next, depth + 1});
                }
            }
        }
        return -1;
    }
};