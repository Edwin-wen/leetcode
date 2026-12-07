// clang-format off
// ============================================================================
// 2974. 最小数字游戏 - 方法一：模拟 + 优先队列（小根堆）
//
// 【题目描述】
// 你有一个下标从 0 开始、长度为 偶数 的整数数组 nums ，同时还有一个空数组 arr 。Alice 和 Bob 决定玩一个游戏，游戏中每一轮 Alice 和 Bob 都会各自执行一次操作。游戏规则如下：
//
// - 每一轮，Alice 先从 nums 中移除一个 最小 元素，然后 Bob 执行同样的操作。
//
// - 接着，Bob 会将移除的元素添加到数组 arr 中，然后 Alice 也执行同样的操作。
//
// - 游戏持续进行，直到 nums 变为空。
//
// 返回结果数组 arr 。
//
// 示例 1：
//
// 输入：nums = [5,4,2,3]
// 输出：[3,2,5,4]
// 解释：第一轮，Alice 先移除 2 ，然后 Bob 移除 3 。然后 Bob 先将 3 添加到 arr 中，接着 Alice 再将 2 添加到 arr 中。于是 arr = [3,2] 。
// 第二轮开始时，nums = [5,4] 。Alice 先移除 4 ，然后 Bob 移除 5 。接着他们都将元素添加到 arr 中，arr 变为 [3,2,5,4] 。
//
// 示例 2：
//
// 输入：nums = [2,5]
// 输出：[5,2]
// 解释：第一轮，Alice 先移除 2 ，然后 Bob 移除 5 。然后 Bob 先将 5 添加到 arr 中，接着 Alice 再将 2 添加到 arr 中。于是 arr = [5,2] 。
//
// 提示：
//
// - 1 <= nums.length <= 100
//
// - 1 <= nums[i] <= 100
//
// - nums.length % 2 == 0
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