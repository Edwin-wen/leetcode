// clang-format off
// ============================================================================
// 2214. 通关游戏所需的最低生命值 - 方法一：贪心
// 【算法思路】
// 通关过程中生命值必须始终大于 0，若不使用护甲，所需最低初始生命值为所有关卡伤害之和 sum(damage) + 1。
// 护甲最多使用一次且最多抵挡 armor 点伤害，在某关卡 i 使用能减免 min(damage[i], armor) 点伤害。为使减免最大化，贪心地将护甲用在伤害最大的关卡 mx = max(damage)，最终答案为 sum(damage) - min(mx, armor) + 1。
// 【图示推演】
// 以 damage = [2, 7, 4, 3], armor = 4 为例：
// 总伤害 s = 2 + 7 + 4 + 3 = 16，最大单关伤害 mx = 7
// 护甲用在伤害 7 的关卡，减免 min(7, 4) = 4 点伤害
// 所需最低初始生命值 = 16 - 4 + 1 = 13
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为关卡数，一次遍历求总和与最大值。
// 空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
public:
    long long minimumHealth(vector<int>& damage, int armor) {
        long long s = 0;
        int mx = damage[0];
        for (int& v : damage) {
            // 一次遍历累加总伤害 s 并记录最大单关伤害 mx
            s += v;
            mx = max(mx, v);
        }
        // 护甲用在最大伤害关卡减免 min(mx, armor)，剩余总伤害加 1 即为最低生命值
        return s - min(mx, armor) + 1;
    }
};