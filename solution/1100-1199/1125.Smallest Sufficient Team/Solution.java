// clang-format off
// ============================================================================
// 1125. 最小的必要团队 - 方法一：状态压缩动态规划
// 【算法思路】
// 需求技能数 m <= 16，可用 m 位二进制掩码表示技能集合；将每个人掌握的技能压缩为整数 p[j]。
// 定义 f[i] 为覆盖技能集合 i 所需的最少人数（初值 f[0]=0，其余为 inf），并用 g[i] 记录转移到状态 i 时最后加入的人员编号、h[i] 记录转移前的上一个状态。
// 枚举可达状态 i 与每个人 j，若 f[i] + 1 < f[i | p[j]] 则更新 f、g、h；最后从全集 (1 << m) - 1 沿 h[i] 回溯收集 g[i] 即可还原最小团队。
// 【图示推演】
// 示例：req_skills = [java(0), nodejs(1), reactjs(2)], m = 3
// 人员掩码：p[0]=001, p[1]=010, p[2]=110
// f[000]=0 -> 加人0得 f[001]=1 (g=0, h=000)
//          -> 加人2得 f[110]=1 (g=2, h=000)
// f[001]=1 -> 加人2得 f[111]=2 (g=2, h=001)
// 回溯 i=111 -> 取 g[111]=2, i=001 -> 取 g[001]=0, i=000 -> 团队 [2, 0]
// 【复杂度分析】
// 时间复杂度：O(2^m * n)，其中 m 为技能数，n 为候选人数。
// 空间复杂度：O(2^m)，用于存储 DP 数组 f、g、h。
// ============================================================================
// clang-format on

class Solution {
    public int[] smallestSufficientTeam(String[] req_skills, List<List<String>> people) {
        Map<String, Integer> d = new HashMap<>();
        int m = req_skills.length;
        int n = people.size();
        for (int i = 0; i < m; ++i) {
            d.put(req_skills[i], i);
        }
        int[] p = new int[n];
        for (int i = 0; i < n; ++i) {
            for (var s : people.get(i)) {
                // 将第 i 人的技能列表压缩为二进制掩码
                p[i] |= 1 << d.get(s);
            }
        }
        int[] f = new int[1 << m];
        int[] g = new int[1 << m];
        int[] h = new int[1 << m];
        final int inf = 1 << 30;
        Arrays.fill(f, inf);
        f[0] = 0;
        for (int i = 0; i < 1 << m; ++i) {
            if (f[i] == inf) {
                continue;
            }
            for (int j = 0; j < n; ++j) {
                // 若经状态 i 加入第 j 人更优，则更新新状态 i | p[j]
                if (f[i] + 1 < f[i | p[j]]) {
                    f[i | p[j]] = f[i] + 1;
                    // 记录前驱人员 g 与前驱状态 h 便于回溯
                    g[i | p[j]] = j;
                    h[i | p[j]] = i;
                }
            }
        }
        List<Integer> ans = new ArrayList<>();
        // 从技能全集回溯收集所选人员编号
        for (int i = (1 << m) - 1; i != 0; i = h[i]) {
            ans.add(g[i]);
        }
        return ans.stream().mapToInt(Integer::intValue).toArray();
    }
}