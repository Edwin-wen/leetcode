// clang-format off
// ============================================================================
// 2469. 温度转换 - 方法一：模拟
// 【算法思路】
// 根据题目给定的线性换算公式，直接计算开氏度 kelvin = celsius + 273.15 与华氏度 fahrenheit = celsius * 1.8 + 32。
// 将两个结果按顺序封装为长度为 2 的数组返回即可。
// 【图示推演】
// 示例: celsius = 36.50
//   开氏度 = 36.50 + 273.15 = 309.65
//   华氏度 = 36.50 * 1.80 + 32.00 = 97.70
// 返回 [309.65, 97.70]。
// 【复杂度分析】
// 时间复杂度：O(1)，仅执行常数次浮点运算。
// 空间复杂度：O(1)，仅返回长度为 2 的结果数组。
// ============================================================================
// clang-format on

/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
double* convertTemperature(double celsius, int* returnSize) {
    double* ans = malloc(sizeof(double) * 2);
    // 按公式计算开氏度：摄氏度 + 273.15
    ans[0] = celsius + 273.15;
    // 按公式计算华氏度：摄氏度 * 1.8 + 32
    ans[1] = celsius * 1.8 + 32;
    *returnSize = 2;
    return ans;
}