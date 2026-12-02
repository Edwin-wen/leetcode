// clang-format off
// ============================================================================
// 2234. 花园的最大总美丽值 - 方法一：排序 + 前缀和 + 二分查找
// 【算法思路】
// 将 flowers 升序排序并预处理前缀和 s：要凑出 x 个完善花园，贪心地选择花数最多的后 x 个花园补到 target，使剩余新花 newFlowers 尽可能多。
// 从初始已完善的花园数起枚举最终完善个数 x，每次扣除将 flowers[n - x] 补到 target 所需的花；若剩余新花小于 0 则终止。
// 对剩余的 n - x 个不完善花园，在前 [0, n - x - 1] 上二分最大下标 l，使把前 l + 1 个花园抬平到 flowers[l] 的代价不超过剩余新花，再将多余新花均分给这 l + 1 个花园（上限 target - 1），更新最大总美丽值。
// 【图示推演】
// 以 flowers = [1, 1, 1, 3], newFlowers = 7, target = 6, full = 12, partial = 1 为例：
// x=0 (剩余7花): 前缀全抬到 1 需 0 花，再全抬到 3 需 6 花，余 1 花分给 4 个不够 -> y = 3, 美丽值 = 0*12 + 3*1 = 3
// x=1 (补 flowers[3]=3 需 3 花，剩 4 花): 对 [1,1,1] 二分得 l=2，cost=0，均分 4 花得 y = min(1+4/3, 5) = 2 -> 美丽值 = 1*12 + 2*1 = 14
// x=2 (补 flowers[2]=1 需 5 花，剩 -1 < 0): 终止，最终最大总美丽值为 14。
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序与每次枚举中的二分查找均为 O(n log n)。
// 空间复杂度：O(n)，用于存储前缀和数组 s。
// ============================================================================
// clang-format on

class Solution {
public:
    long long maximumBeauty(vector<int>& flowers, long long newFlowers, int target, int full, int partial) {
        sort(flowers.begin(), flowers.end());
        int n = flowers.size();
        long long s[n + 1];
        s[0] = 0;
        for (int i = 1; i <= n; ++i) {
            s[i] = s[i - 1] + flowers[i - 1];
        }
        long long ans = 0;
        // 统计初始已达到 target 的完善花园数量
        int i = flowers.end() - lower_bound(flowers.begin(), flowers.end(), target);
        for (int x = i; x <= n; ++x) {
            // 扣除将当前第 n-x 个花园补成完善花园所需的花数
            newFlowers -= (x == 0 ? 0 : max(target - flowers[n - x], 0));
            if (newFlowers < 0) {
                break;
            }
            int l = 0, r = n - x - 1;
            while (l < r) {
                int mid = (l + r + 1) >> 1;
                if (1LL * flowers[mid] * (mid + 1) - s[mid + 1] <= newFlowers) {
                    l = mid;
                // 二分查找能用剩余新花全部抬平到 flowers[mid] 的最大前缀右端点
                } else {
                    r = mid - 1;
                }
            }
            int y = 0;
            if (r != -1) {
                long long cost = 1LL * flowers[l] * (l + 1) - s[l + 1];
                long long mx = flowers[l] + (newFlowers - cost) / (l + 1);
                long long threshold = target - 1;
                // 将剩余新花均分给前 l+1 个花园，且不完善花园最小值不超过 target - 1
                y = min(mx, threshold);
            }
            ans = max(ans, 1LL * x * full + 1LL * y * partial);
        }
        return ans;
    }
};