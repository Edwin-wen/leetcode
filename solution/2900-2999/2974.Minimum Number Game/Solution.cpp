// clang-format off
// ============================================================================
// 2974. 最小数字游戏 - 方法一：模拟 + 优先队列（小根堆）
//
// 【算法思路】
// 将所有元素加入小根堆 pq；每轮游戏连续弹出堆顶两个最小元素 a（Alice 移除）和 b（Bob 移除）。
// 按规则 Bob 先将 b 加入结果数组，Alice 再将 a 加入结果数组，重复直至堆为空。
//
// 【图示推演】
// 以 nums = [5, 4, 2, 3] 为例：
//   建小根堆：[2, 3, 4, 5]
//   第 1 轮：弹出 a=2, b=3 -> 依次追加 3, 2 -> arr = [3, 2]
//   第 2 轮：弹出 a=4, b=5 -> 依次追加 5, 4 -> arr = [3, 2, 5, 4]
//   返回 [3, 2, 5, 4]
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，建堆与 n 次弹出操作共耗时 O(n log n)。
// 空间复杂度：O(n)，小根堆存储全部元素。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> numberGame(vector<int>& nums) {
        // 建立小根堆，便于每轮 O(log n) 取出当前最小的两个元素
        priority_queue<int, vector<int>, greater<int>> pq;
        for (int x : nums) {
            pq.push(x);
        }
        vector<int> ans;
        while (pq.size()) {
            // Alice 先取最小元素 a，Bob 再取次小元素 b
            int a = pq.top();
            pq.pop();
            int b = pq.top();
            pq.pop();
            // Bob 先将 b 放入结果，Alice 再将 a 放入结果
            ans.push_back(b);
            ans.push_back(a);
        }
        return ans;
    }
};