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
public:
    int countStaircase(vector<int>& nums) {
        int n = nums.size();
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            unordered_map<int, int> orders, cnt;
            int ok = 0;
            for (int j = i; j < n; ++j) {
                int x = nums[j];
                // 首次遇到 x 时分配其出现次序（从 1 开始）
                if (!orders.contains(x)) {
                    orders[x] = orders.size() + 1;
                }
                int count = ++cnt[x];
                int order = orders[x];
                // 某值频次超过其目标次序，继续右扩均不合法直接终止
                if (count > order) {
                    break;
                }
                // 频次刚达标时递增 ok，所有不同值均达标则计数加一
                if (count == order && ++ok == (int) cnt.size()) {
                    ++ans;
                }
            }
        }
        return ans;
    }
};