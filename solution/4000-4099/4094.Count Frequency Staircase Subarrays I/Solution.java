// clang-format off
// ============================================================================
// 4094. 统计频次阶梯子数组的数目 I - 方法一：枚举左端点
// 【算法思路】
// 枚举子数组左端点 i，向右扩展右端点 j，用哈希表 orders 记录每个值首次出现的次序（1, 2, ...），用 cnt 记录当前频次，用 ok 记录频次恰好等于其次序的值的个数。
// 若某个值的频次超过其次序，则继续右扩不可能再合法，直接 break；若频次恰好等于次序则 ok 加一，当 ok 等于当前不同值个数时说明频次序列恰好为 1..k，答案加一。
// 【图示推演】
// 以 nums = [5, 8, 8, 2] 左端点 i = 0 为例：
// j=0(5): order=1, cnt=1 == 1 -> ok=1 == 不同值数1 -> ans++
// j=1(8): order=2, cnt=1 < 2  -> ok=1 != 2
// j=2(8): order=2, cnt=2 == 2 -> ok=2 == 不同值数2 -> ans++
// j=3(2): order=3, cnt=1 < 3  -> ok=2 != 3
// 【复杂度分析】
// 时间复杂度：O(n^2)，枚举左端点并向右扩展。
// 空间复杂度：O(n)，用于存储每个左端点对应的哈希表。
// ============================================================================
// clang-format on

class Solution {
    public int countStaircase(int[] nums) {
        int n = nums.length;
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            var orders = new HashMap<Integer, Integer>();
            var cnt = new HashMap<Integer, Integer>();
            int ok = 0;
            for (int j = i; j < n; ++j) {
                int x = nums[j];
                // 为首次出现的数字分配 1-based 次序
                orders.putIfAbsent(x, orders.size() + 1);
                int count = cnt.merge(x, 1, Integer::sum);
                int order = orders.get(x);
                // 当前频次超过自身次序，后续扩展必不合法直接跳出
                if (count > order) {
                    break;
                }
                // 当前值刚达标且所有不同值都达标时累加答案
                if (count == order && ++ok == cnt.size()) {
                    ++ans;
                }
            }
        }
        return ans;
    }
}