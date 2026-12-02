// clang-format off
// ============================================================================
// 1464. 数组中两元素的最大乘积 - 方法三：一次遍历
// 【算法思路】
// 因为元素均为正整数，最大乘积一定由数组中的最大值和次大值产生，无需整体排序。
// 一次线性扫描维护当前最大值与次大值，遍历结束后返回 (max - 1) * (submax - 1)。
// 【图示推演】
// nums = [3, 4, 5, 2], 初始 max=0, submax=0
// 读 3: max=3, submax=0 | 读 4: max=4, submax=3
// 读 5: max=5, submax=4 | 读 2: 不变
// 返回 (5 - 1) * (4 - 1) = 12
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(1)，其中 n 为数组长度。
// ============================================================================
// clang-format on

int maxProduct(int* nums, int numsSize) {
    int max = 0;
    int submax = 0;
    for (int i = 0; i < numsSize; i++) {
        int num = nums[i];
        if (num > max) {
            // 遇到更大元素时，原最大值降为次大值并更新最大值
            submax = max;
            max = num;
        } else if (num > submax) {
            // 仅大于次大值时直接更新次大值
            submax = num;
        }
    }
    return (max - 1) * (submax - 1);
}