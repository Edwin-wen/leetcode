// clang-format off
// ============================================================================
// 2933. 高访问员工 - 方法一：哈希表 + 排序
//
// 【算法思路】
// 用哈希表按员工姓名分组，将每个四位时间串 HHMM 转换为从 00:00 开始的当日总分钟数 h * 60 + m 存入列表。
// 对每位员工的访问时间戳列表升序排序，若存在相邻的三个时间 ts[i-2], ts[i-1], ts[i] 满足 ts[i] - ts[i-2] < 60（严格小于 60 分钟），则该员工为高访问员工，加入结果列表。
//
// 【图示推演】
// 以 access_times = [[「a」, 「0549」], [「a」, 「0532」], [「a」, 「0621」]] 为例：
//   转换为分钟数并排序：a -> [332, 349, 381]
//   检查 i=2: ts[2] - ts[0] = 381 - 332 = 49 < 60 -> 满足条件，加入 「a」
//   最终返回 [「a」]
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为访问记录数，主要开销在对各员工时间戳排序。
// 空间复杂度：O(n)，哈希表存储所有员工的访问时间。
// ============================================================================
// clang-format on

class Solution {
    public List<String> findHighAccessEmployees(List<List<String>> access_times) {
        Map<String, List<Integer>> d = new HashMap<>();
        for (var e : access_times) {
            String name = e.get(0), s = e.get(1);
            // 将 HHMM 格式转换为当日总分钟数
            int t = Integer.valueOf(s.substring(0, 2)) * 60 + Integer.valueOf(s.substring(2));
            d.computeIfAbsent(name, k -> new ArrayList<>()).add(t);
        }
        List<String> ans = new ArrayList<>();
        for (var e : d.entrySet()) {
            String name = e.getKey();
            var ts = e.getValue();
            // 按时间升序排列该员工的所有访问记录
            Collections.sort(ts);
            for (int i = 2; i < ts.size(); ++i) {
                // 检查连续三次访问是否严格落在 60 分钟内
                if (ts.get(i) - ts.get(i - 2) < 60) {
                    ans.add(name);
                    break;
                }
            }
        }
        return ans;
    }
}