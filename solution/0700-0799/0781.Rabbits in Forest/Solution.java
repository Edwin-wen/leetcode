// clang-format off
// ============================================================================
// 781. 森林中的兔子 - 方法一：贪心 + 哈希表
//
// 【算法思路】
// 若某只兔子回答 x，说明森林中与它同色的兔子共有 group = x + 1 只。回答不同数字的兔子一定属于不同颜色；回答相同数字 x 的兔子可以尽量归为同一颜色，但每种颜色最多容纳 x + 1 只。
// 为了使森林中的兔子总数最少，对于回答 x 的 v 只兔子，应尽量填满每个大小为 group = x + 1 的分组，所需颜色组数为 ceil(v / group) = (v + group - 1) / group。
// 用哈希表统计每种回答 x 的频次 v，对每种回答累加 group_count * group 即可。
//
// 【图示推演】
// 示例：answers = [1, 1, 2]
// 统计频次：{1: 2, 2: 1}
// x=1, v=2: 每组 1+1=2 只 -> ceil(2/2)=1 组 -> 贡献 1 * 2 = 2 只
// x=2, v=1: 每组 2+1=3 只 -> ceil(1/3)=1 组 -> 贡献 1 * 3 = 3 只
// 合计最少兔子数 = 2 + 3 = 5
//
// 【复杂度分析】
// - 时间复杂度：O(n)，其中 n 为 answers 数组长度，遍历统计和遍历哈希表均为线性时间。
// - 空间复杂度：O(n)，哈希表最多存储 n 种不同的回答。
// ============================================================================
// clang-format on

class Solution {
    public int numRabbits(int[] answers) {
        // 使用哈希表记录每种回答 x 的兔子数目
        Map<Integer, Integer> cnt = new HashMap<>();
        for (int x : answers) {
            cnt.merge(x, 1, Integer::sum);
        }
        int ans = 0;
        for (var e : cnt.entrySet()) {
            // 按每色组最多 x + 1 只兔子向上取整计算最少兔子总数
            int group = e.getKey() + 1;
            ans += (e.getValue() + group - 1) / group * group;
        }
        return ans;
    }
}
