// clang-format off
// ============================================================================
// 1431. 拥有最多糖果的孩子 - 方法一：一次遍历求最大值
// 【算法思路】
// 先遍历数组求出当前所有孩子拥有的最大糖果数 mx。
// 再遍历每个孩子，判断 candies[i] + extraCandies >= mx 是否成立，即可得到结果数组。
// 【图示推演】
// candies = [2, 3, 5, 1, 3], extraCandies = 3
// 第 1 步求最大值：mx = max(2, 3, 5, 1, 3) = 5
// 第 2 步逐个判断：
//   2+3=5>=5(true), 3+3=6>=5(true), 5+3=8>=5(true), 1+3=4<5(false), 3+3=6>=5(true)
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(1)（不计返回值空间），其中 n 为孩子数量。
// ============================================================================
// clang-format on

class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int mx = 0;
        for (int candy : candies) {
            // 遍历求出最大糖果数 mx
            mx = Math.max(mx, candy);
        }
        List<Boolean> res = new ArrayList<>();
        for (int candy : candies) {
            // 判断加上额外糖果后是否不小于 mx 并加入结果列表
            res.add(candy + extraCandies >= mx);
        }
        return res;
    }
}