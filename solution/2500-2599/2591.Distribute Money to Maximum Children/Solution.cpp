// clang-format off
// ============================================================================
// 2591. 将钱分给最多的儿童 - 方法一：分类讨论
//
// 【算法思路】
// 1. 每人至少分 1 美元，因此当 money < children 时无解，直接返回 -1；当 money > 8 * children 时必须至少一人超过 8 美元，最多 children - 1 人恰好拿 8 美元。
// 2. 当 money == 8 * children - 4 时，若让 children - 1 人拿 8 美元则最后一人恰好拿 4 美元违反规则，因此最多 children - 2 人拿 8 美元。
// 3. 其余情况先给每人分配 1 美元，剩余 money - children 美元每 7 美元可凑出一个 8 美元，故最大人数为 floor((money - children) / 7)。
//
// 【图示推演】
// 示例1: money = 20, children = 3
// money >= 3, money <= 24, money != 20? 注意 8*3-4 = 20！
// 若 2 人拿 8 美元，第 3 人拿 4 美元（违规），故返回 children - 2 = 1
// 示例2: money = 16, children = 2 -> (16 - 2) / 7 = 2
//
// 【复杂度分析】
// 时间复杂度：O(1)，空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
public:
    int distMoney(int money, int children) {
        // 总钱数不足以保证每人至少 1 美元，无解
        if (money < children) {
            return -1;
        }
        // 总钱数超过 8 * children，至少一人大于 8 美元
        if (money > 8 * children) {
            return children - 1;
        }
        // 避免最后一人恰好分到 4 美元，减少一名 8 美元儿童
        if (money == 8 * children - 4) {
            return children - 2;
        }
        // money-8x >= children-x, x <= (money-children)/7
        return (money - children) / 7;
    }
};