// clang-format off
// ============================================================================
// 1125. 最小的必要团队 - 方法一：状态压缩动态规划
// 【题目描述】
// 作为项目经理，你规划了一份需求的技能清单 req_skills，并打算从备选人员名单 people 中选出些人组成一个「必要团队」（ 编号为 i 的备选人员 people[i] 含有一份该备选人员掌握的技能列表）。
//
// 所谓「必要团队」，就是在这个团队中，对于所需求的技能列表 req_skills 中列出的每项技能，团队中至少有一名成员已经掌握。可以用每个人的编号来表示团队中的成员：
//
// - 例如，团队 team = [0, 1, 3] 表示掌握技能分别为 people[0]，people[1]，和 people[3] 的备选人员。
//
// 请你返回 任一 规模最小的必要团队，团队成员用人员编号表示。你可以按 任意顺序 返回答案，题目数据保证答案存在。
//
// 示例 1：
//
// 输入：req_skills = ["java","nodejs","reactjs"], people = [["java"],["nodejs"],["nodejs","reactjs"]]
// 输出：[0,2]
//
// 示例 2：
//
// 输入：req_skills = ["algorithms","math","java","reactjs","csharp","aws"], people = [["algorithms","math","java"],["algorithms","math","reactjs"],["java","csharp","aws"],["reactjs","csharp"],["csharp","math"],["aws","java"]]
// 输出：[1,2]
//
// 提示：
//
// - 1
//
// - 1
//
// - req_skills[i] 由小写英文字母组成
//
// - req_skills 中的所有字符串 互不相同
//
// - 1
//
// - 0
//
// - 1
//
// - people[i][j] 由小写英文字母组成
//
// - people[i] 中的所有字符串 互不相同
//
// - people[i] 中的每个技能是 req_skills 中的技能
//
// - 题目数据保证「必要团队」一定存在
//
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