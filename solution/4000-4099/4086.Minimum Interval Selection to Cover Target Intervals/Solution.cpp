// clang-format off
// ============================================================================
// 4086. 覆盖目标区间的最少区间 - 方法一：排序 + 贪心
// 【题目描述】
// 给你两个二维整数数组 availableIntervals 和 targetIntervals，每个数组都表示一系列 闭区间。
//
// 从 availableIntervals 中选择一个 子集，使得 targetIntervals 中任何区间包含的 每一个实数点 都属于至少一个被选中的区间。
//
// 目标区间之外的点不需要被覆盖。选中的区间可以相互重叠，也可以延伸到目标区间之外。
//
// 返回你需要选择的 最小 区间数量。如果无法覆盖所有的目标区间，返回 -1。
//
// 数组的 子集 是指从该数组中选择的一些元素（可能不选择任何元素）组成的集合。
//
// 示例 1：
//
// 输入： availableIntervals = [[1,4],[1,7],[3,9],[5,10],[10,15]], targetIntervals = [[1,3],[2,5],[7,8],[10,13],[11,15],[12,13]]
//
// 输出： 3
//
// 解释：
//
// 目标区间覆盖了 [1, 5]、[7, 8] 和 [10, 15] 的范围。通过从 availableIntervals 中选择 [1, 4]、[3, 9] 和 [10, 15]，可以用三个区间完全覆盖所有的目标区间。
//
// 示例 2：
//
// 输入： availableIntervals = [[4,6],[1,4],[2,5]], targetIntervals = [[3,4],[2,5],[6,7]]
//
// 输出： -1
//
// 解释：
//
// 无法从 availableIntervals 中选择区间来覆盖 targetIntervals 中的所有区间。
//
// 示例 3：
//
// 输入： availableIntervals = [[1,2],[3,4]], targetIntervals = [[1,4]]
//
// 输出： -1
//
// 解释：
//
// 即使选择所有可用的区间，也会使介于 2 和 3 之间的每一个实数点处于未覆盖状态。例如，2.5 属于目标区间，但不属于任何可用的区间。
//
// 提示：
//
// - 1 <= availableIntervals.length, targetIntervals.length <= 5 * 10^4
//
// - availableIntervals[i].length == targetIntervals[j].length == 2
//
// - 1 <= availableIntervals[i][0] <= availableIntervals[i][1] <= 10^5
//
// - 1 <= targetIntervals[j][0] <= targetIntervals[j][1] <= 10^5
//
// 【算法思路】
// 将可用区间与目标区间均按左端点升序排序，维护当前已覆盖到的最右端点 cur 和可用区间扫描指针 i。
// 依次处理目标区间 [l, r]：只要 cur < r，当前下一个必须被覆盖的点为 uncover = max(l, cur)；在所有左端点 <= uncover 的可用区间中贪心选取右端点最大者 nxt 推进 cur，若 nxt < uncover 或 nxt == cur 则无法覆盖返回 -1。
// 【图示推演】
// available = [[1,4],[1,7],[3,9],[5,10],[10,15]], target = [[1,3],[2,5],[7,8],[10,13]...]
// 目标 [1,3]: uncover=1 -> 左端<=1 的最大右端 nxt=7, cur=7, ans=1 (同时覆盖 [2,5])
// 目标 [7,8]: uncover=7 -> 左端<=7 的最大右端 nxt=10, cur=10, ans=2
// 目标 [10,15]: uncover=10 -> 左端<=10 的最大右端 nxt=15, cur=15, ans=3
// 【复杂度分析】
// 时间复杂度：O(n log n + m log m)，排序后双指针线性扫描，n、m 分别为两类区间数量。
// 空间复杂度：O(log n + log m)，为排序所需的栈空间。
// ============================================================================
// clang-format on

class Solution {
public:
    int minSelection(vector<vector<int>>& availableIntervals, vector<vector<int>>& targetIntervals) {
        // 将可用区间和目标区间按左端点升序排序
        sort(availableIntervals.begin(), availableIntervals.end(), [](auto& a, auto& b) { return a[0] < b[0]; });
        sort(targetIntervals.begin(), targetIntervals.end(), [](auto& a, auto& b) { return a[0] < b[0]; });
        int ans = 0, cur = 0, i = 0;
        for (auto& t : targetIntervals) {
            int l = t[0], r = t[1];
            while (cur < r) {
                // 确定当前目标区间内下一个必须被覆盖的最左实数点
                int uncover = max(l, cur);
                int nxt = cur;
                // 在所有能覆盖 uncover 的可用区间中贪心寻找最远右端点
                while (i < (int) availableIntervals.size() && availableIntervals[i][0] <= uncover) {
                    nxt = max(nxt, availableIntervals[i][1]);
                    i++;
                }
                if (nxt < uncover || nxt == cur) {
                    return -1;
                }
                cur = nxt;
                ans++;
            }
        }
        return ans;
    }
};