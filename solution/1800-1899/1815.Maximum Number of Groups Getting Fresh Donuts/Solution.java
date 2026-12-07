// clang-format off
// ============================================================================
// 1815. 得到新鲜甜甜圈的最多组数 - 方法一：贪心 + 状态压缩 + 记忆化搜索
//
// 【题目描述】
// 有一个甜甜圈商店，每批次都烤 batchSize 个甜甜圈。这个店铺有个规则，就是在烤一批新的甜甜圈时，之前 所有 甜甜圈都必须已经全部销售完毕。给你一个整数 batchSize 和一个整数数组 groups ，数组中的每个整数都代表一批前来购买甜甜圈的顾客，其中 groups[i] 表示这一批顾客的人数。每一位顾客都恰好只要一个甜甜圈。
//
// 当有一批顾客来到商店时，他们所有人都必须在下一批顾客来之前购买完甜甜圈。如果一批顾客中第一位顾客得到的甜甜圈不是上一组剩下的，那么这一组人都会很开心。
//
// 你可以随意安排每批顾客到来的顺序。请你返回在此前提下，最多 有多少组人会感到开心。
//
// 示例 1：
//
// 输入：batchSize = 3, groups = [1,2,3,4,5,6]
// 输出：4
// 解释：你可以将这些批次的顾客顺序安排为 [6,2,4,5,1,3] 。那么第 1，2，4，6 组都会感到开心。
//
// 示例 2：
//
// 输入：batchSize = 4, groups = [1,3,2,5,2,2,1,6]
// 输出：4
//
// 提示：
//
// - 1
//
// - 1
//
// - 1
//
// 【算法思路】
// 人数为 batchSize 倍数的组不影响后续余数，可贪心优先安排并直接计入初始答案。
// 其余组按人数模 batchSize 的余数分类（范围 1 ~ batchSize-1，最多 8 种余数），每种余数最多 30 组，
// 可用 5 个二进制位记录一种余数的剩余组数，将所有余数计数压缩进单个 64 位整数 state。
// 记忆化搜索 dfs(state, mod) 返回当前剩余状态 state、前缀余数 mod 时还能让多少组开心：
// 枚举剩余数量非零的余数 i 安排在当前位置，若 mod == 0 则当前组开心加 1，递归求解并取最大。
//
// 【图示推演】
// 示例: batchSize = 3, groups = [1, 2, 3, 4, 5, 6]
//   余 0 的组: [3, 6] -> 初始 ans = 2
//   非零余数: 1(2组), 2(2组) -> 压缩进 state
//   dfs 安排顺序 2, 1 (和为3, +1), 2, 1 (和为3, +1) -> 额外开心 2 组
// 总计 2 + 2 = 4。
//
// 【复杂度分析】
// 时间复杂度：O(batchSize * prod(cnt_i + 1))，状态数为各余数计数的乘积。
// 空间复杂度：O(prod(cnt_i + 1))，记忆化哈希表存储已访问状态。
// ============================================================================
// clang-format on

class Solution {
    private Map<Long, Integer> f = new HashMap<>();
    private int size;

    public int maxHappyGroups(int batchSize, int[] groups) {
        size = batchSize;
        int ans = 0;
        long state = 0;
        for (int g : groups) {
            int i = g % size;
            if (i == 0) {
                ++ans;
            } else {
                // 每种余数占 5 个二进制位，累加对应余数的剩余组数
                state += 1l << (i * 5);
            }
        }
        ans += dfs(state, 0);
        return ans;
    }

    private int dfs(long state, int mod) {
        if (f.containsKey(state)) {
            return f.get(state);
        }
        int res = 0;
        for (int i = 1; i < size; ++i) {
            // 检查余数 i 是否还有剩余组，有则尝试安排
            if ((state >> (i * 5) & 31) != 0) {
                int t = dfs(state - (1l << (i * 5)), (mod + i) % size);
                // 当前前缀余数为 0 时得分加 1，取所有选择的最大值
                res = Math.max(res, t + (mod == 0 ? 1 : 0));
            }
        }
        f.put(state, res);
        return res;
    }
}