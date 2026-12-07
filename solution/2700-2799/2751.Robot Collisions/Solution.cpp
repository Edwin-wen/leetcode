// clang-format off
// ============================================================================
// 2751. 机器人碰撞 - 方法一：栈模拟
// 【题目描述】
// 现有 n 个机器人，编号从 1 开始，每个机器人包含在路线上的位置、健康度和移动方向。
//
// 给你下标从 0 开始的两个整数数组 positions、healths 和一个字符串 directions（directions[i] 为 'L' 表示 向左 或 'R' 表示 向右）。 positions 中的所有整数 互不相同 。
//
// 所有机器人以 相同速度 同时 沿给定方向在路线上移动。如果两个机器人移动到相同位置，则会发生 碰撞 。
//
// 如果两个机器人发生碰撞，则将 健康度较低 的机器人从路线中 移除 ，并且另一个机器人的健康度 减少 1 。幸存下来的机器人将会继续沿着与之前 相同 的方向前进。如果两个机器人的健康度相同，则将二者都从路线中移除。
//
// 请你确定全部碰撞后幸存下的所有机器人的 健康度 ，并按照原来机器人编号的顺序排列。即机器人 1 （如果幸存）的最终健康度，机器人 2 （如果幸存）的最终健康度等。 如果不存在幸存的机器人，则返回空数组。
//
// 在不再发生任何碰撞后，请你以数组形式，返回所有剩余机器人的健康度（按机器人输入中的编号顺序）。
//
// 注意：位置 positions 可能是乱序的。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：positions = [5,4,3,2,1], healths = [2,17,9,15,10], directions = "RRRRR"
// 输出：[2,17,9,15,10]
// 解释：在本例中不存在碰撞，因为所有机器人向同一方向移动。所以，从第一个机器人开始依序返回健康度，[2, 17, 9, 15, 10] 。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：positions = [3,5,2,6], healths = [10,10,15,12], directions = "RLRL"
// 输出：[14]
// 解释：本例中发生 2 次碰撞。首先，机器人 1 和机器人 2 将会碰撞，因为二者健康度相同，二者都将被从路线中移除。接下来，机器人 3 和机器人 4 将会发生碰撞，由于机器人 4 的健康度更小，则它会被移除，而机器人 3 的健康度变为 15 - 1 = 14 。仅剩机器人 3 ，所以返回 [14] 。
//
// 示例 3：
//
// [图示见题面]
//
// 输入：positions = [1,2,5,6], healths = [10,10,11,11], directions = "RLRL"
// 输出：[]
// 解释：机器人 1 和机器人 2 将会碰撞，因为二者健康度相同，二者都将被从路线中移除。机器人 3 和机器人 4 将会碰撞，因为二者健康度相同，二者都将被从路线中移除。所以返回空数组 [] 。
//
// 提示：
//
// - 1 <= positions.length == healths.length == directions.length == n <= 10^5
//
// - 1 <= positions[i], healths[i] <= 10^9
//
// - directions[i] == 'L' 或 directions[i] == 'R'
//
// - positions 中的所有值互不相同
//
// 【算法思路】
// 1. 将所有机器人下标按初始位置 positions 升序排序，从左到右依次处理。
// 2. 维护栈保存当前仍存活且向右移动（R）的机器人；遇到向左移动（L）的机器人时，持续与栈顶碰撞。
// 3. 碰撞时健康度大者减 1、小者清零移除，相等则双双清零；最终按原编号顺序收集 healths > 0 的结果。
// 【图示推演】
// 例: pos=[3,5,2,6], health=[10,10,15,12], dir=「RLRL」
// 按位置排序: idx=2(pos=2,R,15), idx=0(pos=3,R,10), idx=1(pos=5,L,10), idx=3(pos=6,L,12)
// idx=2,0 入栈: stk=[2, 0]
// idx=1(L,10) 撞栈顶 0(R,10): 相等同归于尽 -> stk=[2]
// idx=3(L,12) 撞栈顶 2(R,15): 2 胜出变为 14 -> 幸存 [14]
// 【复杂度分析】
// 时间复杂度：O(n log n)；空间复杂度：O(n)，其中 n 为机器人数量。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> survivedRobotsHealths(vector<int>& positions, vector<int>& healths, string directions) {
        int n = positions.size();
        vector<int> idx(n);
        iota(idx.begin(), idx.end(), 0);

        // 按机器人初始位置从小到大对下标排序
        sort(idx.begin(), idx.end(), [&](int a, int b) {
            return positions[a] < positions[b];
        });

        vector<int> stk;

        for (int i : idx) {
            // 向右移动的机器人入栈，等待与右侧向左的机器人碰撞
            if (directions[i] == 'R') {
                stk.push_back(i);
                continue;
            }

            // 向左移动的机器人与栈顶向右机器人循环对撞
            while (!stk.empty() && healths[i] > 0) {
                int j = stk.back();

                if (healths[j] > healths[i]) {
                    healths[j]--;
                    healths[i] = 0;
                } else if (healths[j] < healths[i]) {
                    healths[i]--;
                    healths[j] = 0;
                    stk.pop_back();
                } else {
                    healths[i] = healths[j] = 0;
                    stk.pop_back();
                    break;
                }
            }
        }

        vector<int> ans;
        // 按原始输入顺序收集所有幸存机器人的健康度
        for (int h : healths) {
            if (h > 0) {
                ans.push_back(h);
            }
        }
        return ans;
    }
};
