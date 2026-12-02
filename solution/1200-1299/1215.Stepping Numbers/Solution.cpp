// clang-format off
// ============================================================================
// 1215. 步进数 - 方法一：BFS 按位生成
// 【算法思路】
// 1. 步进数的相邻位数字绝对差为 1，因此以 1..9 为起点进行广度优先搜索，每次取队首 v（末位为 x = v % 10），按先小后大顺序扩展 v*10 + (x-1)（若 x > 0）与 v*10 + (x+1)（若 x < 9）。
// 2. BFS 生成的步进数天然按数值严格递增，出队时若 v > high 即可提前终止；若 v >= low 则收入答案（low == 0 时需先特判加入 0）。
// 【图示推演】
// low = 10, high = 15
// 初始队列: [1, 2, ..., 9] (均 < 10 不收入，但继续扩展)
// 1 扩展出 10, 12; 2 扩展出 21 (>15 停止)
// 落入 [10, 15] 的结果: [10, 12]
// 【复杂度分析】
// 时间复杂度：O(2^D)，D 为 high 的十进制位数（D <= 10）；空间复杂度：O(2^D)。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> countSteppingNumbers(int low, int high) {
        vector<int> ans;
        // 特判 0，避免 BFS 中产生带前导零的无效数
        if (low == 0) {
            ans.push_back(0);
        }
        queue<long long> q;
        for (int i = 1; i < 10; ++i) {
            q.push(i);
        }
        while (!q.empty()) {
            long long v = q.front();
            q.pop();
            // BFS 出队数值单调递增，超过 high 时即可提前结束
            if (v > high) {
                break;
            }
            if (v >= low) {
                ans.push_back(v);
            }
            int x = v % 10;
            // 末位减 1 与加 1 分别扩展下一位步进数
            if (x > 0) {
                q.push(v * 10 + x - 1);
            }
            if (x < 9) {
                q.push(v * 10 + x + 1);
            }
        }
        return ans;
    }
};