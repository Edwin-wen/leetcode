// clang-format off
// ============================================================================
// 1774. 最接近目标价格的甜点成本 - 方法一：枚举子集和 + 排序 + 二分查找
//
// 【题目描述】
// 你打算做甜点，现在需要购买配料。目前共有 n 种冰激凌基料和 m 种配料可供选购。而制作甜点需要遵循以下几条规则：
//
// - 必须选择 一种 冰激凌基料。
//
// - 可以添加 一种或多种 配料，也可以不添加任何配料。
//
// - 每种类型的配料 最多两份 。
//
// 给你以下三个输入：
//
// - baseCosts ，一个长度为 n 的整数数组，其中每个 baseCosts[i] 表示第 i 种冰激凌基料的价格。
//
// - toppingCosts，一个长度为 m 的整数数组，其中每个 toppingCosts[i] 表示 一份 第 i 种冰激凌配料的价格。
//
// - target ，一个整数，表示你制作甜点的目标价格。
//
// 你希望自己做的甜点总成本尽可能接近目标价格 target 。
//
// 返回最接近 target 的甜点成本。如果有多种方案，返回 成本相对较低 的一种。
//
// 示例 1：
//
// 输入：baseCosts = [1,7], toppingCosts = [3,4], target = 10
// 输出：10
// 解释：考虑下面的方案组合（所有下标均从 0 开始）：
// - 选择 1 号基料：成本 7
// - 选择 1 份 0 号配料：成本 1 x 3 = 3
// - 选择 0 份 1 号配料：成本 0 x 4 = 0
// 总成本：7 + 3 + 0 = 10 。
//
// 示例 2：
//
// 输入：baseCosts = [2,3], toppingCosts = [4,5,100], target = 18
// 输出：17
// 解释：考虑下面的方案组合（所有下标均从 0 开始）：
// - 选择 1 号基料：成本 3
// - 选择 1 份 0 号配料：成本 1 x 4 = 4
// - 选择 2 份 1 号配料：成本 2 x 5 = 10
// - 选择 0 份 2 号配料：成本 0 x 100 = 0
// 总成本：3 + 4 + 10 + 0 = 17 。不存在总成本为 18 的甜点制作方案。
//
// 示例 3：
//
// 输入：baseCosts = [3,10], toppingCosts = [2,5], target = 9
// 输出：8
// 解释：可以制作总成本为 8 和 10 的甜点。返回 8 ，因为这是成本更低的方案。
//
// 示例 4：
//
// 输入：baseCosts = [10], toppingCosts = [1], target = 1
// 输出：10
// 解释：注意，你可以选择不添加任何配料，但你必须选择一种基料。
//
// 提示：
//
// - n == baseCosts.length
//
// - m == toppingCosts.length
//
// - 1
//
// - 1
//
// - 1
//
// 【算法思路】
// 每种配料最多选 2 份，等价于有两份完全相同的配料数组，每份各自选 0 或 1 份。
// 先通过 DFS 枚举单份配料数组的所有子集和存入 arr 并排序（共 2^m 个）。
// 再枚举基料价格 x 与第一份配料子集和 y，在有序 arr 中二分查找最接近 target - x - y 的第二份配料和，检查相邻两个候选并按「差值更小、同差值成本更低」更新答案。
//
// 【图示推演】
// 以 baseCosts = [1, 7], toppingCosts = [3, 4], target = 10 为例：
//   单份配料子集和排序：arr = [0, 3, 4, 7]
//   枚举 x=7, y=0 -> 目标差值 10-7-0=3 -> 二分命中 arr[1]=3 -> 总成本 7+0+3=10, 差值 0
//   全局最优成本为 10
//
// 【复杂度分析】
// 时间复杂度：O(n * 2^m * m)，其中 n 为基料数，m 为配料种数。
// 空间复杂度：O(2^m)，用于存储单份配料的所有子集和。
// ============================================================================
// clang-format on

class Solution {
    private List<Integer> arr = new ArrayList<>();
    private int[] ts;
    private int inf = 1 << 30;

    public int closestCost(int[] baseCosts, int[] toppingCosts, int target) {
        ts = toppingCosts;
        dfs(0, 0);
        Collections.sort(arr);
        int d = inf, ans = inf;

        for (int x : baseCosts) {
            for (int y : arr) {
                // 在有序 arr 中二分查找首个 >= target - x - y 的位置
                int i = search(target - x - y);
                for (int j : new int[] {i, i - 1}) {
                    if (j >= 0 && j < arr.size()) {
                        int t = Math.abs(x + y + arr.get(j) - target);
                        // 比较候选总成本与 target 的绝对差，同差值保留更小成本
                        if (d > t || (d == t && ans > x + y + arr.get(j))) {
                            d = t;
                            ans = x + y + arr.get(j);
                        }
                    }
                }
            }
        }
        return ans;
    }

    private int search(int x) {
        int left = 0, right = arr.size();
        while (left < right) {
            int mid = (left + right) >> 1;
            if (arr.get(mid) >= x) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }

    private void dfs(int i, int t) {
        if (i >= ts.length) {
            arr.add(t);
            return;
        }
        // DFS 枚举单份配料的所有 0/1 组合和
        dfs(i + 1, t);
        dfs(i + 1, t + ts[i]);
    }
}