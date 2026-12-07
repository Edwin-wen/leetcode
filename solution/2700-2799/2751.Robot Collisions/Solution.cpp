// clang-format off
// ============================================================================
// 2751. 机器人碰撞 - 方法一：栈模拟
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
