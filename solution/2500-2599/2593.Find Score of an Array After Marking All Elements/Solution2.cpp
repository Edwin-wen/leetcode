// clang-format off
// ============================================================================
// 2593. 标记所有元素后数组的分数 - 方法二：排序
//
// 【算法思路】
// 1. 元素被选择的顺序完全由静态的 (nums[i], i) 升序决定，因此直接对下标数组 idx 按 (nums[i], i) 排序即可避免堆操作。
// 2. 使用长度为 n + 2 的标记数组 vis（下标整体右移一位），从而无需判断 i-1 与 i+1 的越界边界。
// 3. 顺序遍历排序后的 idx，若 vis[i + 1] 为假，则累加 nums[i] 并将左右邻居对应的 vis[i] 和 vis[i + 2] 置为真。
//
// 【图示推演】
// 示例: nums = [2, 1, 3, 4, 5, 2]
// 排序后下标 idx = [1, 0, 5, 2, 3, 4]
// i=1: 未标记 -> ans=1, 标记 vis[1], vis[3] (对应原下标 0, 2)
// i=0: 已标记跳过 | i=5: 未标记 -> ans=3, 标记 vis[5], vis[7] (原下标 4)
// i=2: 已标记跳过 | i=3: 未标记 -> ans=7 | i=4: 已标记跳过 -> 返回 7
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
public:
    long long findScore(vector<int>& nums) {
        int n = nums.size();
        vector<int> idx(n);
        iota(idx.begin(), idx.end(), 0);
        // 对下标按 (nums[i], i) 升序排序
        sort(idx.begin(), idx.end(), [&](int i, int j) {
            return nums[i] < nums[j] || (nums[i] == nums[j] && i < j);
        });
        long long ans = 0;
        // 多开两位哨兵空间避免左右越界判断
        vector<bool> vis(n + 2);
        for (int i : idx) {
            if (!vis[i + 1]) {
                ans += nums[i];
                // 标记左右相邻位置（对应原下标 i-1 和 i+1）
                vis[i] = vis[i + 2] = true;
            }
        }
        return ans;
    }
};