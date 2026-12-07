// clang-format off
// ============================================================================
// 1090. 受标签影响的最大值 - 方法一：贪心 + 排序 + 哈希表
//
// 【题目描述】
// 以两个整数数组 values 和 labels 给定 n 个项的值和标签，并且给出两个整数 numWanted 和 useLimit 。
//
// 你的任务是从这些项中找到一个值的和 最大 的子集使得：
//
// - 项的数量 最多 为 numWanted。
//
// - 相同标签的项的数量 最多 为 useLimit。
//
// 返回最大的和。
//
// 示例 1：
//
// 输入：values = [5,4,3,2,1], labels = [1,1,2,2,3], numWanted = 3, useLimit = 1
//
// 输出：9
//
// 解释：
//
// 选择的子集是第一个、第三个和第五个项，其值之和为 5 + 3 + 1。
//
// 示例 2：
//
// 输入：values = [5,4,3,2,1], labels = [1,3,3,3,2], numWanted = 3, useLimit = 2
//
// 输出：12
//
// 解释：
//
// 选择的子集是第一个、第二个和第三个项，其值之和为 5 + 4 + 3。
//
// 示例 3：
//
// 输入：values = [9,8,8,7,6], labels = [0,0,0,1,1], numWanted = 3, useLimit = 1
//
// 输出：16
//
// 解释：
//
// 选择的子集是第一个和第四个项，其值之和为 9 + 7。
//
// 提示：
//
// - n == values.length == labels.length
//
// - 1 <= n <= 2 * 10^4
//
// - 0 <= values[i], labels[i] <= 2 * 10^4
//
// - 1 <= numWanted, useLimit <= n
//
// 【算法思路】
// 要使选出子集的值之和最大，在满足总数不超过 numWanted 且同一标签最多选 useLimit 次的前提下，应贪心地优先选择数值大的元素。
// 将 (value, label) 配对后按 value 降序排列，顺序遍历并使用哈希表记录各标签已选次数，未达上限则选入，选满 numWanted 个即停止。
//
// 【图示推演】
// values = [5,4,3,2,1], labels = [1,1,2,2,3], numWanted = 3, useLimit = 1
// 按值降序：(5,1), (4,1), (3,2), (2,2), (1,3)
//   选 (5,1) -> cnt[1]=1 <= 1, num=1, ans=5
//   跳 (4,1) -> cnt[1]=1 已达上限
//   选 (3,2) -> cnt[2]=1 <= 1, num=2, ans=8
//   跳 (2,2) -> cnt[2]=1 已达上限
//   选 (1,3) -> cnt[3]=1 <= 1, num=3, ans=9 (达 numWanted 结束)
//
// 【复杂度分析】
// 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为元素数量。
// ============================================================================
// clang-format on

class Solution {
    public int largestValsFromLabels(int[] values, int[] labels, int numWanted, int useLimit) {
        int n = values.length;
        int[][] pairs = new int[n][2];
        for (int i = 0; i < n; ++i) {
            pairs[i] = new int[] {values[i], labels[i]};
        }
        // 将价值与标签打包后按价值降序排序
        Arrays.sort(pairs, (a, b) -> b[0] - a[0]);
        Map<Integer, Integer> cnt = new HashMap<>();
        int ans = 0, num = 0;
        // 贪心选取价值最大的可用项，直到数量达到 numWanted
        for (int i = 0; i < n && num < numWanted; ++i) {
            int v = pairs[i][0], l = pairs[i][1];
            // 通过哈希表限制同一标签最多被选择 useLimit 次
            if (cnt.getOrDefault(l, 0) < useLimit) {
                cnt.merge(l, 1, Integer::sum);
                num += 1;
                ans += v;
            }
        }
        return ans;
    }
}