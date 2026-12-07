// clang-format off
// ============================================================================
// 3447. 将元素分配给有约束条件的组 - 方法一：调和级数筛法（枚举倍数）
//
// 【算法思路】
// 记 groups 的最大值为 mx，开辟数组 d[0..mx] 初始为 -1，表示每个数值对应的最小合法元素下标。
// 从左到右遍历 elements[j] = x：若 x > mx 或 d[x] != -1（说明 x 或其因子已出现过，其所有倍数均已被更小下标覆盖），直接跳过；否则枚举 x 的所有倍数 y = x, 2x, ... <= mx，将尚未赋值的 d[y] 设为 j。
// 最后直接按 d[groups[i]] 查表返回结果。
//
// 【图示推演】
// 示例: groups = [8, 4, 3, 2, 4], elements = [4, 2], mx = 8
//   j=0, x=4: 标记倍数 4, 8 -> d[4]=0, d[8]=0
//   j=1, x=2: 标记未赋值倍数 2, 6 -> d[2]=1, d[6]=1 (4, 8 已有 0 跳过)
// 查表 groups -> [d[8], d[4], d[3], d[2], d[4]] = [0, 0, -1, 1, 0]
//
// 【复杂度分析】
// 时间复杂度：O(M log M + n + m)，其中 M = max(groups)，调和级数枚举倍数总计 O(M log M)。
// 空间复杂度：O(M)，用于存储映射数组 d。
// ============================================================================
// clang-format on

class Solution {
    public int[] assignElements(int[] groups, int[] elements) {
        int mx = Arrays.stream(groups).max().getAsInt();
        int[] d = new int[mx + 1];
        Arrays.fill(d, -1);
        for (int j = 0; j < elements.length; ++j) {
            int x = elements[j];
            // 若 x 超过最大组值或已被更小下标覆盖，跳过重复筛
            if (x > mx || d[x] != -1) {
                continue;
            }
            // 枚举 x 的所有倍数，为未分配数值记录最小下标 j
            for (int y = x; y <= mx; y += x) {
                if (d[y] == -1) {
                    d[y] = j;
                }
            }
        }
        int n = groups.length;
        int[] ans = new int[n];
        for (int i = 0; i < n; ++i) {
            // 直接查表得到每个组对应的分配结果
            ans[i] = d[groups[i]];
        }
        return ans;
    }
}
