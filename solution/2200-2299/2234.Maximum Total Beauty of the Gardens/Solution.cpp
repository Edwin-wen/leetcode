// clang-format off
// ============================================================================
// 2234. 花园的最大总美丽值 - 方法一：排序 + 前缀和 + 二分查找
// 【题目描述】
// Alice 是 n 个花园的园丁，她想通过种花，最大化她所有花园的总美丽值。
//
// 给你一个下标从 0 开始大小为 n 的整数数组 flowers ，其中 flowers[i] 是第 i 个花园里已经种的花的数目。已经种了的花 不能 移走。同时给你 newFlowers ，表示 Alice 额外可以种花的 最大数目 。同时给你的还有整数 target ，full 和 partial 。
//
// 如果一个花园有 至少 target 朵花，那么这个花园称为 完善的 ，花园的 总美丽值 为以下分数之 和 ：
//
// - 完善 花园数目乘以 full.
//
// - 剩余 不完善 花园里，花的 最少数目 乘以 partial 。如果没有不完善花园，那么这一部分的值为 0 。
//
// 请你返回 Alice 种最多 newFlowers 朵花以后，能得到的 最大 总美丽值。
//
// 示例 1：
//
// 输入：flowers = [1,3,1,1], newFlowers = 7, target = 6, full = 12, partial = 1
// 输出：14
// 解释：Alice 可以按以下方案种花
// - 在第 0 个花园种 2 朵花
// - 在第 1 个花园种 3 朵花
// - 在第 2 个花园种 1 朵花
// - 在第 3 个花园种 1 朵花
// 花园里花的数目为 [3,6,2,2] 。总共种了 2 + 3 + 1 + 1 = 7 朵花。
// 只有 1 个花园是完善的。
// 不完善花园里花的最少数目是 2 。
// 所以总美丽值为 1 * 12 + 2 * 1 = 12 + 2 = 14 。
// 没有其他方案可以让花园总美丽值超过 14 。
//
// 示例 2：
//
// 输入：flowers = [2,4,5,3], newFlowers = 10, target = 5, full = 2, partial = 6
// 输出：30
// 解释：Alice 可以按以下方案种花
// - 在第 0 个花园种 3 朵花
// - 在第 1 个花园种 0 朵花
// - 在第 2 个花园种 0 朵花
// - 在第 3 个花园种 2 朵花
// 花园里花的数目为 [5,4,5,5] 。总共种了 3 + 0 + 0 + 2 = 5 朵花。
// 有 3 个花园是完善的。
// 不完善花园里花的最少数目为 4 。
// 所以总美丽值为 3 * 2 + 4 * 6 = 6 + 24 = 30 。
// 没有其他方案可以让花园总美丽值超过 30 。
// 注意，Alice可以让所有花园都变成完善的，但这样她的总美丽值反而更小。
//
// 提示：
//
// - 1 <= flowers.length <= 10^5
//
// - 1 <= flowers[i], target <= 10^5
//
// - 1 <= newFlowers <= 10^10
//
// - 1 <= full, partial <= 10^5
//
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