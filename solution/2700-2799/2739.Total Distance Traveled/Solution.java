// clang-format off
// ============================================================================
// 2739. 总行驶距离 - 方法一：模拟
//
// 【算法思路】
// 油箱容量较小（<= 100），可以直接逐升模拟卡车耗油行驶过程。
// 每次消耗主油箱 1 升油，里程增加 10 km，已耗油计数 cur 加一；每当 cur 是 5 的倍数且副油箱仍有油时，立即从副油箱转移 1 升到主油箱，直至主油箱耗尽。
//
// 【图示推演】
// 以 mainTank = 5, additionalTank = 10 为例：
//   消耗第 1..4 升: ans = 40, main = 1
//   消耗第 5 升: ans = 50, main = 0; cur=5 是5的倍数且副箱>0 -> main+1=1, add=9
//   消耗第 6 升: ans = 60, main = 0 -> 循环结束，返回 60
//
// 【复杂度分析】
// 时间复杂度：O(mainTank + additionalTank)，每次循环至少消耗 1 升油。
// 空间复杂度：O(1)，仅使用常数个变量。
// ============================================================================
// clang-format on

class Solution {
    public int distanceTraveled(int mainTank, int additionalTank) {
        int ans = 0, cur = 0;
        while (mainTank > 0) {
            // 消耗主油箱 1 升燃料，累计行驶 10 km
            cur++;
            ans += 10;
            // 每消耗满 5 升且副油箱非空时，从副油箱补 1 升到主油箱
            mainTank--;
            if (cur % 5 == 0 && additionalTank > 0) {
                additionalTank--;
                mainTank++;
            }
        }
        return ans;
    }
}