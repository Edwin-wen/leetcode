// clang-format off
// ============================================================================
// 2838. 英雄可以获得的最大金币数 - 方法一：排序 + 前缀和 + 二分查找
//
// 【题目描述】
// 在一场战斗中，n 位英雄正在试图击败 m 个怪物。你将得到两个下标从 1 开始的 正整数 数组 heroes 和 monsters，长度分别为 n 和 m。数组 heroes[i] 代表第 i 位英雄的力量，而 monsters[i] 代表第 i 个怪物的力量。
//
// 如果 monsters[j] <= heroes[i]，则第 i 位英雄可以击败第 j 个怪物。
//
// 你还将获得一个下标从 1 开始的 正整数 数组 coins，长度为 m 。数组 coins[i] 表示每位英雄在击败第 i 个怪物后可以获得的金币数。
//
// 返回一个长度为 n 的数组 ans，其中 ans[i] 是第 i 位英雄从这场战斗中能收集到的 最大 金币数。
//
// 注意
//
// - 击败怪物后，英雄的生命值不会减少。
//
// - 多位英雄可以击败同一个怪物，但每个怪物只能被同一位英雄击败一次。
//
// 示例 1：
//
// 输入：heroes = [1,4,2], monsters = [1,1,5,2,3], coins = [2,3,4,5,6]
// 输出：[5,16,10]
// 解释：对于每位英雄，我们列出了所有他可以击败的怪物的下标：
// 第 1 位英雄：[1,2]，因为这位英雄的力量为 1，且 monsters[1], monsters[2] <= 1。因此这位英雄收集的金币为 coins[1] + coins[2] = 5 金币。
// 第 2 位英雄：[1,2,4,5]，因为这位英雄的力量为 4，且 monsters[1], monsters[2], monsters[4], monsters[5] <= 4。因此这位英雄收集的金币为 coins[1] + coins[2] + coins[4] + coins[5] = 16 金币。
// 第 3 位英雄：[1,2,4]，因为这位英雄的力量为 2，且 monsters[1], monsters[2], monsters[4] <= 2。因此这位英雄收集的金币为 coins[1] + coins[2] + coins[4] = 10 金币。
// 因此答案为 [5,16,10]。
//
// 示例 2：
//
// 输入：heroes = [5], monsters = [2,3,1,2], coins = [10,6,5,2]
// 输出：[23]
// 解释：这位英雄可以击败所有怪物，因为 monsters[i] <= 5。所以他收集了所有的金币：coins[1] + coins[2] + coins[3] + coins[4] = 23，因此答案为 [23]。
//
// 示例 3：
//
// 输入：heroes = [4,4], monsters = [5,7,8], coins = [1,1,1]
// 输出：[0,0]
// 解释：在这个例子中，没有英雄可以击败怪物。因此答案为 [0,0] 。
//
// 提示：
//
// - 1 <= n == heroes.length <= 10^5
//
// - 1 <= m == monsters.length <= 10^5
//
// - coins.length == m
//
// - 1 <= heroes[i], monsters[i], coins[i] <= 10^9
//
// 【算法思路】
// 力量为 h 的英雄可以击败所有力量 monsters[j] <= h 的怪物并获得对应金币。
// 将怪物下标 idx 按怪物力量 monsters[j] 升序排序，并预处理排序后对应金币的前缀和数组 s。
// 对每位英雄的力量 h，二分查找第一个力量严格大于 h 的怪物位置 i（upper_bound），前缀和 s[i] 即为该英雄可获最大金币数。
//
// 【图示推演】
// 以 heroes = [1, 4, 2], monsters = [1, 1, 5, 2, 3], coins = [2, 3, 4, 5, 6] 为例：
//   按怪物力量排序后：力量 [1, 1, 2, 3, 5]，金币 [2, 3, 5, 6, 4]
//   金币前缀和 s = [0, 2, 5, 10, 16, 20]
//   h=1 -> 首个 >1 的下标为 2 -> s[2] = 5
//   h=4 -> 首个 >4 的下标为 4 -> s[4] = 16
//   h=2 -> 首个 >2 的下标为 3 -> s[3] = 10 => 返回 [5, 16, 10]
//
// 【复杂度分析】
// 时间复杂度：O((m + n) log m)，排序怪物 O(m log m)，n 次二分查找 O(n log m)。
// 空间复杂度：O(m)，用于存储排序下标数组 idx 和前缀和数组 s。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<long long> maximumCoins(vector<int>& heroes, vector<int>& monsters, vector<int>& coins) {
        int m = monsters.size();
        vector<int> idx(m);
        iota(idx.begin(), idx.end(), 0);
        // 按怪物力量从小到大对下标数组排序
        sort(idx.begin(), idx.end(), [&](int i, int j) {
            return monsters[i] < monsters[j];
        });
        long long s[m + 1];
        s[0] = 0;
        for (int i = 1; i <= m; ++i) {
            // 预处理排序后怪物对应金币的前缀和
            s[i] = s[i - 1] + coins[idx[i - 1]];
        }
        vector<long long> ans;
        auto search = [&](int x) {
            int l = 0, r = m;
            while (l < r) {
                int mid = (l + r) >> 1;
                // 二分查找首个力量严格大于 x 的怪物位置
                if (monsters[idx[mid]] > x) {
                    r = mid;
                } else {
                    l = mid + 1;
                }
            }
            return l;
        };
        for (int h : heroes) {
            // 前缀和 s[search(h)] 即为英雄 h 可得最大金币数
            ans.push_back(s[search(h)]);
        }
        return ans;
    }
};