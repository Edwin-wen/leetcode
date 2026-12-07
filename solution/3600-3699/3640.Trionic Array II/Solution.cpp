// clang-format off
// ============================================================================
// 3640. 三段式数组 II - 方法一：分组循环
// 【算法思路】
// 使用分组循环依次切分极大三段式子数组：先找到严格递增段 [l..p]，再找严格递减段 [p..q]，最后找严格递增段 [q..r]；若任意一段退化则跳过。
// 对于确定的峰顶 p 和谷底 q，区间 [p-1..q+1] 必选，其和记为 s；再分别累加从 p-2 向左扩展到 l 的最大后缀和（至少为 0）与从 q+2 向右扩展的最大前缀和（至少为 0）更新答案，最后将指针回退到 q 复用第三段作为下一轮第一段。
// 【图示推演】
// 示例 nums = [0, -2, -1, -3, 0, 2, -1]：
//   l=0 无法升 -> 跳过；l=1: 严升 [-2,-1](p=2) -> 严降 [-1,-3](q=3) -> 严升 [-3,0,2]
//   必选段 [p-1..q+1] = [-2,-1,-3,0], s = -6
//   向右扩展得最大前缀 +2，向左无剩余 -> 总和 -6 + 2 = -4 -> 返回 -4
// 【复杂度分析】
// 时间复杂度：O(n)，每个下标至多被访问常数次；空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
public:
    long long maxSumTrionic(vector<int>& nums) {
        int n = nums.size();
        int i = 0;
        long long ans = LLONG_MIN;
        while (i < n) {
            int l = i;
            i += 1;
            // 第一段：扫描严格递增段，结束位置为峰顶 p
            while (i < n && nums[i - 1] < nums[i]) {
                i += 1;
            }
            if (i == l + 1) {
                continue;
            }

            int p = i - 1;
            long long s = nums[p - 1] + nums[p];
            // 第二段：扫描严格递减段并累加必选区间元素和
            while (i < n && nums[i - 1] > nums[i]) {
                s += nums[i];
                i += 1;
            }
            if (i == p + 1 || i == n || nums[i - 1] == nums[i]) {
                continue;
            }

            int q = i - 1;
            s += nums[i];
            i += 1;
            long long mx = 0, t = 0;
            // 第三段：向右扫描严格递增段，累加最大正前缀和
            while (i < n && nums[i - 1] < nums[i]) {
                t += nums[i];
                i += 1;
                mx = max(mx, t);
            }
            s += mx;

            mx = 0, t = 0;
            // 从 p-2 向左扫描第一段剩余部分，累加最大正后缀和并回退 i=q
            for (int j = p - 2; j >= l; j--) {
                t += nums[j];
                mx = max(mx, t);
            }
            s += mx;

            ans = max(ans, s);
            i = q;
        }
        return ans;
    }
};
