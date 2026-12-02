// clang-format off
// ============================================================================
// 2178. 拆分成最多数目的正偶数之和 - 方法一：贪心
//
// 【算法思路】
// 若干正偶数之和必为偶数，因此若 finalSum 为奇数则无解，直接返回空数组。
// 为使拆出的互不相同正偶数个数最多，贪心地从小到大依次选取 2, 4, 6, ... 并从 finalSum 中扣除，直到剩余值小于下一个待选偶数 i；最后将剩余值（必为非负偶数）直接加到最后一个已选偶数上，既保持和为 finalSum 又保证严格大于前一项从而互不相同。
//
// 【图示推演】
// 以 finalSum = 28 为例：
//   i=2 <= 28 -> 选 2, 剩余 26  |  ans = [2]
//   i=4 <= 26 -> 选 4, 剩余 22  |  ans = [2, 4]
//   i=6 <= 22 -> 选 6, 剩余 16  |  ans = [2, 4, 6]
//   i=8 <= 16 -> 选 8, 剩余  8  |  ans = [2, 4, 6, 8]
//   i=10 >  8 -> 停止，余数 8 加到末项 -> ans = [2, 4, 6, 16]
//
// 【复杂度分析】
// - 时间复杂度：O(sqrt(finalSum))，前 k 个正偶数之和为 k(k+1)，故循环次数约为 sqrt(finalSum)。
// - 空间复杂度：O(1)，不计返回数组 ans 时仅使用常数级变量。
// ============================================================================
// clang-format on

class Solution {
    public List<Long> maximumEvenSplit(long finalSum) {
        List<Long> ans = new ArrayList<>();
        // finalSum 为奇数时无法拆分，返回空列表
        if (finalSum % 2 == 1) {
            return ans;
        }
        for (long i = 2; i <= finalSum; i += 2) {
            ans.add(i);
            finalSum -= i;
        }
        // 将剩余值加到列表最后一个偶数上
        ans.add(ans.remove(ans.size() - 1) + finalSum);
        return ans;
    }
}