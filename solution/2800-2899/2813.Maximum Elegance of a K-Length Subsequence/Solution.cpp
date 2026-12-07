// clang-format off
// ============================================================================
// 2813. 子序列最大优雅度 - 方法一：贪心
//
// 【题目描述】
// 给你一个长度为 n 的二维整数数组 items 和一个整数 k 。
//
// items[i] = [profit_i, category_i]，其中 profit_i 和 category_i 分别表示第 i 个项目的利润和类别。
//
// 现定义 items 的 子序列 的 优雅度 可以用 total_profit + distinct_categories^2 计算，其中 total_profit 是子序列中所有项目的利润总和，distinct_categories 是所选子序列所含的所有类别中不同类别的数量。
//
// 你的任务是从 items 所有长度为 k 的子序列中，找出 最大优雅度 。
//
// 用整数形式表示并返回 items 中所有长度恰好为 k 的子序列的最大优雅度。
//
// 注意：数组的子序列是经由原数组删除一些元素（可能不删除）而产生的新数组，且删除不改变其余元素相对顺序。
//
// 示例 1：
//
// 输入：items = [[3,2],[5,1],[10,1]], k = 2
// 输出：17
// 解释：
// 在这个例子中，我们需要选出长度为 2 的子序列。
// 其中一种方案是 items[0] = [3,2] 和 items[2] = [10,1] 。
// 子序列的总利润为 3 + 10 = 13 ，子序列包含 2 种不同类别 [2,1] 。
// 因此，优雅度为 13 + 2^2 = 17 ，可以证明 17 是可以获得的最大优雅度。
//
// 示例 2：
//
// 输入：items = [[3,1],[3,1],[2,2],[5,3]], k = 3
// 输出：19
// 解释：
// 在这个例子中，我们需要选出长度为 3 的子序列。
// 其中一种方案是 items[0] = [3,1] ，items[2] = [2,2] 和 items[3] = [5,3] 。
// 子序列的总利润为 3 + 2 + 5 = 10 ，子序列包含 3 种不同类别 [1, 2, 3] 。
// 因此，优雅度为 10 + 3^2 = 19 ，可以证明 19 是可以获得的最大优雅度。
//
// 示例 3：
//
// 输入：items = [[1,1],[2,1],[3,1]], k = 3
// 输出：7
// 解释：
// 在这个例子中，我们需要选出长度为 3 的子序列。
// 我们需要选中所有项目。
// 子序列的总利润为 1 + 2 + 3 = 6，子序列包含 1 种不同类别 [1] 。
// 因此，最大优雅度为 6 + 1^2 = 7 。
//
// 提示：
//
// - 1 <= items.length == n <= 10^5
//
// - items[i].length == 2
//
// - items[i][0] == profit_i
//
// - items[i][1] == category_i
//
// - 1 <= profit_i <= 10^9
//
// - 1 <= category_i <= n
//
// - 1 <= k <= n
//
// 【算法思路】
// 按利润从大到小排序，先贪心选出利润最大的前 k 个项目，累加总利润 tot，并用集合 vis 记录已选类别、用栈 dup 记录重复类别项目的利润（栈顶最小）。
// 继续遍历剩余项目：若类别已在 vis 中或 dup 为空，则替换无法增加不同类别数（反而降低利润），直接跳过。
// 否则将 dup 栈顶（重复类别中利润最小者）替换为当前新类别项目，更新 tot、vis 与最大优雅度 tot + |vis|^2。
//
// 【图示推演】
// items = [[10,1], [5,1], [3,2]] (已按利润降序), k = 2
// 前 k=2 项: 选 [10,1], [5,1] -> tot=15, vis={1}, dup=[5], ans = 15 + 1^2 = 16
// 第 3 项 [3,2]: 类别 2 未出现且 dup 非空
//   弹出 dup 顶 5 换入 3 -> tot = 15 - 5 + 3 = 13, vis={1, 2}
//   新优雅度 = 13 + 2^2 = 17 > 16 -> 更新 ans = 17
//
// 【复杂度分析】
// 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为项目总数。
// ============================================================================
// clang-format on

class Solution {
public:
    long long findMaximumElegance(vector<vector<int>>& items, int k) {
        // 按项目利润从大到小排序
        sort(items.begin(), items.end(), [](const vector<int>& a, const vector<int>& b) {
            return a[0] > b[0];
        });
        long long tot = 0;
        unordered_set<int> vis;
        stack<int> dup;
        for (int i = 0; i < k; ++i) {
            int p = items[i][0], c = items[i][1];
            tot += p;
            if (vis.count(c)) {
                // 记录已出现过的重复类别利润，栈顶为当前可替换的最小利润
                dup.push(p);
            } else {
                vis.insert(c);
            }
        }
        int n = items.size();
        long long ans = tot + 1LL * vis.size() * vis.size();
        for (int i = k; i < n; ++i) {
            int p = items[i][0], c = items[i][1];
            if (vis.count(c) || dup.empty()) {
                continue;
            }
            vis.insert(c);
            // 用新类别项目替换重复类别中利润最小者，尝试提升优雅度
            tot += p - dup.top();
            dup.pop();
            ans = max(ans, tot + (long long) (1LL * vis.size() * vis.size()));
        }
        return ans;
    }
};