// clang-format off
// ============================================================================
// 2305. 公平分发饼干 - 方法一：回溯 + 剪枝
// 【算法思路】
// 将 cookies 降序排列，优先分配大包饼干以尽早触发上界剪枝，用 cnt[j] 记录第 j 个孩子当前分得的饼干总数。
// 回溯枚举当前第 i 包饼干分给哪个孩子，若分配后 cnt[j] + cookies[i] >= ans 则直接剪枝跳过。
// 若 j > 0 且 cnt[j] == cnt[j-1]，说明当前孩子与前一个孩子状态对称，跳过以避免重复搜索。
// 【图示推演】
// cookies 降序 = [20, 15, 10, 8, 8], k = 2
// 包0(20) -> cnt=[20, 0] (孩子1与孩子0对称，仅试孩子0)
// 包1(15) -> 试孩子0: [35,0] / 试孩子1: [20,15]
// ...最终在 [20+10, 15+8+8] = [30, 31] 处更新 ans = 31
// 后续分支一旦出现 cnt[j] + cookies[i] >= 31 即被剪枝
// 【复杂度分析】
// 时间复杂度：最坏 O(k^n)，经降序排序与对称/上界剪枝后实际搜索空间大幅缩减。
// 空间复杂度：O(n + k)，递归栈深度为 n，cnt 数组长度为 k。
// ============================================================================
// clang-format on

class Solution {
public:
    int distributeCookies(vector<int>& cookies, int k) {
        // 降序排列饼干包，大包优先分配以加速上界剪枝
        sort(cookies.rbegin(), cookies.rend());
        int cnt[k];
        memset(cnt, 0, sizeof cnt);
        int n = cookies.size();
        int ans = 1 << 30;
        function<void(int)> dfs = [&](int i) {
            if (i >= n) {
                // 所有包分配完毕，以当前最大份量更新最小不公平度
                ans = *max_element(cnt, cnt + k);
                return;
            }
            for (int j = 0; j < k; ++j) {
                // 上界剪枝与同值对称剪枝，跳过无效或重复状态
                if (cnt[j] + cookies[i] >= ans || (j && cnt[j] == cnt[j - 1])) {
                    continue;
                }
                // 将第 i 包分给孩子 j，递归后回溯撤销
                cnt[j] += cookies[i];
                dfs(i + 1);
                cnt[j] -= cookies[i];
            }
        };
        dfs(0);
        return ans;
    }
};