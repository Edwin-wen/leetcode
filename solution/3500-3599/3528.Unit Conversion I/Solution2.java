// clang-format off
// ============================================================================
// 3528. 单位转换 I - 方法二：显式栈
// 【题目描述】
// 有 n 种单位，编号从 0 到 n - 1。给你一个二维整数数组 conversions，长度为 n - 1，其中 conversions[i] = [sourceUnit_i, targetUnit_i, conversionFactor_i] ，表示一个 sourceUnit_i 类型的单位等于 conversionFactor_i 个 targetUnit_i 类型的单位。
//
// 请你返回一个长度为 n 的数组 baseUnitConversion，其中 baseUnitConversion[i] 表示 一个 0 类型单位等于多少个 i 类型单位。由于结果可能很大，请返回每个 baseUnitConversion[i] 对 10^9 + 7 取模后的值。
//
// 示例 1：
//
// 输入： conversions = [[0,1,2],[1,2,3]]
//
// 输出： [1,2,6]
//
// 解释：
//
// - 使用 conversions[0]：将一个 0 类型单位转换为 2 个 1 类型单位。
//
// - 使用 conversions[0] 和 conversions[1] 将一个 0 类型单位转换为 6 个 2 类型单位。
//
// [图示见题面]
//
// 示例 2：
//
// 输入： conversions = [[0,1,2],[0,2,3],[1,3,4],[1,4,5],[2,5,2],[4,6,3],[5,7,4]]
//
// 输出： [1,2,3,8,10,6,30,24]
//
// 解释：
//
// - 使用 conversions[0] 将一个 0 类型单位转换为 2 个 1 类型单位。
//
// - 使用 conversions[1] 将一个 0 类型单位转换为 3 个 2 类型单位。
//
// - 使用 conversions[0] 和 conversions[2] 将一个 0 类型单位转换为 8 个 3 类型单位。
//
// - 使用 conversions[0] 和 conversions[3] 将一个 0 类型单位转换为 10 个 4 类型单位。
//
// - 使用 conversions[1] 和 conversions[4] 将一个 0 类型单位转换为 6 个 5 类型单位。
//
// - 使用 conversions[0]、conversions[3] 和 conversions[5] 将一个 0 类型单位转换为 30 个 6 类型单位。
//
// - 使用 conversions[1]、conversions[4] 和 conversions[6] 将一个 0 类型单位转换为 24 个 7 类型单位。
//
// 提示：
//
// - 2 <= n <= 10^5
//
// - conversions.length == n - 1
//
// - 0 <= sourceUnit_i, targetUnit_i < n
//
// - 1 <= conversionFactor_i <= 10^9
//
// - 保证单位 0 可以通过 唯一 的转换路径（不需要反向转换）转换为任何其他单位。
//
// 【算法思路】
// 转换关系构成以 0 为根的有向树，当树退化为链时递归 DFS 深度可达 n = 10^5，可能触发栈溢出。
// 改用显式栈迭代遍历，栈中保存二元组 (单位 s, 累计因子 mul)，初始压入 (0, 1)。
// 每次弹出栈顶 (s, mul)，写入 ans[s] = mul，再将 s 的所有后继 (t, (mul * w) % (10^9 + 7)) 压栈直至栈空。
// 【图示推演】
// 以 conversions = [[0, 1, 2], [1, 2, 3]] 为例：
// 1. 初始栈：[(0, 1)]
// 2. 弹出 (0, 1)：ans[0]=1，压入 (1, 2) -> 栈 [(1, 2)]
// 3. 弹出 (1, 2)：ans[1]=2，压入 (2, 6) -> 栈 [(2, 6)]
// 4. 弹出 (2, 6)：ans[2]=6，栈空结束 -> 返回 [1, 2, 6]
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点入栈、出栈各一次。
// 空间复杂度：O(n)，邻接表与显式栈占用 O(n) 空间。
// ============================================================================
// clang-format on

class Solution {
    public int[] baseUnitConversions(int[][] conversions) {
        final int mod = (int) 1e9 + 7;
        int n = conversions.length + 1;
        List<int[]>[] g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (var e : conversions) {
            g[e[0]].add(new int[] {e[1], e[2]});
        }
        int[] ans = new int[n];
        // 使用显式栈迭代遍历，防止深链递归溢出
        Deque<long[]> stk = new ArrayDeque<>();
        stk.push(new long[] {0, 1});
        while (!stk.isEmpty()) {
            long[] cur = stk.pop();
            int s = (int) cur[0];
            long mul = cur[1];
            // 写入弹出节点的基准转换结果
            ans[s] = (int) mul;
            for (var e : g[s]) {
                // 将后继单位及取模后的累计因子压栈
                stk.push(new long[] {e[0], mul * e[1] % mod});
            }
        }
        return ans;
    }
}
