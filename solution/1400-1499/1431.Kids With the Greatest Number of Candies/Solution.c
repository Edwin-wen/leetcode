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

#define max(a, b) (((a) > (b)) ? (a) : (b))
/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
bool* kidsWithCandies(int* candies, int candiesSize, int extraCandies, int* returnSize) {
    int mx = 0;
    for (int i = 0; i < candiesSize; i++) {
        // 更新当前所有孩子中的最大糖果数 mx
        mx = max(mx, candies[i]);
    }
    // 动态分配结果布尔数组
    bool* ans = malloc(candiesSize * sizeof(bool));
    for (int i = 0; i < candiesSize; i++) {
        // 判断第 i 个孩子加上额外糖果后是否不小于最大值 mx
        ans[i] = candies[i] + extraCandies >= mx;
    }
    *returnSize = candiesSize;
    return ans;
}