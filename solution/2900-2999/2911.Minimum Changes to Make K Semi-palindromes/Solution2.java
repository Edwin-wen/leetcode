// clang-format off
// ============================================================================
// 2911. 得到 K 个半回文串的最少修改次数 - 方法二：记忆化代价 + 空间优化动态规划
//
// 【算法思路】
// 先用筛法预处理 1..n 每个长度的所有真因数列表 factorLists，避免每次重复试除；子串 s[l..r] 变为半回文串的代价通过 getCost 按需计算并记忆化到 cost[l][r] 中。
// 划分 DP 使用一维滚动数组 dp[i] 表示前 i + 1 个字符切分为当前段数的最小代价：外层按段数 subs 从 2 递增到 k，内层将右端点 i 从右向左倒序更新，并利用每段长度至少为 2 的上下界剪枝。
//
// 【图示推演】
// 以 s = 「abcac」, k = 2, n = 5 为例：
//   subs = 1（初始化 1 段，i 范围 [1, 3]）：
//     dp[1] = getCost(0, 1) = 1 (「ab」)
//     dp[2] = getCost(0, 2) = 1 (「abc」)
//   subs = 2（倒序更新右端点 i = 4）：
//     prev = 1: dp[1] + getCost(2, 4) = 1 + 0 = 1 (「cac」)
//     prev = 2: dp[2] + getCost(3, 4) = 1 + 1 = 2 (「ac」)
//   最终返回 dp[4] = 1
//
// 【复杂度分析】
// 时间复杂度：O(n^3 * d(n) + n^2 * k)，按需记忆化与区间上下界剪枝显著减少了常数开销。
// 空间复杂度：O(n^2)，主要来自记忆化数组 cost，划分 DP 本身已优化至 O(n)。
// ============================================================================
// clang-format on

class Solution {
    static int inf = 200;
    List<Integer>[] factorLists;
    int n;
    int k;
    char[] ch;
    Integer[][] cost;
    public int minimumChanges(String s, int k) {
        this.k = k;
        n = s.length();
        ch = s.toCharArray();

        factorLists = getFactorLists(n);
        cost = new Integer[n + 1][n + 1];
        return calcDP();
    }
    static List<Integer>[] getFactorLists(int n) {
        List<Integer>[] l = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) {
            l[i] = new ArrayList<>();
            l[i].add(1);
        }
        for (int factor = 2; factor < n; factor++) {
            for (int num = factor + factor; num <= n; num += factor) {
                // 用类似埃氏筛的方式预处理每个长度的所有真因数
                l[num].add(factor);
            }
        }
        return l;
    }
    int calcDP() {
        int[] dp = new int[n];
        for (int i = n - k * 2 + 1; i >= 1; i--) {
            dp[i] = getCost(0, i);
        }
        int bound = 0;
        for (int subs = 2; subs <= k; subs++) {
            bound = subs * 2;
            // 倒序枚举当前段右端点 i，避免覆盖上一层的滚动 DP 状态
            for (int i = n - 1 - k * 2 + subs * 2; i >= bound - 1; i--) {
                dp[i] = inf;
                for (int prev = bound - 3; prev < i - 1; prev++) {
                    // 枚举上一段右端点 prev，累加按需记忆化的子串修改代价
                    dp[i] = Math.min(dp[i], dp[prev] + getCost(prev + 1, i));
                }
            }
        }
        return dp[n - 1];
    }
    int getCost(int l, int r) {
        if (l >= r) {
            return inf;
        }
        if (cost[l][r] != null) {
            return cost[l][r];
        }
        cost[l][r] = inf;
        for (int factor : factorLists[r - l + 1]) {
            // 枚举子串长度的所有真因数，取最小的按步长分组修改次数
            cost[l][r] = Math.min(cost[l][r], getStepwiseCost(l, r, factor));
        }
        return cost[l][r];
    }
    int getStepwiseCost(int l, int r, int stepsize) {
        if (l >= r) {
            return 0;
        }
        int left = 0;
        int right = 0;
        int count = 0;
        for (int i = 0; i < stepsize; i++) {
            left = l + i;
            right = r - stepsize + 1 + i;
            // 双指针按步长 stepsize 向中间靠拢，统计不匹配字符对数
            while (left + stepsize <= right) {
                if (ch[left] != ch[right]) {
                    count++;
                }
                left += stepsize;
                right -= stepsize;
            }
        }
        return count;
    }
}