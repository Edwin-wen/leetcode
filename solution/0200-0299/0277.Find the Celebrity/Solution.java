// clang-format off
// ============================================================================
// 277. 搜寻名人 - 方法一：线性淘汰筛选 + 全员校验
//
// 【算法思路】
// 名人的定义是：所有其他 n - 1 个人都认识他，而他不认识任何其他人（因此派对中最多只可能存在 1 位名人）。
// 第一遍遍历（筛选唯一候选人）：初始假定 ans = 0，依次枚举 i = 1..n-1。若 knows(ans, i) 为真，说明 ans 认识了 i，ans 绝不可能是名人，且在 ans 与 i 之间此前跳过的人也不可能是名人（因为名人必须被所有人包括 ans 认识，而 ans 不认识他们），故将候选人更新为 i。
// 第二遍遍历（验证候选人合法性）：检查所有 i != ans，若出现 knows(ans, i) 为真（候选人认识别人）或 knows(i, ans) 为假（有人不认识候选人），则派对中无名人，返回 -1；否则返回 ans。
//
// 【图示推演】
// 以 graph = [[1,1,0], [0,1,0], [1,1,1]]（n = 3）为例：
//   第一遍筛选（初始 ans=0）：
//     i=1: knows(0, 1) == true  -> 0 不是名人，更新 ans = 1
//     i=2: knows(1, 2) == false -> 2 不被 1 认识故不是名人，ans 保持 1
//   第二遍验证（候选 ans=1）：
//     i=0: knows(1, 0)==false 且 knows(0, 1)==true (通过)
//     i=2: knows(1, 2)==false 且 knows(2, 1)==true (通过) => 返回 1
//
// 【复杂度分析】
// 时间复杂度：O(n)，最多调用 3(n - 1) 次 knows API，其中 n 为总人数。
// 空间复杂度：O(1)，仅使用常数个整型变量。
// ============================================================================
// clang-format on

/* The knows API is defined in the parent class Relation.
      boolean knows(int a, int b); */

public class Solution extends Relation {
    public int findCelebrity(int n) {
        // 初始化候选名人为编号 0
        int ans = 0;
        for (int i = 1; i < n; ++i) {
            // 第一轮淘汰：一旦 ans 认识 i，就将名人候选切换为 i
            if (knows(ans, i)) {
                ans = i;
            }
        }
        for (int i = 0; i < n; ++i) {
            if (ans != i) {
                // 第二轮验证：候选人不得认识任何他人，且所有人均须认识候选人
                if (knows(ans, i) || !knows(i, ans)) {
                    return -1;
                }
            }
        }
        return ans;
    }
}