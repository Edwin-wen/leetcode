// clang-format off
// ============================================================================
// 3899. 三角形的内角度数 - 方法一：排序 + 数学
// 【算法思路】
// 先将三条边升序排序为 a <= b <= c，若 a + b <= c 则无法构成面积为正的三角形，直接返回空数组。
// 否则由大边对大角可知对应内角满足 A <= B <= C，利用余弦定理结合反余弦函数求出角度制的 A 与 B，再由内角和得 C = 180 - A - B 返回即可。
// 【图示推演】
// 以 sides = [3, 4, 5] 为例（排序后 a=3, b=4, c=5）：
//   判定 3 + 4 > 5，可构成三角形
//   cos A = (16+25-9)/(2*4*5) = 0.8 -> A ≈ 36.86990°
//   cos B = (9+25-16)/(2*3*5) = 0.6 -> B ≈ 53.13010°；C = 180 - A - B = 90.00000°
// 【复杂度分析】
// 时间复杂度：O(1)，空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
    public double[] internalAngles(int[] sides) {
        Arrays.sort(sides);
        int a = sides[0], b = sides[1], c = sides[2];
        // 不满足三角形两边之和大于第三边则直接返回空数组
        if (a + b <= c) {
            return new double[0];
        }
        // 由余弦定理求对角 A、B 并转为角度制，C 由内角和补出
        double A = Math.toDegrees(Math.acos((b * b + c * c - a * a) / (2.0 * b * c)));
        double B = Math.toDegrees(Math.acos((a * a + c * c - b * b) / (2.0 * a * c)));
        double C = 180.0 - A - B;
        return new double[] {A, B, C};
    }
}