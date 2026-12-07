// clang-format off
// ============================================================================
// 3488. 距离最小相等元素查询 - 方法一：环形数组 + 哈希表
// 【题目描述】
// 给你一个 环形 数组 nums 和一个数组 queries 。
//
// 对于每个查询 i ，你需要找到以下内容：
//
// - 数组 nums 中下标 queries[i] 处的元素与 任意 其他下标 j（满足 nums[j] == nums[queries[i]]）之间的 最小 距离。如果不存在这样的下标 j，则该查询的结果为 -1 。
//
// 返回一个数组 answer，其大小与 queries 相同，其中 answer[i] 表示查询i的结果。
//
// 示例 1：
//
// 输入： nums = [1,3,1,4,1,3,2], queries = [0,3,5]
//
// 输出： [2,-1,3]
//
// 解释：
//
// - 查询 0：下标 queries[0] = 0 处的元素为 nums[0] = 1 。最近的相同值下标为 2，距离为 2。
//
// - 查询 1：下标 queries[1] = 3 处的元素为 nums[3] = 4 。不存在其他包含值 4 的下标，因此结果为 -1。
//
// - 查询 2：下标 queries[2] = 5 处的元素为 nums[5] = 3 。最近的相同值下标为 1，距离为 3（沿着循环路径：5 -> 6 -> 0 -> 1）。
//
// 示例 2：
//
// 输入： nums = [1,2,3,4], queries = [0,1,2,3]
//
// 输出： [-1,-1,-1,-1]
//
// 解释：
//
// 数组 nums 中的每个值都是唯一的，因此没有下标与查询的元素值相同。所有查询的结果均为 -1。
//
// 提示：
//
// - 1 <= queries.length <= nums.length <= 10^5
//
// - 1 <= nums[i] <= 10^6
//
// - 0 <= queries[i] < nums.length
//
// 【算法思路】
// 为了处理环形数组首尾相连的距离，将原数组逻辑上复制一份拼成长度为 m = 2n 的线性数组（通过 i % n 取值），并用 d[i] 记录位置 i 到最近相等元素的距离（初始化为 m）。
// 从左到右扫描一遍，用哈希表 left 记录每个值上一次出现的下标，更新 d[i] = min(d[i], i - left[x])；再从右到左扫描一遍，用哈希表 right 记录下一次出现的下标，更新 d[i] = min(d[i], right[x] - i)。
// 将两份拷贝的结果合并到前 n 位：d[i] = min(d[i], d[i + n])。回答查询时，若 d[query] >= n 说明该值在原数组中仅出现一次（最近相等元素是复制后的自己），返回 -1，否则返回 d[query]。
// 【图示推演】
// 以 nums = [1, 3, 1, 4, 1, 3, 2] (n=7), queries = [0, 3, 5] 为例：
//   展开为 2n=14：[1, 3, 1, 4, 1, 3, 2 | 1, 3, 1, 4, 1, 3, 2]
//   下标 5 (值 3)：左侧最近在下标 1 (距离 4)，右侧最近在下标 8 (距离 3) -> d[5] = 3
//   下标 3 (值 4)：最近同值在下标 10 (距离 7 >= n) -> 仅出现一次 -> 返回 -1
//   下标 0 (值 1)：右侧最近在下标 2 (距离 2) -> d[0] = 2
//   最终输出 [2, -1, 3]。
// 【复杂度分析】
// 时间复杂度：O(n + q)，其中 n 为数组长度，q 为查询次数，两次线性扫描预处理后每次查询 O(1)。
// 空间复杂度：O(n)，用于存储长度为 2n 的距离数组 d 以及哈希表 left、right。
// ============================================================================
// clang-format on

class Solution {
    public List<Integer> solveQueries(int[] nums, int[] queries) {
        int n = nums.length;
        int m = n * 2;
        int[] d = new int[m];
        Arrays.fill(d, m);

        Map<Integer, Integer> left = new HashMap<>();
        // 展开为 2n 长度后正向扫描，计算每个位置与左侧最近相同值的距离
        for (int i = 0; i < m; i++) {
            int x = nums[i % n];
            if (left.containsKey(x)) {
                d[i] = Math.min(d[i], i - left.get(x));
            }
            left.put(x, i);
        }

        Map<Integer, Integer> right = new HashMap<>();
        // 反向扫描，计算每个位置与右侧最近相同值的距离
        for (int i = m - 1; i >= 0; i--) {
            int x = nums[i % n];
            if (right.containsKey(x)) {
                d[i] = Math.min(d[i], right.get(x) - i);
            }
            right.put(x, i);
        }

        for (int i = 0; i < n; i++) {
            // 取两份拷贝中的较小距离，若 >= n 说明仅自身出现返回 -1
            d[i] = Math.min(d[i], d[i + n]);
        }

        List<Integer> ans = new ArrayList<>();
        for (int query : queries) {
            ans.add(d[query] >= n ? -1 : d[query]);
        }
        return ans;
    }
}
