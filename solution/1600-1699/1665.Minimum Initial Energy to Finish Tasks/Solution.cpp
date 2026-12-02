// clang-format off
// ============================================================================
// 1665. 完成所有任务的最少初始能量 - 方法一：贪心 + 自定义排序
//
// 【算法思路】
// 设初始能量为 E，完成前 n - 1 个任务后仍需至少 m_n 的能量来启动最后一个任务，即 E >= sum(a_i) + (m_n - a_n)。
// 由于 sum(a_i) 为定值，应让 m_i - a_i 越小的任务越靠后执行，等价于按 a_i - m_i 升序排序（门槛与消耗差值越大越先做）。
// 排序后顺序模拟：若当前能量 cur < m_i，则补充差额 m_i - cur 到初始能量 ans 中并令 cur = m_i，再扣除消耗 a_i。
//
// 【图示推演】
// 示例：tasks = [[1,2], [2,4], [4,8]]
//   按 a - m 升序：[4,8](-4), [2,4](-2), [1,2](-1)
//   任务 [4,8]: cur=0 < 8 -> 补 8 (ans=8, cur=8) -> 消耗 4 -> cur=4
//   任务 [2,4]: cur=4 >= 4 -> 消耗 2 -> cur=2
//   任务 [1,2]: cur=2 >= 2 -> 消耗 1 -> cur=1 -> 返回 8
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序耗时 O(n log n)，模拟遍历耗时 O(n)。
// 空间复杂度：O(log n)，排序递归栈空间。
// ============================================================================
// clang-format on

class Solution {
public:
    int minimumEffort(vector<vector<int>>& tasks) {
        // 按 actual - minimum 升序排序，优先执行门槛余量大的任务
        sort(tasks.begin(), tasks.end(), [&](const auto& a, const auto& b) { return a[0] - a[1] < b[0] - b[1]; });
        int ans = 0, cur = 0;
        for (auto& task : tasks) {
            int a = task[0], m = task[1];
            if (cur < m) {
                // 当前能量不足启动门槛 m，向初始能量补充差额 m - cur
                ans += m - cur;
                cur = m;
            }
            // 完成当前任务，扣除实际消耗能量 a
            cur -= a;
        }
        return ans;
    }
};