// clang-format off
// ============================================================================
// 303. 区域和检索 - 数组不可变 - 方法一：一维前缀和
//
// 【题目描述】
// 给定一个整数数组 nums，处理以下类型的多个查询:
//
// - 计算索引 left 和 right （包含 left 和 right）之间的 nums 元素的 和 ，其中 left <= right
//
// 实现 NumArray 类：
//
// - NumArray(int[] nums) 使用数组 nums 初始化对象
//
// - int sumRange(int left, int right) 返回数组 nums 中索引 left 和 right 之间的元素的 总和 ，包含 left 和 right 两点（也就是 nums[left] + nums[left + 1] + ... + nums[right] )
//
// 示例 1：
//
// 输入：
// ["NumArray", "sumRange", "sumRange", "sumRange"]
// [[[-2, 0, 3, -5, 2, -1]], [0, 2], [2, 5], [0, 5]]
// 输出：
// [null, 1, -1, -3]
//
// 解释：
// NumArray numArray = new NumArray([-2, 0, 3, -5, 2, -1]);
// numArray.sumRange(0, 2); // return 1 ((-2) + 0 + 3)
// numArray.sumRange(2, 5); // return -1 (3 + (-5) + 2 + (-1))
// numArray.sumRange(0, 5); // return -3 ((-2) + 0 + 3 + (-5) + 2 + (-1))
//
// 提示：
//
// - 1 <= nums.length <= 10^4
//
// - -10^5 <= nums[i] <= 10^5
//
// - 0 <= left <= right < nums.length
//
// - 最多调用 10^4 次 sumRange 方法
//
// 【算法思路】
// 数组元素不可变且存在多次区间求和查询。若每次查询现场遍历累加需要 O(n) 时间，预处理前缀和可将单次查询降至 O(1)。
// 构造长度为 n + 1 的前缀和数组 s，其中 s[0] = 0，s[i + 1] = s[i] + nums[i] 表示前 i + 1 个元素之和。
// 查询闭区间 [left, right] 的元素和时，只需用前 right + 1 个元素之和减去前 left 个元素之和，即 s[right + 1] - s[left]。
//
// 【图示推演】
// 示例：nums = [-2, 0, 3, -5, 2, -1]
// 前缀和 s = [0, -2, -2, 1, -4, -2, -3]
// sumRange(0, 2) = s[3] - s[0] = 1 - 0 = 1
// sumRange(2, 5) = s[6] - s[2] = -3 - (-2) = -1
//
// 【复杂度分析】
// - 时间复杂度：初始化 O(n)，单次 sumRange 查询 O(1)。
// - 空间复杂度：O(n)，前缀和数组占用线性空间。
// ============================================================================
// clang-format on

typedef struct {
    int* s;
} NumArray;

NumArray* numArrayCreate(int* nums, int n) {
    // 分配长度为 n + 1 的前缀和数组，s[0] = 0 便于统一边界
    int* s = malloc(sizeof(int) * (n + 1));
    s[0] = 0;
    for (int i = 0; i < n; i++) {
        // 递推计算前 i + 1 项的前缀和
        s[i + 1] = s[i] + nums[i];
    }
    NumArray* obj = malloc(sizeof(NumArray));
    obj->s = s;
    return obj;
}

int numArraySumRange(NumArray* obj, int left, int right) {
    // 利用前缀和差分 O(1) 计算闭区间 [left, right] 之和
    return obj->s[right + 1] - obj->s[left];
}

void numArrayFree(NumArray* obj) {
    free(obj->s);
    free(obj);
}

/**
 * Your NumArray struct will be instantiated and called as such:
 * NumArray* obj = numArrayCreate(nums, numsSize);
 * int param_1 = numArraySumRange(obj, left, right);

 * numArrayFree(obj);
*/