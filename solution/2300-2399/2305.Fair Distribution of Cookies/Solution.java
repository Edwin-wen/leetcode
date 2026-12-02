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
//
// 【语言实现说明】
// 先升序排序 cookies，再从下标 n-1 倒序递归至 0，等价于降序优先分配大包。
// ============================================================================
// clang-format on

class Solution {
    private int[] cookies;
    private int[] cnt;
    private int k;
    private int n;
    private int ans = 1 << 30;

    public int distributeCookies(int[] cookies, int k) {
        n = cookies.length;
        cnt = new int[k];
        // 升序排序后从末尾 n-1 倒序搜索，等效于大包优先
        Arrays.sort(cookies);
        this.cookies = cookies;
        this.k = k;
        dfs(n - 1);
        return ans;
    }

    private void dfs(int i) {
        if (i < 0) {
            // ans = Arrays.stream(cnt).max().getAsInt();
            ans = 0;
            for (int v : cnt) {
                // 所有饼干包分完，统计当前分配方案的最大值作为新 ans
                ans = Math.max(ans, v);
            }
            return;
        }
        for (int j = 0; j < k; ++j) {
            // 上界剪枝与相邻孩子同值对称剪枝
            if (cnt[j] + cookies[i] >= ans || (j > 0 && cnt[j] == cnt[j - 1])) {
                continue;
            }
            // 尝试分配给孩子 j，递归下一包后回溯
            cnt[j] += cookies[i];
            dfs(i - 1);
            cnt[j] -= cookies[i];
        }
    }
}