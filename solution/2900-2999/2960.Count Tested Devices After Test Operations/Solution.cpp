// clang-format off
// ============================================================================
// 2960. 统计已测试设备 - 方法一：模拟
//
// 【题目描述】
// 给你一个长度为 n 、下标从 0 开始的整数数组 batteryPercentages ，表示 n 个设备的电池百分比。
//
// 你的任务是按照顺序测试每个设备 i，执行以下测试操作：
//
// - 如果 batteryPercentages[i] 大于 0：
//
// - 增加 已测试设备的计数。
//
// - 将下标 j 在 [i + 1, n - 1] 的所有设备的电池百分比减少 1，确保它们的电池百分比 不会低于 0 ，即 batteryPercentages[j] = max(0, batteryPercentages[j] - 1)。
//
// - 移动到下一个设备。
//
// - 否则，移动到下一个设备而不执行任何测试。
//
// 返回一个整数，表示按顺序执行测试操作后 已测试设备 的数量。
//
// 示例 1：
//
// 输入：batteryPercentages = [1,1,2,1,3]
// 输出：3
// 解释：按顺序从设备 0 开始执行测试操作：
// 在设备 0 上，batteryPercentages[0] > 0 ，现在有 1 个已测试设备，batteryPercentages 变为 [1,0,1,0,2] 。
// 在设备 1 上，batteryPercentages[1] == 0 ，移动到下一个设备而不进行测试。
// 在设备 2 上，batteryPercentages[2] > 0 ，现在有 2 个已测试设备，batteryPercentages 变为 [1,0,1,0,1] 。
// 在设备 3 上，batteryPercentages[3] == 0 ，移动到下一个设备而不进行测试。
// 在设备 4 上，batteryPercentages[4] > 0 ，现在有 3 个已测试设备，batteryPercentages 保持不变。
// 因此，答案是 3 。
//
// 示例 2：
//
// 输入：batteryPercentages = [0,1,2]
// 输出：2
// 解释：按顺序从设备 0 开始执行测试操作：
// 在设备 0 上，batteryPercentages[0] == 0 ，移动到下一个设备而不进行测试。
// 在设备 1 上，batteryPercentages[1] > 0 ，现在有 1 个已测试设备，batteryPercentages 变为 [0,1,1] 。
// 在设备 2 上，batteryPercentages[2] > 0 ，现在有 2 个已测试设备，batteryPercentages 保持不变。
// 因此，答案是 2 。
//
// 提示：
//
// - 1 <= n == batteryPercentages.length <= 100
//
// - 0 <= batteryPercentages[i] <= 100
//
// 【算法思路】
// 每测试一台设备，其后所有设备电量都会减 1，因此遍历到当前设备时，前面已测试的设备数 ans 恰等于当前设备累计被扣除的电量。
// 无需真正修改原数组：只要当前设备初始电量 x > ans，说明扣除后仍有正电量，可进行测试并令 ans 加 1。
//
// 【图示推演】
// 以 batteryPercentages = [1, 1, 2, 1, 3] 为例：
//   x=1 > ans=0 -> 测试，ans=1
//   x=1 <= ans=1 -> 跳过
//   x=2 > ans=1 -> 测试，ans=2
//   x=1 <= ans=2 -> 跳过
//   x=3 > ans=2 -> 测试，ans=3 -> 返回 3
//
// 【复杂度分析】
// 时间复杂度：O(n)，单次遍历数组。
// 空间复杂度：O(1)，仅维护计数器 ans。
// ============================================================================
// clang-format on

class Solution {
public:
    int countTestedDevices(vector<int>& batteryPercentages) {
        int ans = 0;
        // 顺序遍历每台设备的初始电量
        for (int x : batteryPercentages) {
            // 初始电量大于已测试数 ans 即扣除后仍为正，计数加 1
            ans += x > ans;
        }
        return ans;
    }
};