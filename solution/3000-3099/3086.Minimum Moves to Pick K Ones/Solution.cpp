// clang-format off
// ============================================================================
// 3086. 拾起 K 个 1 需要的最少行动次数 - 方法一：贪心 + 前缀和 + 二分查找
//
// 【题目描述】
// 给你一个下标从 0 开始的二进制数组 nums，其长度为 n ；另给你一个 正整数 k 以及一个 非负整数 maxChanges 。
//
// Alice 在玩一个游戏，游戏的目标是让 Alice 使用 最少 数量的 行动 次数从 nums 中拾起 k 个 1 。游戏开始时，Alice 可以选择数组 [0, n - 1] 范围内的任何索引 aliceIndex 站立。如果 nums[aliceIndex] == 1 ，Alice 会拾起一个 1 ，并且 nums[aliceIndex] 变成0（这 不算 作一次行动）。之后，Alice 可以执行 任意数量 的 行动（包括零次），在每次行动中 Alice 必须 恰好 执行以下动作之一：
//
// - 选择任意一个下标 j != aliceIndex 且满足 nums[j] == 0 ，然后将 nums[j] 设置为 1 。这个动作最多可以执行 maxChanges 次。
//
// - 选择任意两个相邻的下标 x 和 y（|x - y| == 1）且满足 nums[x] == 1, nums[y] == 0 ，然后交换它们的值（将 nums[y] = 1 和 nums[x] = 0）。如果 y == aliceIndex，在这次行动后 Alice 拾起一个 1 ，并且 nums[y] 变成 0 。
//
// 返回 Alice 拾起 恰好 k 个 1 所需的 最少 行动次数。
//
// 示例 1：
//
// 输入：nums = [1,1,0,0,0,1,1,0,0,1], k = 3, maxChanges = 1
//
// 输出：3
//
// 解释：如果游戏开始时 Alice 在 aliceIndex == 1 的位置上，按照以下步骤执行每个动作，他可以利用 3 次行动拾取 3 个 1 ：
//
// - 游戏开始时 Alice 拾取了一个 1 ，nums[1] 变成了 0。此时 nums 变为 [1,0,0,0,0,1,1,0,0,1] 。
//
// - 选择 j == 2 并执行第一种类型的动作。nums 变为 [1,0,1,0,0,1,1,0,0,1]
//
// - 选择 x == 2 和 y == 1 ，并执行第二种类型的动作。nums 变为 [1,1,0,0,0,1,1,0,0,1] 。由于 y == aliceIndex，Alice 拾取了一个 1 ，nums 变为 [1,0,0,0,0,1,1,0,0,1] 。
//
// - 选择 x == 0 和 y == 1 ，并执行第二种类型的动作。nums 变为 [0,1,0,0,0,1,1,0,0,1] 。由于 y == aliceIndex，Alice 拾取了一个 1 ，nums 变为 [0,0,0,0,0,1,1,0,0,1] 。
//
// 请注意，Alice 也可能执行其他的 3 次行动序列达成拾取 3 个 1 。
//
// 示例 2：
//
// 输入：nums = [0,0,0,0], k = 2, maxChanges = 3
//
// 输出：4
//
// 解释：如果游戏开始时 Alice 在 aliceIndex == 0 的位置上，按照以下步骤执行每个动作，他可以利用 4 次行动拾取 2 个 1 ：
//
// - 选择 j == 1 并执行第一种类型的动作。nums 变为 [0,1,0,0] 。
//
// - 选择 x == 1 和 y == 0 ，并执行第二种类型的动作。nums 变为 [1,0,0,0] 。由于 y == aliceIndex，Alice 拾起了一个 1 ，nums 变为 [0,0,0,0] 。
//
// - 再次选择 j == 1 并执行第一种类型的动作。nums 变为 [0,1,0,0] 。
//
// - 再次选择 x == 1 和 y == 0 ，并执行第二种类型的动作。nums 变为 [1,0,0,0] 。由于y == aliceIndex，Alice 拾起了一个 1 ，nums 变为 [0,0,0,0] 。
//
// 提示：
//
// - 2 <= n <= 10^5
//
// - 0 <= nums[i] <= 1
//
// - 1 <= k <= 10^5
//
// - 0 <= maxChanges <= 10^5
//
// - maxChanges + sum(nums) >= k
//
// 【算法思路】
// 1. 预处理 1 的个数前缀和 cnt 和 1 的下标前缀和 s，枚举 Alice 的站立位置 i（1-based）。
// 2. 贪心按代价从小到大拾取 1：先免费拿走位置 i 的 1（代价 0），再拿相邻位置 i-1、i+1 的 1（每个代价 1），再尽可能用 maxChanges 在邻位造 1 并移过来（每个代价 2）。
// 3. 若仍需 need 个 1，则必从距离 >= 2 的位置移动而来；二分搜索最小半径 mid，使区间 [i-mid, i-2] 与 [i+2, i+mid] 内 1 的总数 >= need，用前缀和 O(1) 算出移动总步数并更新答案。
//
// 【图示推演】
// 以 nums = [1,1,0,0,0,1,1,0,0,1], k = 3, maxChanges = 1 为例：
// 枚举站立位置 i = 2（0-based 下标 1，nums[1]=1）：
// 自身免费拿 1 个（need=2, t=0）；左邻 i=1 为 1，花 1 步拿走（need=1, t=1）
// 剩余 need=1 <= maxChanges=1，用 1 次造 1 + 1 次移动花 2 步拿走（need=0, t=3）
// 遍历所有 i 后最小行动次数为 3。
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为数组长度，枚举站立位置 O(n)，每次二分半径 O(log n)。
// 空间复杂度：O(n)，用于存储个数前缀和 cnt 与下标前缀和 s。
// ============================================================================
// clang-format on

class Solution {
public:
    long long minimumMoves(vector<int>& nums, int k, int maxChanges) {
        int n = nums.size();
        vector<int> cnt(n + 1, 0);
        vector<long long> s(n + 1, 0);

        for (int i = 1; i <= n; ++i) {
            // 预处理前缀 1 的个数 cnt 和前缀 1 的下标和 s
            cnt[i] = cnt[i - 1] + nums[i - 1];
            s[i] = s[i - 1] + 1LL * i * nums[i - 1];
        }

        long long ans = LLONG_MAX;

        for (int i = 1; i <= n; ++i) {
            long long t = 0;
            int need = k - nums[i - 1];

            // 优先拿取相邻位置 i-1 和 i+1 上的 1（单次代价为 1）
            for (int j = i - 1; j <= i + 1; j += 2) {
                if (need > 0 && 1 <= j && j <= n && nums[j - 1] == 1) {
                    --need;
                    ++t;
                }
            }

            // 其次利用 maxChanges 在邻位造 1 并移动（单次代价为 2）
            int c = min(need, maxChanges);
            need -= c;
            t += c * 2;

            if (need <= 0) {
                ans = min(ans, t);
                continue;
            }

            int l = 2, r = max(i - 1, n - i);

            // 仍不够时，二分最小半径 mid 覆盖足够多距离 >= 2 的 1
            while (l <= r) {
                int mid = (l + r) / 2;
                int l1 = max(1, i - mid), r1 = max(0, i - 2);
                int l2 = min(n + 1, i + 2), r2 = min(n, i + mid);

                int c1 = cnt[r1] - cnt[l1 - 1];
                int c2 = cnt[r2] - cnt[l2 - 1];

                if (c1 + c2 >= need) {
                    // 利用下标前缀和 O(1) 计算左右两段内所有 1 移动到 i 的总距离
                    long long t1 = 1LL * c1 * i - (s[r1] - s[l1 - 1]);
                    long long t2 = s[r2] - s[l2 - 1] - 1LL * c2 * i;
                    ans = min(ans, t + t1 + t2);
                    r = mid - 1;
                } else {
                    l = mid + 1;
                }
            }
        }

        return ans;
    }
};