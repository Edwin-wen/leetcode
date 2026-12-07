// clang-format off
// ============================================================================
// 2861. 最大合金数 - 方法一：二分查找
//
// 【题目描述】
// 假设你是一家合金制造公司的老板，你的公司使用多种金属来制造合金。现在共有 n 种不同类型的金属可以使用，并且你可以使用 k 台机器来制造合金。每台机器都需要特定数量的每种金属来创建合金。
//
// 对于第 i 台机器而言，创建合金需要 composition[i][j] 份 j 类型金属。最初，你拥有 stock[x] 份 x 类型金属，而每购入一份 x 类型金属需要花费 cost[x] 的金钱。
//
// 给你整数 n、k、budget，下标从 1 开始的二维数组 composition，两个下标从 1 开始的数组 stock 和 cost，请你在预算不超过 budget 金钱的前提下，最大化 公司制造合金的数量。
//
// 所有合金都需要由同一台机器制造。
//
// 返回公司可以制造的最大合金数。
//
// 示例 1：
//
// 输入：n = 3, k = 2, budget = 15, composition = [[1,1,1],[1,1,10]], stock = [0,0,0], cost = [1,2,3]
// 输出：2
// 解释：最优的方法是使用第 1 台机器来制造合金。
// 要想制造 2 份合金，我们需要购买：
// - 2 份第 1 类金属。
// - 2 份第 2 类金属。
// - 2 份第 3 类金属。
// 总共需要 2 * 1 + 2 * 2 + 2 * 3 = 12 的金钱，小于等于预算 15 。
// 注意，我们最开始时候没有任何一类金属，所以必须买齐所有需要的金属。
// 可以证明在示例条件下最多可以制造 2 份合金。
//
// 示例 2：
//
// 输入：n = 3, k = 2, budget = 15, composition = [[1,1,1],[1,1,10]], stock = [0,0,100], cost = [1,2,3]
// 输出：5
// 解释：最优的方法是使用第 2 台机器来制造合金。
// 要想制造 5 份合金，我们需要购买：
// - 5 份第 1 类金属。
// - 5 份第 2 类金属。
// - 0 份第 3 类金属。
// 总共需要 5 * 1 + 5 * 2 + 0 * 3 = 15 的金钱，小于等于预算 15 。
// 可以证明在示例条件下最多可以制造 5 份合金。
//
// 示例 3：
//
// 输入：n = 2, k = 3, budget = 10, composition = [[2,1],[1,2],[1,1]], stock = [1,1], cost = [5,5]
// 输出：2
// 解释：最优的方法是使用第 3 台机器来制造合金。
// 要想制造 2 份合金，我们需要购买：
// - 1 份第 1 类金属。
// - 1 份第 2 类金属。
// 总共需要 1 * 5 + 1 * 5 = 10 的金钱，小于等于预算 10 。
// 可以证明在示例条件下最多可以制造 2 份合金。
//
// 提示：
//
// - 1 <= n, k <= 100
//
// - 0 <= budget <= 10^8
//
// - composition.length == k
//
// - composition[i].length == n
//
// - 1 <= composition[i][j] <= 100
//
// - stock.length == cost.length == n
//
// - 0 <= stock[i] <= 10^8
//
// - 1 <= cost[i] <= 100
//
// 【算法思路】
// 所有合金必须由同一台机器制造，且制造数量 target 越大所需花费单调不减，满足二分答案的单调性。
// 判定函数 isValid(target)：枚举每台机器，计算制造 target 份合金所需补购的每种金属费用之和，
// 即 sum(max(0, target * composition[i][j] - stock[j]) * cost[j])，只要存在一台机器总费用 <= budget 即返回 true。
// 在区间 [0, budget + stock[0]] 上二分查找最大的可行 target（Python 版本对每台机器分别二分后取最大值）。
//
// 【图示推演】
// 以 n=3, budget=15, composition=[[1,1,1],[1,1,10]], stock=[0,0,0], cost=[1,2,3] 为例：
//   target=2: 机器 0 费用 = 2*(1+2+3) = 12 <= 15 -> 可行
//   target=3: 机器 0 费用 = 3*(1+2+3) = 18 > 15，机器 1 费用更大 -> 不可行
//   二分收敛到最大可行合金数 2
//
// 【复杂度分析】
// 时间复杂度：O(n * k * log M)，其中 M <= 2 * 10^8 为产量上界。
// 空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
    int n;
    int budget;
    List<List<Integer>> composition;
    List<Integer> stock;
    List<Integer> cost;

    // 判定是否存在某台机器能在预算内制造 target 份合金
    boolean isValid(long target) {
        for (List<Integer> currMachine : composition) {
            long remain = budget;
            for (int j = 0; j < n && remain >= 0; j++) {
                // 计算第 j 种金属需额外购买的份数并扣除费用
                long need = Math.max(0, currMachine.get(j) * target - stock.get(j));
                remain -= need * cost.get(j);
            }
            if (remain >= 0) {
                return true;
            }
        }
        return false;
    }

    public int maxNumberOfAlloys(int n, int k, int budget, List<List<Integer>> composition,
        List<Integer> stock, List<Integer> cost) {
        this.n = n;
        this.budget = budget;
        this.composition = composition;
        this.stock = stock;
        this.cost = cost;
        int l = -1;
        int r = budget / cost.get(0) + stock.get(0);
        while (l < r) {
            // 右边界二分查找最大可制造的合金数量
            int mid = (l + r + 1) >> 1;
            if (isValid(mid)) {
                l = mid;
            } else {
                r = mid - 1;
            }
        }
        return l;
    }
}