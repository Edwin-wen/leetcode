// clang-format off
// ============================================================================
// 3207. 与敌人战斗后的最大分数 - 方法一：贪心 + 排序
//
// 【题目描述】
// 给你一个下标从 0 开始的整数数组 enemyEnergies ，它表示一个下标从 0 开始的敌人能量数组。
//
// 同时给你一个整数 currentEnergy ，它表示你一开始拥有的能量值总量。
//
// 你一开始的分数为 0 ，且一开始所有的敌人都未标记。
//
// 你可以通过以下操作 之一 任意次（也可以 0 次）来得分：
//
// - 选择一个 未标记 且满足 currentEnergy >= enemyEnergies[i] 的敌人 i 。在这个操作中：
//
// - 你会获得 1 分。
//
// - 你的能量值减少 enemyEnergies[i] ，也就是说 currentEnergy = currentEnergy - enemyEnergies[i] 。
//
// - 如果你目前 至少 有 1 分，你可以选择一个 未标记 的敌人 i 。在这个操作中：
//
// - 你的能量值增加 enemyEnergies[i] ，也就是说 currentEnergy = currentEnergy + enemyEnergies[i] 。
//
// - 敌人 i 被标记 。
//
// 请你返回通过以上操作，最多 可以获得多少分。
//
// 示例 1：
//
// 输入：enemyEnergies = [3,2,2], currentEnergy = 2
//
// 输出：3
//
// 解释：
//
// 通过以下操作可以得到最大得分 3 分：
//
// - 对敌人 1 使用第一种操作：points 增加 1 ，currentEnergy 减少 2 。所以 points = 1 且 currentEnergy = 0 。
//
// - 对敌人 0 使用第二种操作：currentEnergy 增加 3 ，敌人 0 被标记。所以 points = 1 ，currentEnergy = 3 ，被标记的敌人包括 [0] 。
//
// - 对敌人 2 使用第一种操作：points 增加 1 ，currentEnergy 减少 2 。所以 points = 2 且 currentEnergy = 1 ，被标记的敌人包括[0] 。
//
// - 对敌人 2 使用第二种操作：currentEnergy 增加 2 ，敌人 2 被标记。所以 points = 2 ，currentEnergy = 3 且被标记的敌人包括 [0, 2] 。
//
// - 对敌人 1 使用第一种操作：points 增加 1 ，currentEnergy 减少 2 。所以 points = 3 ，currentEnergy = 1 ，被标记的敌人包括 [0, 2] 。
//
// 示例 2：
//
// 输入：enemyEnergies = [2], currentEnergy = 10
//
// 输出：5
//
// 解释：
//
// 通过对敌人 0 进行第一种操作 5 次，得到最大得分。
//
// 提示：
//
// - 1 <= enemyEnergies.length <= 10^5
//
// - 1 <= enemyEnergies[i] <= 10^9
//
// - 0 <= currentEnergy <= 10^9
//
// 【算法思路】
// 贪心策略：得分操作（耗能量得 1 分）应始终作用在能量最小的敌人上，以最省能量的方式换取分数；补充能量操作（标记敌人并吸收其能量）应作用在其余敌人上。
// 先将 enemyEnergies 升序排序：若初始能量 currentEnergy < enemyEnergies[0]，连 1 分都无法获得，直接返回 0。
// 否则至少能拿到 1 分，从而可以吸收除最小敌人外所有敌人的能量；从大到小遍历每个敌人，先用当前能量尽可能多地从最小敌人处换分（整除并取余），再吸收当前敌人能量。
//
// 【图示推演】
// 以 enemyEnergies = [3, 2, 2], currentEnergy = 2 为例，排序后 [2, 2, 3]：
//   初始能量 2 >= 2，可以启动
//   i=2 (3): 2 // 2 = 1 分 (余0)，吸收 3 -> 能量 3
//   i=1 (2): 3 // 2 = 1 分 (余1)，吸收 2 -> 能量 3
//   i=0 (2): 3 // 2 = 1 分 (余1)，循环结束 -> 总计 3 分
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，空间复杂度：O(log n)，其中 n 为敌人数量。
// ============================================================================
// clang-format on

class Solution {
public:
    long long maximumPoints(vector<int>& enemyEnergies, int currentEnergy) {
        sort(enemyEnergies.begin(), enemyEnergies.end());
        // 初始能量不足以击败最弱敌人，无法获得首分，直接返回 0
        if (currentEnergy < enemyEnergies[0]) {
            return 0;
        }
        long long ans = 0;
        for (int i = enemyEnergies.size() - 1; i >= 0; --i) {
            // 用当前能量尽量多地从最弱敌人处换取分数并保留余量
            ans += currentEnergy / enemyEnergies[0];
            currentEnergy %= enemyEnergies[0];
            // 吸收当前敌人的能量（标记该敌人）
            currentEnergy += enemyEnergies[i];
        }
        return ans;
    }
};