// clang-format off
// ============================================================================
// 1672. 最富有客户的资产总量 - 方法一：求和
//
// 【算法思路】
// 二维网格 accounts 的每一行对应一位客户在所有银行的资产。
// 遍历每一行并累加该行所有元素得到当前客户的资产总量，维护并更新全局最大值即可。
//
// 【图示推演】
// 示例：accounts = [[1, 5], [7, 3], [3, 5]]
//   客户 0：1 + 5 = 6 -> ans = 6
//   客户 1：7 + 3 = 10 -> ans = 10
//   客户 2：3 + 5 = 8 -> ans = 10，返回 10
//
// 【复杂度分析】
// 时间复杂度：O(m * n)，遍历网格中所有元素一次。
// 空间复杂度：O(1)，仅使用常数个累加变量。
// ============================================================================
// clang-format on

#define max(a, b) (((a) > (b)) ? (a) : (b))

int maximumWealth(int** accounts, int accountsSize, int* accountsColSize) {
    int ans = INT_MIN;
    for (int i = 0; i < accountsSize; i++) {
        int sum = 0;
        for (int j = 0; j < accountsColSize[i]; j++) {
            // 累加当前客户在各银行的资产总和
            sum += accounts[i][j];
        }
        // 更新所有客户中的最大资产总量
        ans = max(ans, sum);
    }
    return ans;
}